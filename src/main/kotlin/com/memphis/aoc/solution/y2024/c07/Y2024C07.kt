package com.memphis.aoc.solution.y2024.c07

import com.memphis.aoc.challenge.Challenge.CHALLENGE_07
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024

abstract class Y2024C07 : Solution<List<Y2024C07.Equation>>() {

    override val year = YEAR_2024
    override val challenge = CHALLENGE_07

    data class Equation(
        val solution: Long,
        val numbers: List<Int>
    )

    override fun getProcessedInput(raw: String): List<Equation> {
        val equations = mutableListOf<Equation>()

        val lines = raw.lines()
        for (line in lines) {
            val solution = line.split(":")[0].trim().toLong()
            val numbers = line.split(":")[1].trim().split(" ").map { it.trim().toInt() }.toList()
            equations.add(Equation(solution, numbers))
        }

        return equations
    }

}
