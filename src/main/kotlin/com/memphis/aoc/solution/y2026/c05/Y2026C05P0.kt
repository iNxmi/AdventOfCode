package com.memphis.aoc.solution.y2026.c05

import com.memphis.aoc.challenge.Part.PART_0

object Y2026C05P0 : Y2026C05() {

    override val part = PART_0

    override fun getSolution(input: Set<Instruction>): Int {
        val results = mutableSetOf<Int>()

        for (instructionA in input)
            for (instructionB in input)
                for (instructionC in input) {
                    var value = 0
                    value = instructionA.convert(value)
                    value = instructionB.convert(value)
                    value = instructionC.convert(value)
                    results.add(value)
                }

        return results.sum()
    }

}
