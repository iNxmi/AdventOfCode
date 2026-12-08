package com.memphis.aoc.solution.y2015.c23

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C23P1 : Y2015C23() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<String>): Any {
        val registers = mutableMapOf<String, UInt>()
        registers["a"] = 1u

        simulate(registers, input)
        return registers["b"]!!
    }

}
