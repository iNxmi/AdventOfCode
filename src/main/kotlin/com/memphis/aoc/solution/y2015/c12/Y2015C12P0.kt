package com.memphis.aoc.solution.y2015.c12

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C12P0 : Y2015C12() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Input) = sum(input.raw)

}
