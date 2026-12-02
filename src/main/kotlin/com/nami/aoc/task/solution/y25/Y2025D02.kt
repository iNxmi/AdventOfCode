package com.nami.aoc.task.solution.y25

import com.nami.aoc.print
import com.nami.aoc.task.Part
import com.nami.aoc.task.Task

class Y2025D02 : Task<Set<LongRange>>(2025, 2) {

    override fun getProcessedInput(raw: String) = raw.split(",").map { range ->
        val split = range.split("-")
        val first = split.first().toLong()
        val last = split.last().toLong()
        LongRange(first, last)
    }.toSet()

    private fun solve(ranges: Set<LongRange>, regex: Regex) =
        ranges.flatMap { it.toSet() }.filter { it.toString().matches(regex) }.sum()

    override fun getPartA() = object : Part.A<Set<LongRange>>(task = this, bonus = 5.0) {
        override fun solve(input: Set<LongRange>) = solve(input, Regex("(.+)\\1"))
    }

    override fun getPartB() = object : Part.B<Set<LongRange>>(task = this, bonus = 10.0) {
        override fun solve(input: Set<LongRange>) = solve(input, Regex("(.+)\\1+"))
    }

}

//fun main() = Y2025D02().getTestVerifications().print()
//fun main() = Y2025D02().getResults().print()
//fun main() = Y2025D02().getVerifications().print()