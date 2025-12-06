(ns aoc.core
  (:require [clojure.string :as str]))

(defn adder [unit num] (let [result ((resolve (symbol (first unit))) num (second unit))] (if (> result 99) (mod result 100) (if (< result 0) (+ result 100) result))))

(defn reducer [arr] (loop [remain arr zeroes 0 num 50] (if (empty? remain) zeroes (let [[unit & remaining] remain result (adder unit num)] (recur remaining (if (= 0 result) (inc zeroes) zeroes) result)))))

(defn get-ops
  "Get the numbers and operations"
  []
  (let [start 50] (reducer (map (fn [s] (update-in (str/split (str/replace (str/replace s "R" "+ ") "L" "- ") #" ") [1] (fn [n] (let [t (Integer/parseInt n)] (if (< 99 t) (mod t 100) t))))) (str/split (slurp "./in") #"\n")))))
