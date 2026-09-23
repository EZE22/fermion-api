(ns fermion-api.fermion-client
  "Generic HTTP plumbing for talking to Fermion's REST API
  (https://backend.codedamn.com/api). Wraps request bodies in Fermion's
  expected envelope and unwraps responses back to plain Clojure maps.

  No domain-specific fetchers live here yet - just the transport layer."
  (:require [clj-http.client :as http]
            [cheshire.core :as json]
            [fermion-api.env :as env]))

(def base-url "https://backend.codedamn.com/api")

(defn api-key
  "Reads the Fermion API key from the FERMION_API_KEY environment variable
  (falling back to a .env file in the project root for local dev, see
  fermion-api.env). Throws if it isn't set anywhere, rather than silently
  sending an unauthenticated request."
  []
  (or (env/getenv "FERMION_API_KEY")
      (throw (ex-info "FERMION_API_KEY is not set (checked environment and .env)"
                       {:type ::missing-api-key}))))

(defn- endpoint-url
  [path]
  (str base-url (if (.startsWith path "/") path (str "/" path))))

(defn- extract-result
  "Fermion has been observed to respond in two different shapes:
    success -> [{\"output\" {\"status\" ... \"data\" ...}}]  (array-wrapped)
    error   -> {\"status\" \"fatal-error\", \"error\" \"...\"}  (flat object)
  A flat top-level map is treated as an error envelope; the array-wrapped
  shape is unwrapped and checked for {\"status\" \"error\"} inside :output."
  [path parsed]
  (if (map? parsed)
    (throw (ex-info (str "Fermion API error for " path ": "
                          (or (:error parsed) (:message parsed) (:status parsed) "unknown error"))
                     {:type ::api-error
                      :path path
                      :response parsed}))
    (let [output (-> parsed first :output)]
      (when (nil? output)
        (throw (ex-info (str "Unexpected Fermion API response shape for " path)
                         {:type ::unexpected-response
                          :path path
                          :response parsed})))
      (when (= "error" (:status output))
        (throw (ex-info (str "Fermion API returned an error for " path ": "
                              (or (:errorMessage output) (:error output) (:message output) "unknown error"))
                         {:type ::api-error
                          :path path
                          :output output})))
      (:data output))))

(defn post-endpoint
  "POSTs `params` to the given Fermion endpoint `path` (e.g.
  \"get-user-basic-profile-data\") and returns the unwrapped :data map
  from a successful response.

  Handles Fermion's request/response envelope:
    request body  -> {\"data\" [{\"data\" params}]}
    response body -> [{\"output\" {\"status\" ... \"data\" ...}}]

  Throws ex-info on a non-200 HTTP response, on a flat error object, or
  on a {\"status\" \"error\"} payload within the array-wrapped shape."
  [path params]
  (let [url (endpoint-url path)
        request-body {"data" [{"data" params}]}
        response (http/post url
                             {:headers {"FERMION-API-KEY" (api-key)}
                              :content-type :json
                              :accept :json
                              :body (json/generate-string request-body)
                              :throw-exceptions false})
        {:keys [status body]} response]
    (when (not= 200 status)
      (throw (ex-info (str "Fermion API request failed with HTTP status " status)
                       {:type ::http-error
                        :status status
                        :path path
                        :body body})))
    (extract-result path (json/parse-string body true))))

(comment
  ;; Manual smoke test - requires FERMION_API_KEY to be set in the
  ;; environment this REPL was started from. Not run as part of the
  ;; automated test suite since it hits a real, external, authenticated
  ;; endpoint.
  (post-endpoint "get-user-basic-profile-data" {}))
