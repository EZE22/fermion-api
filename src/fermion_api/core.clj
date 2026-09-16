(ns fermion-api.core
  (:import (com.fermionapi Course))
  (:require [fermion-api.fermion-client :as fermion-client]))

(defn foo
  "I don't do a whole lot."
  [x]
  (println x "Hello, World!"))

(defn make-course
  "Builds a Course via Java interop and returns its id/title as a map,
  proving the Java class is reachable and callable from Clojure."
  [id title]
  (let [course (Course. id title)]
    {:id (.getId course)
     :title (.getTitle course)}))

(defn fetch-all-instructors
  "Calls Fermion's public/get-all-instructors endpoint and returns the
  list of instructors."
  []
  (:instructors (fermion-client/post-endpoint "public/get-all-instructors" {})))
