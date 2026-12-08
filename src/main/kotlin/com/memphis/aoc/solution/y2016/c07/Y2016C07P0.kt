package com.memphis.aoc.solution.y2016.c07

import com.memphis.aoc.challenge.Part.PART_0

object Y2016C07P0 : Y2016C07() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<IPv7>) = input.count { it.canTLS() }

}
