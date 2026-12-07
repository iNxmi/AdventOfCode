package com.memphis.aoc.solution.y2026.c01

import com.memphis.aoc.challenge.Challenge.CHALLENGE_01
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026

abstract class Y2026C01(part: Part) : Solution<List<Int>>(YEAR_2026, CHALLENGE_01, part) {

    override fun getProcessedInput(raw: String) = raw.lines().map { it.toInt() }

    protected fun getSorted(numbers: List<Int>) = numbers.groupingBy { it }
        .eachCount().entries
        .sortedWith(
            compareByDescending<Map.Entry<Int, Int>> { it.value }
                .thenByDescending { it.key }
        ).map { it.key }

}
