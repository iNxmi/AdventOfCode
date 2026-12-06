package com.memphis.aoc.solution.y2025

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger

object Y2025C02 : Challenge<Set<LongRange>>(2025, 2) {

    override fun getProcessedInput(raw: String) = raw.split(",").map { range ->
        val split = range.split("-")
        val first = split.first().toLong()
        val last = split.last().toLong()
        LongRange(first, last)
    }.toSet()

    private fun solve(ranges: Set<LongRange>, regex: Regex) =
        ranges.flatMap { it.toSet() }.filter { it.toString().matches(regex) }.sum()

    override fun getSolutionA(log: KLogger, input: Set<LongRange>) = solve(input, Regex("(.+)\\1"))

    override fun getSolutionB(log: KLogger, input: Set<LongRange>) = solve(input, Regex("(.+)\\1+"))

}