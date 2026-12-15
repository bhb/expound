(ns expound.test-runner
  (:require [cljs.test :as ct :include-macros true]
            [expound.alpha-test]
            [expound.paths-test]
            [expound.printer-test]
            [expound.print-length-test]
            [expound.problems-test]
            [expound.test-utils]
            [expound.specs-test]
            [expound.spell-spec-test]
            [expound.util-test]))

(enable-console-print!)

;; Exit non-zero when any test fails or errors, so bin/tests (and CI) fail
(defmethod ct/report [::ct/default :end-run-tests] [m]
  (when-not (ct/successful? m)
    (set! (.-exitCode js/process) 1)))

(defn -main [& _args]
  (ct/run-all-tests #"expound\..*-test"))

(set! *main-cli-fn* -main)
