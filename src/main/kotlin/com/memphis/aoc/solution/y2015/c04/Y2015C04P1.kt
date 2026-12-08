package com.memphis.aoc.solution.y2015.c04

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C04P1 : Y2015C04() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: String) = crack(input, "000000")

}
