package com.memphis.aoc.solution.y2026.c05

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C05P1 : Y2026C05(PART_1) {

    override fun getSolution(input: Set<Instruction>): Int {
        val stack = ArrayDeque<Int>()
        stack.add(0)

        val results = mutableSetOf<Int>()
        while (stack.isNotEmpty()) {
            val value = stack.removeLast()
            for (instruction in input) {
                val result = instruction.convert(value)
                if (result >= 10000)
                    continue

                if (results.contains(result))
                    continue

                stack.add(result)
                results.add(result)
            }
        }

        return results.sum()
    }

}
