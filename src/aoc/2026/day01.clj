(ns aoc.2026.day01)


(defn- three-top-common-ids-by [op ids]
  (->> ids
       frequencies
       (sort-by second op)
       (take 3)
       (map first)
       (apply *)))

(def three-most-common-ids (partial three-top-common-ids-by >))

(def three-least-common-ids (partial three-top-common-ids-by <))
