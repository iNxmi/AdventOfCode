package com.memphis.aoc.solution.y2024.c11

import com.memphis.aoc.challenge.Part.PART_0

object Y2024C11P0 : Y2024C11() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Map<Long, Long>) = solve(input, 25)

}
