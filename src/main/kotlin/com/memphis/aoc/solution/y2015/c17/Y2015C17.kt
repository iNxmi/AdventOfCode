package com.memphis.aoc.solution.y2015.c17

import com.memphis.aoc.challenge.Challenge.CHALLENGE_17
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import com.memphis.aoc.extension.combinations

abstract class Y2015C17(part: Part) : Solution<List<Int>>(YEAR_2015, CHALLENGE_17, part) {

    override fun getProcessedInput(raw: String) = raw.lines().map { it.toInt() }

    protected fun getCombinations(values: List<Int>, target: Int) = values.combinations().filter { it.sum() == target }

}
