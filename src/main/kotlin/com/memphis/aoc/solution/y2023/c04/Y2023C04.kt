package com.memphis.aoc.solution.y2023.c04

import com.memphis.aoc.challenge.Challenge.CHALLENGE_04
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2023

abstract class Y2023C04 : Solution<List<Y2023C04.Card>>() {

    override val year = YEAR_2023
    override val challenge = CHALLENGE_04

    data class Card(val id: Int, val winning: Set<Int>, val actual: Set<Int>) {
        fun getMatchingCount() = actual.count { it in winning }
    }

    override fun getProcessedInput(raw: String) = raw.lines().withIndex().map { (index, line) ->
        val winningLine = Regex(":(.*)\\|").find(line)!!.groupValues[1]
        val winning = Regex("\\d+").findAll(winningLine).map { it.value.toInt() }

        val actualLine = Regex("\\|(.*)").find(line)!!.groupValues[1]
        val actual = Regex("\\d+").findAll(actualLine).map { it.value.toInt() }

        Card(index + 1, winning.toSet(), actual.toSet())
    }

}
