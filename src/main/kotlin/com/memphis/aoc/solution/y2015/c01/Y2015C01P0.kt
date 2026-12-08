package com.memphis.aoc.solution.y2015.c01

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C01P0 : Y2015C01() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: String): Any {
        val opening = input.count { it == '(' }
        val closing = input.count { it == ')' }
        return opening - closing
    }

}
