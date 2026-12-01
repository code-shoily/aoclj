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
  (let [sorted-freq      (->> (io/lines raw-input)
                              (map parse-long)
                              frequencies
                              (sort-by second)
                              (map first))
        [most-3 least-3] ((juxt #(take-last 3 %)
                                #(take 3 %))
                          sorted-freq)]
    [most-3 least-3]))

(defn solve [raw-input] (mapv #(apply * %) (parse raw-input)))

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