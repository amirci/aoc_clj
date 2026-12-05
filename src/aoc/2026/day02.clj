(ns aoc.2026.day02)

(def waypoints "roygbv")

(def values (zipmap waypoints (range)))

(defn- distance [x y]
  (if (= x y)
    (count waypoints)
    (mod (- (values y) (values x)) 6)))

(def distances
  (->> (for [x waypoints y waypoints
             :let [key [x y]]] [key (distance x y)])
       (into {})))

(defn travel-distance [program]
  (->> program
       (reduce
        (fn [[wp total] c]
          [c (+ total (distances [wp c]))])
        [\r 0])
       second))

(defn- update-pending [{:keys [pending wp] :as state} next-wp]
  (-> state
      (update :pending dissoc next-wp)
      (assoc :wp next-wp)
      (update :total + (distances [wp next-wp]) (* (dec (pending next-wp)) (distances [next-wp next-wp])))))

(defn- choose-next-move
  "Each move is 6 minus its backward offset. Visiting colors in reverse
  cyclic order minimizes total offset; grouped repeats each travel a full 6."
  [{:keys [wp pending] :as state}]
  (->> (keys pending)
       (sort-by #(distances [wp %]) >)
       first
       (update-pending state)))

(def still-pending? (comp not-empty :pending))

(defn travel-distance-max [program]
  (let [freqs (frequencies program)]
    (->> {:wp \r :pending freqs :total 0}
         (iterate choose-next-move)
         (drop-while still-pending?)
         first
         :total)))

