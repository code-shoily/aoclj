(ns aoclj.year-2026.solver
  (:require [aoclj.helpers.io :refer [read-input-data]]
            [aoclj.year-2026.day-01 :as day-01]
            [aoclj.year-2026.day-02 :as day-02]))

(def ^:const year 2026)

(defn solve
  [day]
  (let [read-input (partial read-input-data year)]
    (case day
      1 (day-01/solve (read-input day))
      2 (day-02/solve (read-input day))
      (format "[ERROR] %s/%s was not solved" year day))))
