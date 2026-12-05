package com.memphis.aoc

val YEAR_RANGE = 2015..2026
val CHALLENGE_RANGE = buildMap {
    //2015 to 2024 each 25 challenges
    for (year in 2015..2024)
        put(year, 1..25)

    //Since 2025 only 12 challenges
    //https://adventofcode.com/2025/about#faq_num_days
    for (year in 2025..2026)
        put(year, 1..12)
}