package com.memphis.aoc.solution.y2015.c11

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C11P1 : Y2015C11() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: String) = find(Y2015C11P0.getSolution(input))

}
