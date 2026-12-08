package com.memphis.aoc.solution.y2015.c07

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C07P0 : Y2015C07() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Map<String, String>) = evaluate(
        mutableMapOf(),
        input,
        "a"
    ).toInt()

}
