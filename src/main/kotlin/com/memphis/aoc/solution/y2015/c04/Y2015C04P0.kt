package com.memphis.aoc.solution.y2015.c04

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C04P0 : Y2015C04() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: String) = crack(input, "00000")

}
