package com.memphis.aoc.solution.y2015.c03

import com.memphis.aoc.challenge.Challenge.CHALLENGE_03
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.solution.common.Direction

abstract class Y2015C03 : Solution<List<Direction>>() {

    override val year = YEAR_2015
    override val challenge = CHALLENGE_03

    override fun getProcessedInput(raw: String) = raw.map { char ->
        when (char) {
            '^' -> Direction.UP
            'v' -> Direction.DOWN
            '<' -> Direction.LEFT
            '>' -> Direction.RIGHT
            else -> throw AOCException(log, "Character '$char' is not valid")
        }
    }

}
