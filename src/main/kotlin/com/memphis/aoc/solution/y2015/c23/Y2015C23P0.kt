package com.memphis.aoc.solution.y2015.c23

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C23P0 : Y2015C23() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<String>): Any {
        val registers = mutableMapOf<String, UInt>()
        simulate(registers, input)
        return registers["b"]!!
    }

}
