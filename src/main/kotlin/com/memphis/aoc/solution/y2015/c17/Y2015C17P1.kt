package com.memphis.aoc.solution.y2015.c17

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C17P1 : Y2015C17() {

    override val part = PART_1

    private fun getMinimalCombinations(values: List<Int>, target: Int): List<List<Int>> {
        val combinations = getCombinations(values, target)
        val sorted = combinations.sortedBy { it.size }
        val min = sorted[0].size

        return combinations.filter { it.size == min }
    }

    override fun getSolution(input: List<Int>) = getMinimalCombinations(input, 150).size

}
