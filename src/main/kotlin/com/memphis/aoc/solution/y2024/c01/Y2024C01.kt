package com.memphis.aoc.solution.y2024.c01

import com.memphis.aoc.challenge.Challenge.CHALLENGE_01
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024

abstract class Y2024C01(part: Part) : Solution<Y2024C01.Input>(YEAR_2024, CHALLENGE_01, part) {

    data class Input(
        val left: List<Int>,
        val right: List<Int>
    )

    override fun getProcessedInput(raw: String): Input {
        val lines = raw.replace(" ", "").lines()

        val left = lines.map { it.substring(0, it.length / 2).toInt() }.sorted().toList()
        val right = lines.map { it.substring(it.length / 2, it.length).toInt() }.sorted().toList()

        return Input(left, right)
    }

}
