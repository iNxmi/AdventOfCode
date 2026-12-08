package com.memphis.aoc.solution.y2026.c01

import com.memphis.aoc.challenge.Part.PART_0

object Y2026C01P0 : Y2026C01() {

    override val part = PART_0

    override fun getSolution(input: List<Int>): Int {
        val sorted = getSorted(input)
        return sorted[0] * sorted[1] * sorted[2]
    }

}
