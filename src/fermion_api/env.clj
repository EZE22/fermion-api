(ns fermion-api.env
  "Minimal .env file loader. Real process environment variables always take
  precedence; a .env file in the project root (gitignored, see
  .env.example) is used as a local-dev fallback."
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn- parse-line [line]
  (when-let [[_ k v] (re-matches #"\s*([A-Za-z_][A-Za-z0-9_]*)\s*=\s*(.*)" line)]
    [k (str/trim v)]))

(defn- load-env-file [path]
  (if (.exists (io/file path))
    (into {} (keep parse-line) (line-seq (io/reader path)))
    {}))

(def ^:private dotenv (load-env-file ".env"))

(defn getenv
  "Looks up `k` (a string, e.g. \"FERMION_API_KEY\") first in real process
  environment variables, then falls back to a value loaded from .env."
  [k]
  (or (System/getenv k) (get dotenv k)))
