package com.memphis.aoc.solution.y2026.c01

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C01P1 : Y2026C01() {

    override val part = PART_1

    override fun getSolution(input: List<Int>): Int {
        val sorted = getSorted(input)
        val size = sorted.size
        return sorted[size - 1] * sorted[size - 2] * sorted[size - 3]
    }

}
