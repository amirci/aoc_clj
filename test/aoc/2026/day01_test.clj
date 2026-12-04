(ns aoc.2026.day01-test
  (:require [aoc.2026.day01 :as sut]
            [clojure.string :as s]
            [clojure.test :as t]))


(def sample
  [57
   57
   55
   57
   76
   78
   57
   45
   43
   78
   43
   76
   43
   78
   57
   45
   57
   76
   43
   43
   76])


(def parse-int #(Integer/parseInt %))

(def puzzle-input
  (->> "resources/2026/day_01.txt"
       slurp
       s/split-lines
       (map parse-int)))

(t/deftest part-1-most-frequent-id
  (t/is (= 186276 (sut/three-most-common-ids sample)))
  (t/is (= 294403265 (sut/three-most-common-ids puzzle-input))))

(t/deftest part-2-least-frequent-id
  (t/is (= 193050 (sut/three-least-common-ids sample)))
  (t/is (= 27766011 (sut/three-least-common-ids puzzle-input))))
