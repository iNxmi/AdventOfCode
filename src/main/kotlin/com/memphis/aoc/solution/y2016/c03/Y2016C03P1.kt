package com.memphis.aoc.solution.y2016.c03

import com.memphis.aoc.challenge.Part.PART_1

object Y2016C03P1 : Y2016C03() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Int>): Any {
        var count = 0
        for (i in 0..<input.size step 9)
            for (j in 0..2) {
                val x = input[i + j]
                val y = input[i + j + 3]
                val z = input[i + j + 6]

                if (condition(x, y, z))
                    count++
            }

        return count
    }

}
