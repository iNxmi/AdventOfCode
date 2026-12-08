package com.memphis.aoc.solution.y2015.c20

import com.memphis.aoc.challenge.Part.PART_0
import com.memphis.aoc.exception.AOCExceptionNoSolutionFound
import com.memphis.aoc.extension.divisors

object Y2015C20P0 : Y2015C20() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Int): Any {
        for (house in 1..input) {
            val presents = house.divisors().sum() * 10
            if (presents >= input)
                return house
        }

        throw AOCExceptionNoSolutionFound(log)
    }

}
