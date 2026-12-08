package com.memphis.aoc.solution.y2016.c03

import com.memphis.aoc.challenge.Part.PART_0

object Y2016C03P0 : Y2016C03() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Int>): Any {
        var count = 0
        for (i in 0..<(input.size / 3)) {
            val x = input[i * 3]
            val y = input[i * 3 + 1]
            val z = input[i * 3 + 2]

            if (condition(x, y, z))
                count++
        }

        return count
    }

}
