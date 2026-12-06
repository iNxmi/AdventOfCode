package com.memphis.aoc.solution.y2025

import com.memphis.aoc.challenge.Challenge
import com.memphis.aoc.solution.y2025.Y2025C06.Problem
import io.github.oshai.kotlinlogging.KLogger

object Y2025C06 : Challenge<List<Problem>>(2025, 6) {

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

    override fun getSolutionA(log: KLogger, input: List<Problem>) = input.sumOf {
        if (it.operation == Operation.MULTIPLICATION) {
            var result = it.numbers[0]
            for (i in 1 until it.numbers.size)
                result *= it.numbers[i]
            result
        } else {
            it.numbers.sum()
        }
    }

    override fun getSolutionB(log: KLogger, input: List<Problem>) = null

}