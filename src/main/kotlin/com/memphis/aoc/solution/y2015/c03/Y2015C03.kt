package com.memphis.aoc.solution.y2015.c03

import com.memphis.aoc.challenge.Challenge.CHALLENGE_03
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.solution.common.Direction

abstract class Y2015C03(part: Part) : Solution<List<Direction>>(YEAR_2015, CHALLENGE_03, part) {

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
