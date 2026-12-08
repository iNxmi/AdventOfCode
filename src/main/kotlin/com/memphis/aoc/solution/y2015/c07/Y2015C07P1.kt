package com.memphis.aoc.solution.y2015.c07

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C07P1 : Y2015C07() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Map<String, String>): Any {
        val rewired = input.toMutableMap()
        rewired["b"] = Y2015C07P0.getSolution(input).toString()

        return evaluate(
            mutableMapOf(),
            rewired,
            "a"
        ).toInt()
    }

}
