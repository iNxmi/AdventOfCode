package com.memphis.aoc.solution.y2015.c10

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C10P1 : Y2015C10() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: String): Any = iterate(input, 50).length

}
