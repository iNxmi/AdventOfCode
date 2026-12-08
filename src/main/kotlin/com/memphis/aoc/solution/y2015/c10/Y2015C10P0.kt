package com.memphis.aoc.solution.y2015.c10

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C10P0 : Y2015C10() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: String): Any = iterate(input, 40).length

}
