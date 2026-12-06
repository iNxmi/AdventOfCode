package com.memphis.aoc.solution.y2015

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger

object Y2015C10 : Challenge<String>(2015, 10) {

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

    private fun iterate(value: String, iterations: Int): String {
        var result = value
        repeat(iterations) {
            result = process(result)
        }

        return result
    }

    override fun getSolutionA(log: KLogger, input: String): Any = iterate(input, 40).length

    override fun getSolutionB(log: KLogger, input: String): Any = iterate(input, 50).length

}
