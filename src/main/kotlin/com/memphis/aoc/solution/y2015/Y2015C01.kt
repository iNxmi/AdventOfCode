package com.memphis.aoc.solution.y2015

import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.exception.AOCExceptionNoSolutionFound
import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger

object Y2015C01 : Challenge<String>(2015, 1) {

    override fun getProcessedInput(raw: String) = raw

    override fun getSolutionA(log: KLogger, input: String): Any {
        val opening = input.count { it == '(' }
        val closing = input.count { it == ')' }
        return opening - closing
    }

    override fun getSolutionB(log: KLogger, input: String): Any {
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
