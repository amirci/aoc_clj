(ns aoc.2026.day03)

(defn- ->tree-map [forest]
  (->> (for [row (range (count forest))
             col (range (count (first forest)))
             :when (= \# (get-in forest [row col]))]
         [row col])
       (reduce
        (fn [acc [row col]] (update acc row (fnil conj #{}) col))
        {})))

(defn- square? [trees row left right]
  (let [bottom-row (+ row (- right left))
        columns (get trees bottom-row #{})]
    (and (contains? columns left)
         (contains? columns right))))

(defn- possible-squares [trees]
  (for [[row columns] trees
        left columns
        right columns
        :when (< left right)
        :when (square? trees row left right)]
    [row left right]))

(defn count-squares [forest]
  (->> forest
       ->tree-map
       possible-squares
       count))

(defn- ->tree-set [forest]
  (->> (for [row (range (count forest))
             col (range (count (first forest)))
             :when (= \# (get-in forest [row col]))]
         [row col])
       set))

(defn- rotated-corners [[row1 col1] [row2 col2]]
  (let [dr (- row2 row1)
        dc (- col2 col1)]
    [[(+ row2 dc) (- col2 dr)]
     [(+ row1 dc) (- col1 dr)]]))

(defn- right-and-not-up? [[row1 col1] [row2 col2]]
  (and (<= row1 row2) (< col1 col2)))

(defn- possible-rotated-squares [trees]
  (for [tree1 trees
        tree2 trees
        :when (right-and-not-up? tree1 tree2)
        :let [[tree3 tree4] (rotated-corners tree1 tree2)]
        :when (and (contains? trees tree3) (contains? trees tree4))]
    [tree1 tree2 tree3 tree4]))

(defn count-rotated-squares [forest]
  (->> forest
       ->tree-set
       possible-rotated-squares
       count))
