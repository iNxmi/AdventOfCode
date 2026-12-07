package com.memphis.aoc.solution.y2024.c07

import com.memphis.aoc.challenge.Challenge.CHALLENGE_07
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024

abstract class Y2024C07(part: Part) : Solution<List<Y2024C07.Equation>>(YEAR_2024, CHALLENGE_07, part) {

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
