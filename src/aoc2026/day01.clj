(ns aoc2026.day01)

(def nums (->> "day-01-input.txt"
               clojure.java.io/resource
               slurp
               clojure.string/split-lines
               (map parse-long)))

(def freqs
  (->> nums
       frequencies
       (sort-by second)))

(def answer-01
  (->> freqs
       reverse
       (take 3)
       (map first)
       (apply *)))
;; => 51261734

(def answer-02
  (->> freqs
       (take 3)
       (map first)
       (apply *)))
;; => 317759715
