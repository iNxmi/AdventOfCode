package com.memphis.aoc.solution.y2016.c02

import com.memphis.aoc.challenge.Challenge.CHALLENGE_02
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016
import com.memphis.aoc.solution.common.Direction

abstract class Y2016C02 : Solution<List<List<Direction>>>() {

    override val year = YEAR_2016
    override val challenge = CHALLENGE_02

    override fun getProcessedInput(raw: String) = raw.lines().map { line ->
        line.toCharArray().map { char ->
            when (char) {
                'U' -> Direction.UP
                'D' -> Direction.DOWN
                'L' -> Direction.LEFT
                'R' -> Direction.RIGHT
                else -> throw IllegalArgumentException("Character '$char' is illegal")
            }
        }
    }

}
