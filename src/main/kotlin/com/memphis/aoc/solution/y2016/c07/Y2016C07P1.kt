package com.memphis.aoc.solution.y2016.c07

import com.memphis.aoc.challenge.Part.PART_1

object Y2016C07P1 : Y2016C07() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<IPv7>) = input.count { it.canSSL() }

}
