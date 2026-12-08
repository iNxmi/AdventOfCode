package com.memphis.aoc.solution.y2024.c11

import com.memphis.aoc.challenge.Part.PART_1

object Y2024C11P1 : Y2024C11() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Map<Long, Long>) = solve(input, 75)

}
