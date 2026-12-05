(ns aoc.2026.day02-test
  (:require [aoc.2026.day02 :as sut]
            [clojure.string :as s]
            [clojure.test :as t]))

(def puzzle-input
  (->> "resources/2026/day_02.txt"
       slurp
       s/split-lines
       first))

(t/deftest part-1-travel-distance
  (t/is (= 16 (sut/travel-distance "obbvb")))
  (t/is (= 11 (sut/travel-distance "roygbv")))
  (t/is (= 30 (sut/travel-distance "vbgyor")))
  (t/is (= 35 (sut/travel-distance "vvvvvv")))
  (t/is (= 3856 (sut/travel-distance puzzle-input))))

(t/deftest part-2-travel-distance-max
  (t/is (= 32 (sut/travel-distance-max "rybryb")))
  (t/is (= 33 (sut/travel-distance-max "vrvbvg")))
  (t/is (= 55 (sut/travel-distance-max "groovyyoyo")))
  (t/is (= 103 (sut/travel-distance-max "roygbvroygbvroygbv")))
  (t/is (= 6415 (sut/travel-distance-max puzzle-input))))
