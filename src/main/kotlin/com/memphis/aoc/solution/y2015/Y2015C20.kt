package com.memphis.aoc.solution.y2015

import com.memphis.aoc.exception.AOCExceptionNoSolutionFound
import com.memphis.aoc.challenge.Challenge
import com.memphis.aoc.extension.divisors
import io.github.oshai.kotlinlogging.KLogger

object Y2015C20 : Challenge<Int>(2015, 20) {

    override fun getProcessedInput(raw: String) = raw.toInt()

    override fun getSolutionA(log: KLogger, input: Int): Any {
        for (house in 1..input) {
            val presents = house.divisors().sum() * 10
            if (presents >= input)
                return house
        }

        throw AOCExceptionNoSolutionFound(log)
    }

    override fun getSolutionB(log: KLogger, input: Int): Any {
        for (house in 1..input) {
            val presents = house.divisors()
                .filterNot { divisor -> divisor * 50 < house }
                .sum() * 11
            if (presents >= input)
                return house
        }

        throw AOCExceptionNoSolutionFound(log)
    }

}