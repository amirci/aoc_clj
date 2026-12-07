(ns aoc.2026.day03-test
  (:require [aoc.2026.day03 :as sut]
            [clojure.string :as s]
            [clojure.test :as t]))

(def puzzle-input
  (->> "resources/2026/day_03.txt"
       slurp
       s/split-lines))

(def one-square
  (->> ["#...#"
        "....."
        "....."
        "....."
        "#...#"

        ".#..#"
        "....."
        "....."
        ".#..#"
        "....."

        "....."
        "....."
        ".##.."
        ".##.."
        "....."

        "#.###"
        ".##.#"
        "##.##"
        ".#.#."
        ".##.#"]
       (partition 5)
       (mapv vec)))

(def two-squares
  [["#..#"
    ".##."
    ".##."
    "#..#"]

   ["#...#"
    "....."
    "..#.#"
    "....."
    "#.#.#"]

   ["#...#.."
    "......."
    "..#...#"
    "......."
    "#...#.."
    "......."
    "..#...#"]

   [".##.."
    ".##.#"
    "....."
    "#.##."
    "..##."]])


(def five-squares
  ["#.#.#"
   "....."
   "#.#.#"
   "....."
   "#.#.#"])

(def thirty-squares
  ["#####"
   "#####"
   "#####"
   "#####"
   "#####"])

(t/deftest part-1-count-squares
  (t/is (= 1 (sut/count-squares (one-square 0))))
  (t/is (= 1 (sut/count-squares (one-square 1))))
  (t/is (= 1 (sut/count-squares (one-square 2))))
  (t/is (= 1 (sut/count-squares (one-square 3))))
  (t/is (= 2 (sut/count-squares (two-squares 0))))
  (t/is (= 2 (sut/count-squares (two-squares 1))))
  (t/is (= 2 (sut/count-squares (two-squares 2))))
  (t/is (= 2 (sut/count-squares (two-squares 3))))
  (t/is (= 5 (sut/count-squares five-squares)))
  (t/is (= 30 (sut/count-squares thirty-squares)))
  (t/is (= 275 (sut/count-squares puzzle-input))))

(def one-square-with-rotations
  [["#...#"
    "....."
    "....."
    "....."
    "#...#"]

   [".#..."
    "....#"
    "....."
    "#...."
    "...#."]

   ["..#.."
    "....."
    "#...#"
    "....."
    "..#.."]

   ["....#.."
    "......."
    "#......"
    "......."
    "......#"
    "......."
    "..#...."]])

(def six-squares-with-rotations
  [["#..#..#"
    "......."
    "......."
    "#..#..#"
    "......."
    "......."
    "#..#..#"]

   ["..#...."
    "....#.."
    ".#....#"
    "...#..."
    "#....#."
    "..#...."
    "....#.."]])

(def five-squares-with-rotations
  ["#.###"
   ".##.#"
   "##.##"
   ".#.#."
   ".##.#"])

(def hundred-ninety-six-squares-with-rotations
  ["#######"
   "#######"
   "#######"
   "#######"
   "#######"
   "#######"
   "#######"])

(t/deftest part-2-count-squares-with-rotations
  (t/is (= 1 (sut/count-rotated-squares (one-square-with-rotations 0))))
  (t/is (= 1 (sut/count-rotated-squares (one-square-with-rotations 1))))
  (t/is (= 1 (sut/count-rotated-squares (one-square-with-rotations 2))))
  (t/is (= 1 (sut/count-rotated-squares (one-square-with-rotations 3))))
  (t/is (= 6 (sut/count-rotated-squares (six-squares-with-rotations 0))))
  (t/is (= 6 (sut/count-rotated-squares (six-squares-with-rotations 1))))
  (t/is (= 5 (sut/count-rotated-squares five-squares-with-rotations)))
  (t/is (= 196 (sut/count-rotated-squares hundred-ninety-six-squares-with-rotations)))
  (t/is (= 906 (sut/count-rotated-squares puzzle-input))))
