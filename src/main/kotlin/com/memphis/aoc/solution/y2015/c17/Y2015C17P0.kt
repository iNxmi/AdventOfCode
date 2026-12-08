package com.memphis.aoc.solution.y2015.c17

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C17P0 : Y2015C17() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Int>) = getCombinations(input, 150).size

}
