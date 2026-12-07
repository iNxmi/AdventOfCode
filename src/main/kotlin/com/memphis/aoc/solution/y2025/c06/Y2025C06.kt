package com.memphis.aoc.solution.y2025.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025

abstract class Y2025C06(part: Part) : Solution<List<Y2025C06.Problem>>(YEAR_2025, CHALLENGE_06, part) {

    enum class Operation {
        MULTIPLICATION, ADDITION
    }

    data class Problem(
        val numbers: List<Long>,
        val operation: Operation
    )

    override fun getProcessedInput(raw: String): List<Problem> {

        val normalized = raw.replace(Regex("[ \\t]+"), " ")
        val lines = normalized.lines().map { line -> line.trim() }

        val problems = mutableListOf<Problem>()
        for (i in 0 until lines[0].split(" ").size) {

            val numbers = mutableListOf<Long>()
            for (lineIndex in 0 until lines.size - 1)
                numbers.add(lines[lineIndex].split(" ")[i].toLong())

            val problem = Problem(
                numbers,
                if (lines[lines.size - 1].split(" ")[i] == "+") Operation.ADDITION else Operation.MULTIPLICATION
            )

            problems.add(problem)
        }

        return problems
    }

}
