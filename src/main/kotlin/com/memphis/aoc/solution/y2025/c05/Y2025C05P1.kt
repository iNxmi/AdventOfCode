package com.memphis.aoc.solution.y2025.c05

import com.memphis.aoc.challenge.Part.PART_1
import kotlin.math.max

object Y2025C05P1 : Y2025C05() {

    override val part = PART_1
    override val bonus = 10.0

    private fun merge(ranges: Set<LongRange>): Set<LongRange> {
        val sorted = ranges.sortedBy { it.first }

        val merged = mutableListOf<LongRange>()
        merged.add(sorted.first())

        for ((index, range) in sorted.withIndex()) {
            if (index == 0)
                continue

            val lastRange = merged[merged.lastIndex]
            if (lastRange.last >= range.first)
                merged[merged.lastIndex] = LongRange(lastRange.first, max(lastRange.last, range.last))
            else
                merged.add(range)
        }

        return merged.toSet()
    }

    override fun getSolution(input: Database) = merge(input.ranges).sumOf { it.last - it.first + 1 }

}
