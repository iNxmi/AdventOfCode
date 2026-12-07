package com.memphis.aoc.solution.y2015.c10

import com.memphis.aoc.challenge.Challenge.CHALLENGE_10
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C10(part: Part) : Solution<String>(YEAR_2015, CHALLENGE_10, part) {

    override fun getProcessedInput(raw: String): String = raw

    private fun process(value: String): String {
        val builder = StringBuilder()

        var counter = 1
        var charLast = value[0]
        for (i in 1..<value.length) {
            val charCurrent = value[i]
            if (charLast == charCurrent) {
                counter++
                continue
            } else {
                builder.append("$counter$charLast")
                counter = 1
                charLast = charCurrent
            }
        }
        builder.append("$counter$charLast")

        return builder.toString()
    }

    protected fun iterate(value: String, iterations: Int): String {
        var result = value
        repeat(iterations) {
            result = process(result)
        }

        return result
    }

}
