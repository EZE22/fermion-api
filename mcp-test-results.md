# MCP Server Test Results

## 1. project.clj

```clojure
(defproject fermion-api "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "https://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]
                 [clj-http "3.13.0"]
                 [cheshire "5.13.0"]
                 [org.clojure/data.csv "1.1.0"]
                 [io.modelcontextprotocol.sdk/mcp "2.0.1"]
                 [org.slf4j/slf4j-simple "2.0.20"]]
  :java-source-paths ["java"]
  :javac-options ["--release" "21"]
  :repl-options {:init-ns fermion-api.core})
```

## 2. src/fermion_api/mcp_server.clj

```clojure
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
          (let [{folder :folder included :count} value
                none? (zero? included)]
            (text-result
              (str "Course report: " course-title "\n"
                   "Students included: " included " of " (count emails) " requested\n"
                   "Folder: " (abs-path folder) "\n"
                   "Files: latest.md, latest.csv, weekly-activity-latest.csv (plus timestamped copies)\n"
                   (when none?
                     "\nNo students were included. Check that course_title exactly matches the Fermion course title and that the students are enrolled in it.\n")
                   (log-section log)
                   (file-section "latest.md" (str folder "/latest.md")))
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
          (let [{:keys [markdown csv]} value]
            (text-result
              (str "Batch report written for " (count emails) " requested students\n"
                   "Markdown: " (abs-path markdown) "\n"
                   "CSV: " (abs-path csv) "\n"
                   (log-section log)
                   (file-section "report markdown" markdown))
              false)))))))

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
                       "Generates a single-course Fermion LMS progress report for the given students. Writes .md and .csv files (including a weekly activity CSV) under reports/<course-slug>/ in the fermion-api project. Returns the output folder, how many students were included, any per-student warnings, and the report markdown. Students not enrolled in the course are skipped. Takes a few seconds per student; batches over 25 students are throttled to stay under Fermion's rate limit."
                       course-report-schema)
                 (handler course-report-handler))
      (.toolCall (tool "generate_batch_report"
                       "Generates a multi-course Fermion LMS progress report covering every course each given student is enrolled in. Writes timestamped .md and .csv files under reports/ in the fermion-api project. Returns the file paths, any per-student warnings, and the report markdown. Takes a few seconds per student; batches over 25 students are throttled to stay under Fermion's rate limit."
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
```

## 3. Step 1a curl output (re-run)

`curl -s https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/maven-metadata.xml | grep -E "<version>2\.0\.[0-9]+</version>" | tail -3`

```
      <version>2.0.18</version>
      <version>2.0.19</version>
      <version>2.0.20</version>
```

## 4. lein deps 2>&1 | tail -20

```
```

## 5. lein deps :tree (jackson/slf4j/modelcontextprotocol/reactor/cheshire)

```
 [cheshire "5.13.0"]
   [com.fasterxml.jackson.core/jackson-core "2.17.0"]
   [com.fasterxml.jackson.dataformat/jackson-dataformat-cbor "2.17.0" :exclusions [[com.fasterxml.jackson.core/jackson-databind]]]
   [com.fasterxml.jackson.dataformat/jackson-dataformat-smile "2.17.0" :exclusions [[com.fasterxml.jackson.core/jackson-databind]]]
 [io.modelcontextprotocol.sdk/mcp "2.0.1"]
   [io.modelcontextprotocol.sdk/mcp-core "2.0.1"]
     [com.fasterxml.jackson.core/jackson-annotations "2.21"]
     [io.projectreactor/reactor-core "3.7.0"]
   [io.modelcontextprotocol.sdk/mcp-json-jackson3 "2.0.1"]
       [tools.jackson.dataformat/jackson-dataformat-yaml "3.1.4"]
     [tools.jackson.core/jackson-databind "3.1.4"]
       [tools.jackson.core/jackson-core "3.1.4"]
 [org.slf4j/slf4j-simple "2.0.20"]
   [org.slf4j/slf4j-api "2.0.20"]
```

## 6. lein deps :tree (confusing/conflict/overrid)

```
EMPTY
```

## 7. /tmp/mcp-stdout.txt

```
{"jsonrpc":"2.0","id":1,"result":{"protocolVersion":"2025-11-25","capabilities":{"logging":{},"tools":{"listChanged":true}},"serverInfo":{"name":"fermion-api","version":"0.1.0"}}}
{"jsonrpc":"2.0","id":2,"result":{"tools":[{"name":"generate_course_report","description":"Generates a single-course Fermion LMS progress report for the given students. Writes .md and .csv files (including a weekly activity CSV) under reports/<course-slug>/ in the fermion-api project. Returns the output folder, how many students were included, any per-student warnings, and the report markdown. Students not enrolled in the course are skipped. Takes a few seconds per student; batches over 25 students are throttled to stay under Fermion's rate limit.","inputSchema":{"type":"object","properties":{"course_title":{"type":"string","description":"Exact Fermion course title (matched case-insensitively against each student's enrolled course titles). This is the course title, not the slug."},"emails":{"type":"array","items":{"type":"string"},"minItems":1,"description":"Student email addresses as registered in Fermion."}},"required":["course_title","emails"],"additionalProperties":false}},{"name":"generate_batch_report","description":"Generates a multi-course Fermion LMS progress report covering every course each given student is enrolled in. Writes timestamped .md and .csv files under reports/ in the fermion-api project. Returns the file paths, any per-student warnings, and the report markdown. Takes a few seconds per student; batches over 25 students are throttled to stay under Fermion's rate limit.","inputSchema":{"type":"object","properties":{"emails":{"type":"array","items":{"type":"string"},"minItems":1,"description":"Student email addresses as registered in Fermion."}},"required":["emails"],"additionalProperties":false}}]}}
```

## 8. /tmp/mcp-stderr.txt

```
fermion-api MCP server running on stdio. Working directory: /Applications/fermion-api-project/fermion-api
[pool-1-thread-1] INFO io.modelcontextprotocol.server.McpAsyncServer - Client initialize request - Protocol: 2025-11-25, Capabilities: ClientCapabilities[experimental=null, roots=null, sampling=null, elicitation=null], Info: Implementation[name=smoke-test, title=null, version=0.0.1, description=null, icons=null, websiteUrl=null]
```

## 9. Step 4d pgrep output

Original run (`pgrep -fl "fermion-api.mcp-server"`, 2 seconds after `pkill`), exactly as printed. The `(pgrep exit: ...)` line was printed by the `echo "(pgrep exit: $?)"` added after the command:

```
68157 java -Dfile.encoding=UTF-8 -Dmaven.wagon.http.ssl.easy=false -Dmaven.wagon.rto=10000 -Xbootclasspath/a:/opt/homebrew/Cellar/leiningen/2.10.0/libexec/leiningen-2.10.0-standalone.jar -XX:+TieredCompilation -XX:TieredStopAtLevel=1 -Dleiningen.input-checksum= -Dleiningen.original.pwd=/Applications/fermion-api-project/fermion-api -Dleiningen.script=/opt/homebrew/Cellar/leiningen/2.10.0/libexec/bin/lein -classpath /opt/homebrew/Cellar/leiningen/2.10.0/libexec/leiningen-2.10.0-standalone.jar clojure.main -m leiningen.core.main run -m fermion-api.mcp-server
(pgrep exit: 0)
```

Re-run (issued as the next command, a few seconds later), exactly as printed:

```
(pgrep exit: 1)
```

## 10. Errors or problems during Steps 1 to 4

No compile errors, class-not-found errors, reflection errors or missing output in Steps 1 to 4. Nothing was changed to work around anything.

- Step 1a to Step 3c: all commands completed with no errors. Step 3c had no output (grep exit 1).
- Step 4d: the first `pgrep`, run 2 seconds after `pkill`, still listed the `lein run` launcher JVM (PID 68157, output in section 9). I did not kill it or change anything. A re-run of `pgrep` a few seconds later returned no processes (exit 1), so it had finished exiting on its own.
- In the separate verification command that followed my first `grep` checks on `project-snapshot.md` (before these MCP steps), a stray `echo ======` in zsh printed `(eval):1: ===== not found`. That was a typo in my own shell command, not a project problem. I re-ran the checks without it. It changed no files.

Note on section 4: `lein deps 2>&1 | tail -20` was re-run for this file. The dependencies were already downloaded during the original Step 3a, so this re-run printed nothing (the empty block in section 4 is the real output). The original Step 3a output listed 20 "Retrieving ..." lines.
