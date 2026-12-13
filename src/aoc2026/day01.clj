(ns aoc2026.day01)

(defn nums [res-name]
  (->> res-name
       clojure.java.io/resource
       slurp
       clojure.string/split-lines
       (map parse-long)))

(defn freqs [nums]
  (->> nums
       frequencies
       (sort-by second)))

(defn answer-01 [freqs]
  (->> freqs
       reverse
       (take 3)
       (map first)
       (apply *)))
;; => 51261734

(defn answer-02 [freqs]
  (->> freqs
       (take 3)
       (map first)
       (apply *)))
;; => 317759715

(defn -main []
  (let [res-name "day-01-input.txt"
        ns (nums res-name)
        fs (freqs ns)]
    (println (answer-01 fs))
    (println (answer-02 fs))))
