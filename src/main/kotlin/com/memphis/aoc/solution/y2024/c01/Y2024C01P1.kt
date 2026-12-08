package com.memphis.aoc.solution.y2024.c01

import com.memphis.aoc.challenge.Part.PART_1

object Y2024C01P1 : Y2024C01() {

    override val part = PART_1
    override val bonus = 7.0

    override fun getSolution(input: Input): Any {
        var value = 0
        for (number in input.left) {
            val count = input.right.count { it == number }
            value += number * count
        }

        return value
    }

}
