package com.memphis.aoc.solution.y2025.c01

import com.memphis.aoc.challenge.Part.PART_0

object Y2025C01P0 : Y2025C01() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Rotation>): Int {
        var position = DIAL_START
        val result = input.count {
            position = (position + it.numeric).mod(DIAL_SIZE)
            position == 0
        }
        return result
    }

}
