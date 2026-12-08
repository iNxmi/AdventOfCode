package com.memphis.aoc.solution.y2015.c01

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.exception.AOCExceptionNoSolutionFound

object Y2015C01P1 : Y2015C01() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: String): Any {
        var floor = 0
        input.forEachIndexed { index, char ->
            floor += when (char) {
                '(' -> 1
                ')' -> -1
                else -> throw AOCException(log, "Invalid character '$char'")
            }

            if (floor < 0)
                return index + 1
        }

        throw AOCExceptionNoSolutionFound(log)
    }

}
