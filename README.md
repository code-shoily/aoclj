# aoclj -- AdventOfCode with Clojure

[Advent of Code](https://adventofcode.com) puzzle solutions in Clojure (2015 - 2026).

## Commands

* To run a solution: `./bin/solve.sh <year> <day>` (or `clj -M -m aoclj.core solve <year> <day>`). Will display error if the day is not solved yet.
* To generate artifacts to solve a new problem: `./bin/gen.sh <year> <day>` (or `clj -M -m aoclj.core gen <year> <day>`). Will not over-write if file existed.
* To update the READMEs with latest progress/stars: `./bin/stats.sh` (or `clj -M -m aoclj.core update-stats`).
* To run tests: `clj -M:test`
* I've tried to document important pieces of the code, you can view the documentation in literate programming style with the command `clj -M:marginalia`.

## Progress
### :star: 235/600 :dart: 365 :trophy: 118/300 :dart: 182

| Day | [2015](src/aoclj/year_2015) | [2016](src/aoclj/year_2016) | [2017](src/aoclj/year_2017) | [2018](src/aoclj/year_2018) | [2019](src/aoclj/year_2019) | [2020](src/aoclj/year_2020) | [2021](src/aoclj/year_2021) | [2022](src/aoclj/year_2022) | [2023](src/aoclj/year_2023) | [2024](src/aoclj/year_2024) | [2025](src/aoclj/year_2025) | [2026](src/aoclj/year_2026) |
|:---:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|
| :star: | 26 | 28 | 22 | 11 | 8 | 24 | 22 | 22 | 20 | 24 | 24 | 4 |
| 1 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |
| 2 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |
| 3 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 4 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 5 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 6 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 7 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :2nd_place_medal: |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 8 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 9 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |
| 10 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   | :1st_place_medal: | :1st_place_medal: |   |
| 11 | :1st_place_medal: |   |   |   |   |   |   |   |   | :1st_place_medal: | :1st_place_medal: |   |
| 12 | :1st_place_medal: |   |   |   |   | :1st_place_medal: |   |   |   |   | :1st_place_medal: |   |
| 13 |   |   |   |   |   |   |   |   |   |   |   |   |
| 14 |   | :1st_place_medal: |   |   |   |   |   |   |   |   |   |   |
| 15 |   |   |   |   |   |   |   |   |   |   |   |   |
| 16 |   |   |   |   |   |   |   |   |   |   |   |   |
| 17 |   |   |   |   |   |   |   |   |   |   |   |   |
| 18 |   | :1st_place_medal: |   |   |   |   |   |   |   |   |   |   |
| 19 |   | :1st_place_medal: |   |   |   |   |   |   |   |   |   |   |
| 20 |   |   |   |   |   |   |   |   |   |   |   |   |
| 21 |   |   |   |   |   |   |   |   |   |   |   |   |
| 22 |   |   |   |   |   |   |   |   |   |   |   |   |
| 23 |   |   |   |   |   |   |   |   |   |   |   |   |
| 24 |   |   |   |   |   |   |   |   |   |   |   |   |
| 25 | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |   | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: | :1st_place_medal: |   |   |
