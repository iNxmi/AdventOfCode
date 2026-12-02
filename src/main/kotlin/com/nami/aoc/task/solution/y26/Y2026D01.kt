package com.nami.aoc.task.solution.y26

import com.nami.aoc.print
import com.nami.aoc.task.Part
import com.nami.aoc.task.Task

class Y2026D01 : Task<List<Int>>(2026, 1) {

    override fun getProcessedInput(raw: String) = raw.lines().map { it.toInt() }

    private fun getSorted(numbers: List<Int>) = numbers.groupingBy { it }
        .eachCount().entries
        .sortedWith(
            compareByDescending<Map.Entry<Int, Int>>{ it.value }
                .thenByDescending{ it.key }
        ).map{ it.key }

    override fun getPartA() = object : Part.A<List<Int>>(this) {
        override fun solve(input: List<Int>) : Int {
            val sorted = getSorted(input)
            return sorted[0] * sorted[1] * sorted[2]
        }
    }

    override fun getPartB() = object : Part.B<List<Int>>(this) {
        override fun solve(input: List<Int>) : Int {
            val sorted = getSorted(input)
            val size = sorted.size
            return sorted[size - 1] * sorted[size - 2] * sorted[size - 3]
        }
    }

}

//fun main() = Y2026D01().getTestVerifications().print()
//fun main() = Y2026D01().getResults().print()
//fun main() = Y2026D01().getVerifications().print()