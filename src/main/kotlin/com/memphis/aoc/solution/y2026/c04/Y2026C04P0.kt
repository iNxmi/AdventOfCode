package com.memphis.aoc.solution.y2026.c04

import com.memphis.aoc.challenge.Part.PART_0
import kotlin.math.max

object Y2026C04P0 : Y2026C04() {

    override val part = PART_0

    override fun getSolution(input: List<List<Color>>): Int {
        var result = 0

        for (barcode in input) {
            val pattern = getSmallestPattern(barcode)
            result += max(1, pattern.size)
        }

        return result
    }

}
