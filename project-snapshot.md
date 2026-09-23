# Project Snapshot: fermion-api

## 1. Snapshot metadata

**Date/time:** 2026-09-23 16:55:40 EDT

**`git log -1 --oneline`:**

```
f7c058c Added the Fetch all instructors function and tested.
```

**`git status --short`:**

```
 M .gitignore
 M project.clj
AM resources/functions
 M src/fermion_api/core.clj
 M src/fermion_api/fermion_client.clj
```

## 2. Directory tree

`find . -type f -not -path "./.git/*" -not -path "./target/*" -not -path "./reports/*" -not -name ".env" | sort`

```
./.DS_Store
./.clj-kondo/.cache/v1/clj/cheshire.core.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.custom.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.exact.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.experimental.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.factory.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.generate-seq.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.generate.transit.json
./.clj-kondo/.cache/v1/clj/cheshire.parse.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.client.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.conn-mgr.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.cookies.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.core-old.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.core.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.headers.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.links.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.multipart.transit.json
./.clj-kondo/.cache/v1/clj/clj-http.util.transit.json
./.clj-kondo/.cache/v1/clj/clojure.core.protocols.transit.json
./.clj-kondo/.cache/v1/clj/clojure.core.reducers.transit.json
./.clj-kondo/.cache/v1/clj/clojure.core.server.transit.json
./.clj-kondo/.cache/v1/clj/clojure.core.specs.alpha.transit.json
./.clj-kondo/.cache/v1/clj/clojure.core.transit.json
./.clj-kondo/.cache/v1/clj/clojure.data.csv.transit.json
./.clj-kondo/.cache/v1/clj/clojure.data.transit.json
./.clj-kondo/.cache/v1/clj/clojure.datafy.transit.json
./.clj-kondo/.cache/v1/clj/clojure.edn.transit.json
./.clj-kondo/.cache/v1/clj/clojure.inspector.transit.json
./.clj-kondo/.cache/v1/clj/clojure.instant.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.basis.impl.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.basis.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.browse-ui.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.browse.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.io.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.javadoc.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.process.transit.json
./.clj-kondo/.cache/v1/clj/clojure.java.shell.transit.json
./.clj-kondo/.cache/v1/clj/clojure.main.transit.json
./.clj-kondo/.cache/v1/clj/clojure.math.transit.json
./.clj-kondo/.cache/v1/clj/clojure.parallel.transit.json
./.clj-kondo/.cache/v1/clj/clojure.pprint.transit.json
./.clj-kondo/.cache/v1/clj/clojure.reflect.transit.json
./.clj-kondo/.cache/v1/clj/clojure.repl.deps.transit.json
./.clj-kondo/.cache/v1/clj/clojure.repl.transit.json
./.clj-kondo/.cache/v1/clj/clojure.set.transit.json
./.clj-kondo/.cache/v1/clj/clojure.spec.alpha.transit.json
./.clj-kondo/.cache/v1/clj/clojure.spec.gen.alpha.transit.json
./.clj-kondo/.cache/v1/clj/clojure.spec.test.alpha.transit.json
./.clj-kondo/.cache/v1/clj/clojure.stacktrace.transit.json
./.clj-kondo/.cache/v1/clj/clojure.string.transit.json
./.clj-kondo/.cache/v1/clj/clojure.template.transit.json
./.clj-kondo/.cache/v1/clj/clojure.test.junit.transit.json
./.clj-kondo/.cache/v1/clj/clojure.test.tap.transit.json
./.clj-kondo/.cache/v1/clj/clojure.test.transit.json
./.clj-kondo/.cache/v1/clj/clojure.tools.deps.interop.transit.json
./.clj-kondo/.cache/v1/clj/clojure.uuid.transit.json
./.clj-kondo/.cache/v1/clj/clojure.walk.transit.json
./.clj-kondo/.cache/v1/clj/clojure.xml.transit.json
./.clj-kondo/.cache/v1/clj/clojure.zip.transit.json
./.clj-kondo/.cache/v1/clj/fermion-api.core-test.transit.json
./.clj-kondo/.cache/v1/clj/fermion-api.core.transit.json
./.clj-kondo/.cache/v1/clj/fermion-api.env.transit.json
./.clj-kondo/.cache/v1/clj/fermion-api.fermion-client.transit.json
./.clj-kondo/.cache/v1/clj/incomplete.core.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.ack.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.bencode.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.cmdline.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.config.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.core.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.helpers.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.caught.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.completion.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.dynamic-loader.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.interruptible-eval.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.load-file.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.lookup.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.print.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.session.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.sideloader.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.middleware.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.misc.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.server.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.socket.dynamic.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.socket.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.transport.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.util.completion.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.util.lookup.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.util.print.transit.json
./.clj-kondo/.cache/v1/clj/nrepl.version.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.collections.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.macros.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.namespaces.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.template.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.types.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.utils.transit.json
./.clj-kondo/.cache/v1/clj/potemkin.walk.transit.json
./.clj-kondo/.cache/v1/clj/riddley.compiler.transit.json
./.clj-kondo/.cache/v1/clj/riddley.walk.transit.json
./.clj-kondo/.cache/v1/clj/slingshot.slingshot.transit.json
./.clj-kondo/.cache/v1/clj/slingshot.support.transit.json
./.clj-kondo/.cache/v1/clj/tigris.core.transit.json
./.clj-kondo/.cache/v1/cljc/environ.core.transit.json
./.clj-kondo/.cache/v1/cljc/user.transit.json
./.clj-kondo/.cache/v1/lock
./.clj-kondo/.cache/v1/skip/cheshire-5.13.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/cheshire-5.13.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/clj-http-3.13.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/clj-http-3.13.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/clojure-1.12.2.jar.1422b26444c7914db42ab007bc8a4c46744e27eb36fd7686f9cd4e0d90d1d969
./.clj-kondo/.cache/v1/skip/clojure-1.12.2.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/clojure-1.12.2.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/commons-codec-1.16.1.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/commons-codec-1.16.1.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/commons-io-2.16.1.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/commons-io-2.16.1.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/commons-logging-1.2.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/commons-logging-1.2.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/core.specs.alpha-0.4.74.jar.1422b26444c7914db42ab007bc8a4c46744e27eb36fd7686f9cd4e0d90d1d969
./.clj-kondo/.cache/v1/skip/core.specs.alpha-0.4.74.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/core.specs.alpha-0.4.74.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/data.csv-1.1.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/environ-1.2.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/httpasyncclient-4.1.5.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/httpasyncclient-4.1.5.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/httpclient-4.5.14.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/httpclient-4.5.14.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/httpclient-cache-4.5.14.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/httpclient-cache-4.5.14.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/httpcore-4.4.16.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/httpcore-4.4.16.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/httpcore-nio-4.4.15.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/httpcore-nio-4.4.15.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/httpmime-4.5.14.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/httpmime-4.5.14.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/incomplete-0.1.0.jar.1422b26444c7914db42ab007bc8a4c46744e27eb36fd7686f9cd4e0d90d1d969
./.clj-kondo/.cache/v1/skip/incomplete-0.1.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/incomplete-0.1.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/jackson-core-2.17.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/jackson-core-2.17.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/jackson-dataformat-cbor-2.17.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/jackson-dataformat-cbor-2.17.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/jackson-dataformat-smile-2.17.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/jackson-dataformat-smile-2.17.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/nrepl-1.0.0.jar.1422b26444c7914db42ab007bc8a4c46744e27eb36fd7686f9cd4e0d90d1d969
./.clj-kondo/.cache/v1/skip/nrepl-1.0.0.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/nrepl-1.0.0.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/potemkin-0.4.7.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/riddley-0.1.12.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/slingshot-0.12.2.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/spec.alpha-0.5.238.jar.1422b26444c7914db42ab007bc8a4c46744e27eb36fd7686f9cd4e0d90d1d969
./.clj-kondo/.cache/v1/skip/spec.alpha-0.5.238.jar.6a97604192a0854d5802bd8c1131e78a8889b61908c2b4ed07a009269387373a
./.clj-kondo/.cache/v1/skip/spec.alpha-0.5.238.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/.cache/v1/skip/tigris-0.1.2.jar.a94c5ab3a1bef3c0f722670a15957355be8c3625a241a7c421641b786c286021
./.clj-kondo/imports/potemkin/potemkin/config.edn
./.clj-kondo/imports/potemkin/potemkin/potemkin/namespaces.clj
./.env.example
./.gitignore
./.hgignore
./.idea/.gitignore
./.idea/ClojureProjectResolveSettings.xml
./.idea/buildSystemProperties.xml
./.idea/clj-kondo.xml
./.idea/compiler.xml
./.idea/libraries/Leiningen__cheshire_cheshire_5_13_0.xml
./.idea/libraries/Leiningen__clj_http_clj_http_3_13_0.xml
./.idea/libraries/Leiningen__com_fasterxml_jackson_core_jackson_core_2_17_0.xml
./.idea/libraries/Leiningen__com_fasterxml_jackson_dataformat_jackson_dataformat_cbor_2_17_0.xml
./.idea/libraries/Leiningen__com_fasterxml_jackson_dataformat_jackson_dataformat_smile_2_17_0.xml
./.idea/libraries/Leiningen__commons_codec_commons_codec_1_16_1.xml
./.idea/libraries/Leiningen__commons_io_commons_io_2_16_1.xml
./.idea/libraries/Leiningen__commons_logging_commons_logging_1_2.xml
./.idea/libraries/Leiningen__nrepl_nrepl_1_0_0.xml
./.idea/libraries/Leiningen__org_apache_httpcomponents_httpasyncclient_4_1_5.xml
./.idea/libraries/Leiningen__org_apache_httpcomponents_httpclient_4_5_14.xml
./.idea/libraries/Leiningen__org_apache_httpcomponents_httpclient_cache_4_5_14.xml
./.idea/libraries/Leiningen__org_apache_httpcomponents_httpcore_4_4_16.xml
./.idea/libraries/Leiningen__org_apache_httpcomponents_httpcore_nio_4_4_15.xml
./.idea/libraries/Leiningen__org_apache_httpcomponents_httpmime_4_5_14.xml
./.idea/libraries/Leiningen__org_clojure_clojure_1_12_2.xml
./.idea/libraries/Leiningen__org_clojure_core_specs_alpha_0_4_74.xml
./.idea/libraries/Leiningen__org_clojure_data_csv_1_1_0.xml
./.idea/libraries/Leiningen__org_clojure_spec_alpha_0_5_238.xml
./.idea/libraries/Leiningen__org_nrepl_incomplete_0_1_0.xml
./.idea/libraries/Leiningen__potemkin_potemkin_0_4_7.xml
./.idea/libraries/Leiningen__riddley_riddley_0_1_12.xml
./.idea/libraries/Leiningen__slingshot_slingshot_0_12_2.xml
./.idea/libraries/Leiningen__tigris_tigris_0_1_2.xml
./.idea/misc.xml
./.idea/modules.xml
./.idea/vcs.xml
./.idea/workspace.xml
./.lein-env
./.lein-repl-history
./.nrepl-port
./CHANGELOG.md
./LICENSE
./README.md
./doc/intro.md
./fermion-api.iml
./java/com/fermionapi/Course.java
./project.clj
./resources/functions
./src/fermion_api/core.clj
./src/fermion_api/env.clj
./src/fermion_api/fermion_client.clj
./test/fermion_api/core_test.clj
```

## 3. project.clj

```clojure
(defproject fermion-api "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "https://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]
                 [clj-http "3.13.0"]
                 [cheshire "5.13.0"]
                 [org.clojure/data.csv "1.1.0"]]
  :java-source-paths ["java"]
  :javac-options ["--release" "21"]
  :repl-options {:init-ns fermion-api.core})
```

## 4. Source files

### src/fermion_api/core.clj

```clojure
(ns fermion-api.core
  (:import (com.fermionapi Course)
           (java.time LocalDateTime)
           (java.time.format DateTimeFormatter))
  (:require [fermion-api.fermion-client :as fermion-client]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [clojure.data.csv :as csv]))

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

(defn fetch-course-by-slug
  "Calls Fermion's public/get-course-metadata-by-slug endpoint and returns
  the course's metadata (title, description, instructors, course items, etc).
  post-endpoint already unwraps output.data, so no further :data extraction
  is needed here."
  [slug]
  (fermion-client/post-endpoint "public/get-course-metadata-by-slug"
                                 {:courseSlug slug}))

(defn fetch-student-course-progress
  "Calls Fermion's public/get-user-individual-course-progress endpoint and
  returns a student's progress on a specific course (completion percentage
  and per-item completion status). Both courseIdentifier and
  userIdentifier require a `type` discriminator field."
  [course-slug student-email]
  (:courseData (fermion-client/post-endpoint
                 "public/get-user-individual-course-progress"
                 {:courseIdentifier {:type "course-slug" :courseSlug course-slug}
                  :userIdentifier {:type "email" :email student-email}})))

(defn fetch-user-detailed-analytics
  "Calls Fermion's public/get-user-detailed-analytics-data endpoint and
  returns a user's personal data, product enrollments (with per-course
  completion percentage), and daily activity/XP data."
  [user-email]
  (fermion-client/post-endpoint "public/get-user-detailed-analytics-data"
                                  {:userEmail user-email}))

(defn fetch-user-courses-progress
  "Calls Fermion's public/get-user-all-courses-progress endpoint and returns
  coursesData as-is: for each enrolled course, its title,
  completionPercentageOutOf100, enrolledAt, and courseItems (each with
  :type and :isCompleted)."
  [email]
  (:coursesData (fermion-client/post-endpoint
                  "public/get-user-all-courses-progress"
                  {:userIdentifier {:type "email" :email email}})))

(defn- summarize-course-items
  "Groups a course's courseItems by :type and returns a map of
  type -> {:completed n :total n}."
  [course-items]
  (reduce-kv (fn [acc item-type items]
               (assoc acc item-type {:completed (count (filter :isCompleted items))
                                      :total (count items)}))
             {}
             (group-by :type course-items)))

(defn- tag-items-with-week
  "Walks course-items (from fetch-student-course-progress, in their
  original order) and tags each with :week, using every Resources item
  titled \"Week N: ...\" as a positional section boundary - that item
  and everything after it (until the next such boundary) gets that week
  number, regardless of what the item's own title says. Items before
  the first boundary (course-level front matter, e.g. a curriculum
  overview or classroom link) are tagged :week nil."
  [course-items]
  (:items
   (reduce (fn [{:keys [current-week items]} item]
             (let [week (if (= (:type item) "Resources")
                          (or (some-> (re-find #"(?i)^week\s+(\d+)" (:title item))
                                      second
                                      Integer/parseInt)
                              current-week)
                          current-week)]
               {:current-week week
                :items (conj items (assoc item :week week))}))
           {:current-week nil :items []}
           course-items)))

(defn weekly-item-breakdown
  "Groups a student's per-course courseItems (from
  fetch-student-course-progress) into weeks via tag-items-with-week, then
  summarizes each week's items by type (completed/total), reusing
  summarize-course-items. Returns a sorted vector of
  {:week n :by-type {type {:completed n :total n}}} maps. Items before
  the first \"Week N: ...\" boundary are dropped (they aren't part of
  any week)."
  [course-items]
  (->> course-items
       tag-items-with-week
       (remove #(nil? (:week %)))
       (group-by :week)
       (map (fn [[week items]]
              {:week week
               :by-type (summarize-course-items items)}))
       (sort-by :week)
       vec))

(defn- title->slug
  "get-user-all-courses-progress doesn't expose a course slug, but
  fetch-user-detailed-analytics's productEnrollmentsData does (matched
  by product/course title) - builds that lookup map."
  [product-enrollments]
  (into {} (map (juxt :productName :productSlug)) product-enrollments))

(defn build-student-report
  "Assembles a full progress report for a single student: personal info
  and aggregate activity totals from fetch-user-detailed-analytics, plus
  per-course progress (completion %, a courseItems type breakdown, and
  the course's slug) from fetch-user-courses-progress.

  Does not fetch per-course weekly item data here - that requires one
  extra fetch-student-course-progress call per course, which is only
  worth paying for the single course a caller like generate-course-report
  actually cares about, not every course of every student."
  [email]
  (let [{:keys [personalData activityData productEnrollmentsData]} (:details (fetch-user-detailed-analytics email))
        total-minutes (reduce + 0 (map :minutesSpent activityData))
        total-xp (reduce + 0 (map :xpEarned activityData))
        courses (fetch-user-courses-progress email)
        slug-lookup (title->slug productEnrollmentsData)]
    {:name (:name personalData)
     :email (:email personalData)
     :last-seen (:lastSeenAtIso personalData)
     :total-hours (/ total-minutes 60.0)
     :total-xp total-xp
     :courses (mapv (fn [course]
                       {:title (:title course)
                        :slug (get slug-lookup (:title course))
                        :completion-percent (:completionPercentageOutOf100 course)
                        :enrolled-at (:enrolledAt course)
                        :item-breakdown (summarize-course-items (:courseItems course))})
                     courses)}))

(defn- format-item-breakdown
  [item-breakdown]
  (->> item-breakdown
       (sort-by key)
       (map (fn [[item-type {:keys [completed total]}]]
              (str item-type ": " completed "/" total)))
       (str/join ", ")))

(defn- format-weekly-item-breakdown-table
  [course-title weekly-item-breakdown]
  (if (empty? weekly-item-breakdown)
    ""
    (str "\n\n**Weekly Item Breakdown - " course-title "**\n\n"
         "| Week | Type | Completed | Total |\n"
         "|---|---|---|---|\n"
         (str/join "\n"
                   (mapcat (fn [{:keys [week by-type]}]
                             (map (fn [[item-type {:keys [completed total]}]]
                                    (str "| " week " | " item-type " | " completed " | " total " |"))
                                  (sort-by key by-type)))
                           weekly-item-breakdown)))))

(defn- format-student-report-md
  [{:keys [name email last-seen total-hours total-xp courses]}]
  (str "## " name " (" email ")\n\n"
       "- **Last seen:** " last-seen "\n"
       "- **Total hours:** " (format "%.1f" (double total-hours)) "\n"
       "- **Total XP:** " total-xp "\n\n"
       "| Course | Completion % | Enrolled At | Item Breakdown |\n"
       "|---|---|---|---|\n"
       (str/join "\n"
                 (map (fn [{:keys [title completion-percent enrolled-at item-breakdown]}]
                        (str "| " title " | " (format "%.1f" (double (or completion-percent 0)))
                             " | " enrolled-at " | " (format-item-breakdown item-breakdown) " |"))
                      courses))
       (str/join (map (fn [{:keys [title weekly-item-breakdown]}]
                         (format-weekly-item-breakdown-table title weekly-item-breakdown))
                       courses))
       "\n"))

(def ^:private csv-header
  ["Name" "Email" "Last Seen" "Total Hours" "Total XP" "Course Title" "Completion %"
   "Quizzes Completed" "Quizzes Total" "Assignments Completed" "Assignments Total"
   "Videos Completed" "Videos Total"])

(defn- item-counts
  [item-breakdown item-type]
  (let [{:keys [completed total]} (get item-breakdown item-type {:completed 0 :total 0})]
    [completed total]))

(defn- student-csv-rows
  "One row per course for a single student's report, repeating the
  student's name/email/hours/XP columns on each row so the CSV stays
  flat."
  [{:keys [name email last-seen total-hours total-xp courses]}]
  (mapv (fn [{:keys [title completion-percent item-breakdown]}]
          (let [[quiz-c quiz-t] (item-counts item-breakdown "Quiz")
                [assign-c assign-t] (item-counts item-breakdown "Assignment")
                [video-c video-t] (item-counts item-breakdown "Video")]
            [name email last-seen
             (format "%.1f" (double total-hours))
             (str total-xp)
             title
             (format "%.1f" (double (or completion-percent 0)))
             quiz-c quiz-t assign-c assign-t video-c video-t]))
        courses))

(defn- write-csv-report
  [reports out-path]
  (with-open [writer (io/writer out-path)]
    (csv/write-csv writer (into [csv-header] (mapcat student-csv-rows reports)))))

(def ^:private weekly-csv-header
  ["Name" "Email" "Week" "Item Type" "Completed" "Total"])

(defn- weekly-csv-rows
  "One row per student per week per item type, across every course in
  the report that has a :weekly-item-breakdown."
  [{:keys [name email courses]}]
  (mapcat (fn [{:keys [weekly-item-breakdown]}]
            (mapcat (fn [{:keys [week by-type]}]
                      (map (fn [[item-type {:keys [completed total]}]]
                             [name email week item-type completed total])
                           (sort-by key by-type)))
                    weekly-item-breakdown))
          courses))

(defn- write-weekly-csv-report
  [reports out-path]
  (with-open [writer (io/writer out-path)]
    (csv/write-csv writer (into [weekly-csv-header] (mapcat weekly-csv-rows reports)))))

(defn generate-batch-report
  "Builds a progress report for each email in `emails` via
  build-student-report (one Fermion data pull per student). A failure on
  one email (bad email, no data, API error) is caught, logged as a
  warning, and skipped rather than aborting the whole batch.

  Writes that same set of results to two files under reports/ (directory
  created if needed), sharing one timestamp:
    - lms-report-<timestamp>.md  - one section per student
    - lms-report-<timestamp>.csv - one row per student per course

  Returns {:markdown <path> :csv <path>}.

  get-user-detailed-analytics-data is rate limited to 60 requests/minute;
  once the batch exceeds ~25 students, a small delay is added between
  students to stay under that limit."
  [emails]
  (let [throttle? (> (count emails) 25)
        reports (keep (fn [email]
                         (let [report (try
                                        (build-student-report email)
                                        (catch Exception e
                                          (println "WARNING: failed to build report for" email "-" (.getMessage e))
                                          nil))]
                           (when throttle? (Thread/sleep 1100))
                           report))
                       emails)
        _ (.mkdirs (io/file "reports"))
        timestamp (.format (LocalDateTime/now) (DateTimeFormatter/ofPattern "yyyyMMdd-HHmmss"))
        md-path (str "reports/lms-report-" timestamp ".md")
        csv-path (str "reports/lms-report-" timestamp ".csv")
        md-content (str "# LMS Student Progress Report\n\n"
                         "Generated: " (str (LocalDateTime/now)) "\n\n"
                         (str/join "\n---\n\n" (map format-student-report-md reports)))]
    (spit md-path md-content)
    (write-csv-report reports csv-path)
    (println "Wrote report for" (count reports) "of" (count emails) "students to" md-path "and" csv-path)
    {:markdown md-path :csv csv-path}))

(defn- slugify
  [s]
  (-> s
      str/lower-case
      (str/replace #"[^a-z0-9\s-]" "")
      (str/replace #"[\s-]+" "-")
      (str/replace #"^-+|-+$" "")))

(defn generate-course-report
  "Builds a single-course progress report across `emails`, using the same
  per-student layout as generate-batch-report (name/email header, last
  seen, total hours, total XP, and a course table) but scoped to just the
  course whose title matches `course-title` (case-insensitive) - each
  student's :courses is filtered down to that one match, with a
  :weekly-item-breakdown (per-week, per-type completed/total item
  counts, via fetch-student-course-progress + weekly-item-breakdown)
  added onto it. A student not enrolled in that course is skipped; a
  student whose data fails to load - including the extra course-progress
  fetch - is caught, logged as a warning, and skipped too.

  Writes both a timestamped pair and an overwritten \"latest\" pair
  (.md and .csv, in the same format generate-batch-report writes) under
  reports/<slugified-course-title>/, and prints a one-line summary
  (course, folder, student count). Returns {:folder <path> :count <n>}.

  get-user-detailed-analytics-data is rate limited to 60 requests/minute;
  once `emails` exceeds ~25 students, a small delay is added between
  students to stay under that limit (same as generate-batch-report)."
  [course-title emails]
  (let [throttle? (> (count emails) 25)
        reports (keep (fn [email]
                         (let [result (try
                                        (let [{:keys [courses] :as report} (build-student-report email)
                                              course (first (filter #(= (str/lower-case (:title %))
                                                                         (str/lower-case course-title))
                                                                     courses))]
                                          (when course
                                            (let [progress (fetch-student-course-progress (:slug course) email)
                                                  weekly (weekly-item-breakdown (:courseItems progress))]
                                              (assoc report :courses [(assoc course :weekly-item-breakdown weekly)]))))
                                        (catch Exception e
                                          (println "WARNING: failed to build report for" email "-" (.getMessage e))
                                          nil))]
                           (when throttle? (Thread/sleep 1100))
                           result))
                       emails)
        folder (str "reports/" (slugify course-title))
        _ (.mkdirs (io/file folder))
        timestamp (.format (LocalDateTime/now) (DateTimeFormatter/ofPattern "yyyyMMdd-HHmmss"))
        md-content (str "# Course Progress Report: " course-title "\n\n"
                         "Generated: " (str (LocalDateTime/now)) "\n\n"
                         (str/join "\n---\n\n" (map format-student-report-md reports)))]
    (spit (str folder "/lms-report-" timestamp ".md") md-content)
    (spit (str folder "/latest.md") md-content)
    (write-csv-report reports (str folder "/lms-report-" timestamp ".csv"))
    (write-csv-report reports (str folder "/latest.csv"))
    (write-weekly-csv-report reports (str folder "/weekly-activity-" timestamp ".csv"))
    (write-weekly-csv-report reports (str folder "/weekly-activity-latest.csv"))
    (println "Course report for" course-title "->" folder "|" (count reports) "students included")
    {:folder folder :count (count reports)}))

(defn generate-all-reports
  [x]
  (str x))



```

### src/fermion_api/env.clj

```clojure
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
```

### src/fermion_api/fermion_client.clj

```clojure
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
```

### test/fermion_api/core_test.clj

```clojure
(ns fermion-api.core-test
  (:require [clojure.test :refer :all]
            [fermion-api.core :refer :all]))

(deftest a-test
  (testing "FIXME, I fail."
    (is (= 0 1))))
```

## 5. Environment loading

### src/fermion_api/env.clj (lines 12-23)

```clojure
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
```

### src/fermion_api/fermion_client.clj (lines 13-21)

```clojure
(defn api-key
  "Reads the Fermion API key from the FERMION_API_KEY environment variable
  (falling back to a .env file in the project root for local dev, see
  fermion-api.env). Throws if it isn't set anywhere, rather than silently
  sending an unauthenticated request."
  []
  (or (env/getenv "FERMION_API_KEY")
      (throw (ex-info "FERMION_API_KEY is not set (checked environment and .env)"
                       {:type ::missing-api-key}))))
```

### src/fermion_api/fermion_client.clj (line 69)

```clojure
                             {:headers {"FERMION-API-KEY" (api-key)}
```

**Path type:** Relative. `(load-env-file ".env")` on line 17 of env.clj passes the bare string `".env"` to `io/file`, which resolves it against the JVM working directory (`user.dir`), not the project root or the source file location. Real process environment variables take precedence over .env values (line 23).

## 6. File output paths

### src/fermion_api/core.clj (lines 273-276): generate-batch-report

```clojure
        _ (.mkdirs (io/file "reports"))
        timestamp (.format (LocalDateTime/now) (DateTimeFormatter/ofPattern "yyyyMMdd-HHmmss"))
        md-path (str "reports/lms-report-" timestamp ".md")
        csv-path (str "reports/lms-report-" timestamp ".csv")
```

### src/fermion_api/core.clj (lines 331-342): generate-course-report

```clojure
        folder (str "reports/" (slugify course-title))
        _ (.mkdirs (io/file folder))
        timestamp (.format (LocalDateTime/now) (DateTimeFormatter/ofPattern "yyyyMMdd-HHmmss"))
        md-content (str "# Course Progress Report: " course-title "\n\n"
                         "Generated: " (str (LocalDateTime/now)) "\n\n"
                         (str/join "\n---\n\n" (map format-student-report-md reports)))]
    (spit (str folder "/lms-report-" timestamp ".md") md-content)
    (spit (str folder "/latest.md") md-content)
    (write-csv-report reports (str folder "/lms-report-" timestamp ".csv"))
    (write-csv-report reports (str folder "/latest.csv"))
    (write-weekly-csv-report reports (str folder "/weekly-activity-" timestamp ".csv"))
    (write-weekly-csv-report reports (str folder "/weekly-activity-latest.csv"))
```

**Path type:** Relative. All paths are built from the string literal `"reports/..."` and passed to `io/file`, `spit` and `io/writer`, so they resolve against the JVM working directory (`user.dir`).

## 7. Stdout usage

`grep -n "println\|print \|prn\|pprint\|printf" src/fermion_api/*.clj`

```
src/fermion_api/core.clj:13:  (println x "Hello, World!"))
src/fermion_api/core.clj:268:                                          (println "WARNING: failed to build report for" email "-" (.getMessage e))
src/fermion_api/core.clj:282:    (println "Wrote report for" (count reports) "of" (count emails) "students to" md-path "and" csv-path)
src/fermion_api/core.clj:326:                                          (println "WARNING: failed to build report for" email "-" (.getMessage e))
src/fermion_api/core.clj:343:    (println "Course report for" course-title "->" folder "|" (count reports) "students included")
```

## 8. Dependency tree

`lein deps :tree 2>&1 | grep -i -E "jackson|cheshire|slf4j|logback|clj-http"`

```
 [cheshire "5.13.0"]
   [com.fasterxml.jackson.core/jackson-core "2.17.0"]
   [com.fasterxml.jackson.dataformat/jackson-dataformat-cbor "2.17.0" :exclusions [[com.fasterxml.jackson.core/jackson-databind]]]
   [com.fasterxml.jackson.dataformat/jackson-dataformat-smile "2.17.0" :exclusions [[com.fasterxml.jackson.core/jackson-databind]]]
 [clj-http "3.13.0"]
```

## 9. Latest versions

### io/modelcontextprotocol/sdk/mcp

Command: `curl -s https://repo1.maven.org/maven2/io/modelcontextprotocol/sdk/mcp/maven-metadata.xml | grep -E "<latest>|<release>"`

```
    <latest>2.0.1</latest>
    <release>2.0.1</release>
```

### org/slf4j/slf4j-simple

Command: `curl -s https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/maven-metadata.xml | grep -E "<latest>|<release>"`

```
    <latest>2.1.0-alpha1</latest>
    <release>2.1.0-alpha1</release>
```

Note: for slf4j-simple, Maven Central reports `2.1.0-alpha1` as `<release>`. It is a pre-release. The newest stable version in the same metadata is `2.0.20`.
