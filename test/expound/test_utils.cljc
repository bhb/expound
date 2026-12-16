(ns expound.test-utils
  (:require [clojure.spec.alpha :as s]
            #?(:cljs
               [clojure.spec.test.alpha :as st]
               ;; FIXME
               ;; orchestra is supposed to work with cljs but
               ;; it isn't working for me right now
               #_[orchestra-cljs.spec.test :as st]
               :clj [orchestra.spec.test :as st])
            [expound.alpha :as expound]
            [expound.util :as util]
            [clojure.test.check.generators :as gen]))

(defn check-spec-assertions [test-fn]
  (s/check-asserts true)
  (test-fn)
  (s/check-asserts false))

(defn instrument-all [test-fn]
  (binding [s/*explain-out* (expound/custom-printer {:theme :figwheel-theme})]
    (st/instrument)
    (test-fn)
    (st/unstrument)))

(defn contains-nan? [x]
  (boolean (some util/nan? (tree-seq coll? identity x))))

(def any-printable-wo-nan (gen/such-that (complement contains-nan?)
                                         gen/any-printable))
