package com.memphis.aoc.solution.y2026.c05

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C05P1 : Y2026C05() {

    override val part = PART_1

    override fun getSolution(input: Set<Instruction>): Int {
        val queue = ArrayDeque<Int>()
        queue.add(0)

        val results = mutableSetOf<Int>()
        while (queue.isNotEmpty()) {
            val value = queue.removeLast()
            for (instruction in input) {
                val result = instruction.convert(value)
                if (result >= 10000)
                    continue

                if (results.contains(result))
                    continue

                queue.add(result)
                results.add(result)
            }
        }

        return results.sum()
    }

}
