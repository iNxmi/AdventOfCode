package com.memphis.aoc.solution.y2026.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import kotlin.math.sqrt

abstract class Y2026C08(part: Part) : Solution<Y2026C08.Parameters>(YEAR_2026, CHALLENGE_08, part) {

    private val regexSeed = Regex("""Seed: (\w+)""")
    private val regexStart = Regex("""Password start: (\d+)""")
    private val regexLength = Regex("""Password length: (\d+)""")

    data class Parameters(
        val seed: String,
        val start: Int,
        val length: Int
    )

    protected fun getParentIndex(seed: String, index: Long): Long {
        if(index < seed.length)
            return index

        val indexLocal = index - seed.length
        val iteration = getGaussInverse(indexLocal.toDouble()).toLong()

        val indexStart = getGauss(iteration.toDouble()).toLong()
        val indexEnd = getGauss(iteration.toDouble() + 1).toLong()
        val indexRange = indexStart until indexEnd

        val offset = indexRange.last - indexLocal

        log.debug {"$indexLocal $iteration $indexRange $offset" }

        return iteration + offset
    }

    protected fun getCharacter(seed: String,  index: Long): Char {
        var indexCurrent = index
        while(indexCurrent >= seed.length) {
            log.debug { indexCurrent }
            indexCurrent = getParentIndex(seed, indexCurrent)
        }

        return seed[indexCurrent.toInt()]
    }

    protected fun getPassword(seed: String, indexStart: Long, length: Int): String {
        val builder = StringBuilder()
        for(index in indexStart until indexStart + length) {
            val character = getCharacter(seed, index)
            log.debug {"$index $character \n"}
            builder.append(character)
        }
        return builder.toString()
    }

    protected fun getGauss(number: Double) = (number * (number + 1.0)) / 2.0

    protected fun getGaussInverse(number: Double) = (-1.0 + sqrt(1.0 + 8.0 * number)) / 2.0

    override fun getProcessedInput(raw: String) : Parameters {
        val seed = regexSeed.find(raw)!!.groupValues[1]
        val start = regexStart.find(raw)!!.groupValues[1].toInt()
        val length = regexLength.find(raw)!!.groupValues[1].toInt()

        return Parameters(seed, start, length)
    }

}
