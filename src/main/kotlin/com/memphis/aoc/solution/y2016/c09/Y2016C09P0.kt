package com.memphis.aoc.solution.y2016.c09

import com.memphis.aoc.challenge.Part.PART_0

object Y2016C09P0 : Y2016C09() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: String): Any {
        var result = input
        var cursor = 0
        while (true) {
            val match = Regex("\\((\\d+)x(\\d+)\\)").find(result, cursor) ?: return result.length
            val length = match.groupValues[1].toInt()
            val repetition = match.groupValues[2].toInt()

            result = result.replaceRange(
                match.range.start,
                match.range.endInclusive + length + 1,
                result.substring(match.range.endInclusive + 1, match.range.endInclusive + 1 + length)
                    .repeat(repetition)
            )
            cursor = match.range.start + length * repetition
        }
    }

}
