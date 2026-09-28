(ns fermion-api.mcp-server
  "MCP server (stdio transport) exposing generate-course-report and
  generate-batch-report as tools.

  Stdout is the MCP protocol channel: nothing may print to *out* while the
  server runs. Anything the wrapped core functions print (progress lines,
  per-student WARNINGs) is captured, returned to the client in the tool
  result, and echoed to stderr."
  (:require [fermion-api.core :as core]
            [clojure.java.io :as io]
            [clojure.string :as str])
  (:import (io.modelcontextprotocol.json McpJsonDefaults)
           (io.modelcontextprotocol.server McpServer)
           (io.modelcontextprotocol.server.transport StdioServerTransportProvider)
           (io.modelcontextprotocol.spec McpSchema$Tool
                                         McpSchema$CallToolResult
                                         McpSchema$TextContent
                                         McpSchema$ServerCapabilities)
           (java.io StringWriter)
           (java.util ArrayList LinkedHashMap)
           (java.util.function BiFunction)))

;; ---------------------------------------------------------------------------
;; Helpers

(defn- ->java
  "Deeply converts Clojure maps/sequentials to java.util.LinkedHashMap and
  java.util.ArrayList (map keys become strings), so the SDK's JSON
  serializer and schema validator see plain Java collections."
  [x]
  (cond
    (map? x) (let [m (LinkedHashMap.)]
               (doseq [[k v] x] (.put m (name k) (->java v)))
               m)
    (sequential? x) (ArrayList. ^java.util.Collection (mapv ->java x))
    :else x))

(defn- text-result
  [^String text error?]
  (-> (McpSchema$CallToolResult/builder)
      (.content [(McpSchema$TextContent. text)])
      (.isError (boolean error?))
      (.build)))

(defn- clean-emails
  [emails]
  (->> emails
       (map str)
       (map str/trim)
       (remove str/blank?)
       distinct
       vec))

(defn- run-captured
  "Calls f with *out* redirected to a buffer. Returns {:value v :log s} on
  success or {:error e :log s} on exception. The captured log is echoed to
  stderr so it also appears in the client's MCP server logs."
  [f]
  (let [buf (StringWriter.)
        outcome (try
                  {:value (binding [*out* buf] (f))}
                  (catch Throwable e
                    {:error e}))
        log (str buf)]
    (when-not (str/blank? log)
      (binding [*out* *err*]
        (print log)
        (flush)))
    (assoc outcome :log log)))

(defn- log-section
  [log]
  (if (str/blank? log)
    ""
    (str "\nLog:\n" (str/trim log) "\n")))

(defn- abs-path
  [path]
  (.getAbsolutePath (io/file path)))

(defn- file-section
  [label path]
  (let [f (io/file path)]
    (if (.exists f)
      (str "\n--- " label " ---\n" (slurp f))
      "")))

(defn- handler
  [f]
  (reify BiFunction
    (apply [_ exchange request]
      (f exchange request))))

;; ---------------------------------------------------------------------------
;; Tool schemas

(def ^:private emails-property
  {"type" "array"
   "items" {"type" "string"}
   "minItems" 1
   "description" "Student email addresses as registered in Fermion."})

(def ^:private course-report-schema
  {"type" "object"
   "properties" {"course_title" {"type" "string"
                                 "description" "Exact Fermion course title (matched case-insensitively against each student's enrolled course titles). This is the course title, not the slug."}
                 "emails" emails-property}
   "required" ["course_title" "emails"]
   "additionalProperties" false})

(def ^:private batch-report-schema
  {"type" "object"
   "properties" {"emails" emails-property}
   "required" ["emails"]
   "additionalProperties" false})

;; ---------------------------------------------------------------------------
;; Tool handlers

(defn- course-report-handler
  [_exchange request]
  (let [args (.arguments request)
        course-title (str/trim (str (get args "course_title")))
        emails (clean-emails (get args "emails"))]
    (if (or (str/blank? course-title) (empty? emails))
      (text-result "Invalid arguments: course_title must be non-blank and emails must contain at least one non-blank address." true)
      (let [{:keys [value error log]} (run-captured #(core/generate-course-report course-title emails))]
        (if error
          (text-result (str "generate-course-report failed: " (.getMessage ^Throwable error)
                            (log-section log))
                       true)
          (let [{folder :folder included :count csv :csv weekly-csv :weekly-csv} value
                none? (zero? included)]
            (text-result
              (str "Course report: " course-title "\n"
                   "Students included: " included " of " (count emails) " requested\n"
                   "Folder: " (abs-path folder) "\n"
                   (if none?
                     "Files: none written\n\nNo students were included. Check that course_title exactly matches the Fermion course title and that the students are enrolled in it.\n"
                     (str "Report CSV: " (abs-path csv) "\n"
                          "Weekly activity CSV: " (abs-path weekly-csv) "\n"))
                   (log-section log)
                   (when-not none?
                     (file-section "report CSV" csv)))
              none?)))))))

(defn- batch-report-handler
  [_exchange request]
  (let [args (.arguments request)
        emails (clean-emails (get args "emails"))]
    (if (empty? emails)
      (text-result "Invalid arguments: emails must contain at least one non-blank address." true)
      (let [{:keys [value error log]} (run-captured #(core/generate-batch-report emails))]
        (if error
          (text-result (str "generate-batch-report failed: " (.getMessage ^Throwable error)
                            (log-section log))
                       true)
          (let [{csv :csv included :count} value
                none? (zero? included)]
            (text-result
              (str "Batch report\n"
                   "Students included: " included " of " (count emails) " requested\n"
                   (if none?
                     "Files: none written\n\nNo students were included. Check that the emails are registered in Fermion.\n"
                     (str "Report CSV: " (abs-path csv) "\n"))
                   (log-section log)
                   (when-not none?
                     (file-section "report CSV" csv)))
              none?)))))))

;; ---------------------------------------------------------------------------
;; Server

(defn- tool
  [^String tool-name ^String description schema]
  (-> (McpSchema$Tool/builder tool-name ^java.util.Map (->java schema))
      (.description description)
      (.build)))

(defn build-server
  [transport]
  (-> (McpServer/sync transport)
      (.serverInfo "fermion-api" "0.1.0")
      (.capabilities (-> (McpSchema$ServerCapabilities/builder)
                         (.tools true)
                         (.build)))
      (.toolCall (tool "generate_course_report"
                       "Generates a single-course Fermion LMS progress report for the given students. Writes two timestamped CSV files (a per-student report and a weekly activity breakdown) under reports/<course-slug>/ in the fermion-api project. Returns the file paths, how many students were included, any per-student warnings, and the report CSV contents. Students not enrolled in the course are skipped. Takes a few seconds per student; batches over 25 students are throttled to stay under Fermion's rate limit."
                       course-report-schema)
                 (handler course-report-handler))
      (.toolCall (tool "generate_batch_report"
                       "Generates a multi-course Fermion LMS progress report covering every course each given student is enrolled in. Writes a timestamped CSV file (one row per student per course) under reports/ in the fermion-api project. Returns the file path, how many students were included, any per-student warnings, and the CSV contents. Takes a few seconds per student; batches over 25 students are throttled to stay under Fermion's rate limit."
                       batch-report-schema)
                 (handler batch-report-handler))
      (.build)))

(defn -main
  [& _args]
  (let [transport (StdioServerTransportProvider. (McpJsonDefaults/getMapper))
        server (build-server transport)]
    (binding [*out* *err*]
      (println "fermion-api MCP server running on stdio. Working directory:"
               (System/getProperty "user.dir"))
      (flush))
    @(promise)
    server))
