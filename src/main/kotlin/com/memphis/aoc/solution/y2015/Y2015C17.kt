package com.memphis.aoc.solution.y2015

import com.memphis.aoc.challenge.Challenge
import com.memphis.aoc.extension.combinations
import io.github.oshai.kotlinlogging.KLogger

object Y2015C17 : Challenge<List<Int>>(2015, 17) {

    override fun getProcessedInput(raw: String) = raw.lines().map { it.toInt() }

    private fun getCombinations(values: List<Int>, target: Int) = values.combinations().filter { it.sum() == target }

    private fun getMinimalCombinations(values: List<Int>, target: Int): List<List<Int>> {
        val combinations = getCombinations(values, target)
        val sorted = combinations.sortedBy { it.size }
        val min = sorted[0].size

        return combinations.filter { it.size == min }
    }

    override fun getSolutionA(log: KLogger, input: List<Int>) = getCombinations(input, 150).size

    override fun getSolutionB(log: KLogger, input: List<Int>) = getMinimalCombinations(input, 150).size

}