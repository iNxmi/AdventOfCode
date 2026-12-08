package com.memphis.aoc.solution.y2015.c20

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.exception.AOCExceptionNoSolutionFound
import com.memphis.aoc.extension.divisors

object Y2015C20P1 : Y2015C20() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Int): Any {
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
