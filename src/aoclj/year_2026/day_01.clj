(ns
  ^{:title      "Dusty Shed",
    :doc        "Module for solving Advent of Code 2026 Day 1 problem.",
    :url        "http://www.adventofcode.com/2026/day/1",
    :difficulty :xs,
    :year       2026,
    :day        1,
    :stars      2,
    :tags       [:frequency]}
  aoclj.year-2026.day-01
  (:require [aoclj.helpers.io :as io]
            [hyperfiddle.rcf :as rcf]))

(defn parse
  [raw-input]
  (let [freq (->> raw-input
                  io/lines
                  (map parse-long)
                  frequencies
                  (sort-by second))
        [least-3 most-3] ((juxt #(take 3 %) #(take-last 3 %)) freq)]
    [(map first least-3) (map first most-3)]))

(defn part-1
  [[_ most-3]]
  (apply * most-3))

(defn part-2
  [[least-3 _]]
  (apply * least-3))

(def solve (io/generic-solver part-1 part-2 parse))

(comment
  "<Explore>"
  (def raw-input
    (io/read-input-data 2026 1))

  (def input (parse raw-input))

  input

  (time (solve raw-input))
  "</Explore>")

;!zprint {:format :off}
(rcf/enable! false)
(rcf/tests
 (def input (parse (io/read-input-data 2026 1)))
 (solve (io/read-input-data 2026 1)) := [164978112 115458408])