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
