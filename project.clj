(defproject hden/debezium-embedded "4.0.0-SNAPSHOT"
  :description "A Clojure wrapper for the debezium-embedded engine."
  :url "https://github.com/hden/debezium-embedded"
  :license {:name "Apache License 2.0"
            :url "http://www.apache.org/licenses/LICENSE-2.0"}
  :dependencies [[org.clojure/clojure "1.12.8"]
                 [camel-snake-kebab "0.4.3"]
                 [io.debezium/debezium-embedded "3.7.1.Final"]]
  :plugins [[lein-cloverage "1.2.4"]]
  :profiles {:dev {:global-vars {*warn-on-reflection* true}
                   :dependencies [[funcool/promesa "12.1.0-809"]
                                  ;; [org.slf4j/slf4j-simple "2.0.20"]
                                  [io.debezium/debezium-connector-postgres "3.8.0.Final"]]}}
  :repl-options {:init-ns debezium-embedded.core})
