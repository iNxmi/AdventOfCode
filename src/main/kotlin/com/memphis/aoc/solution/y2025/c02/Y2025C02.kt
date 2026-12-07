package com.memphis.aoc.solution.y2025.c02

import com.memphis.aoc.challenge.Challenge.CHALLENGE_02
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025

abstract class Y2025C02(part: Part) : Solution<Set<LongRange>>(YEAR_2025, CHALLENGE_02, part) {

    override fun getProcessedInput(raw: String) = raw.split(",").map { range ->
        val split = range.split("-")
        val first = split.first().toLong()
        val last = split.last().toLong()
        LongRange(first, last)
    }.toSet()

    protected fun solve(ranges: Set<LongRange>, regex: Regex) =
        ranges.flatMap { it.toSet() }.filter { it.toString().matches(regex) }.sum()

}
