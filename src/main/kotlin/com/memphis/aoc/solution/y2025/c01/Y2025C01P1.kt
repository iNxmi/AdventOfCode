package com.memphis.aoc.solution.y2025.c01

import com.memphis.aoc.challenge.Part.PART_1

object Y2025C01P1 : Y2025C01() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Rotation>): Int {
        var position = DIAL_START
        val result = input.sumOf { rotation ->
            (0..<rotation.amount).count { _ ->
                position = (position + rotation.direction.sign).mod(DIAL_SIZE)
                position == 0
            }
        }
        return result
    }

}
