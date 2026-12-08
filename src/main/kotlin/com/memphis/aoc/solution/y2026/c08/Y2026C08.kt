package com.memphis.aoc.solution.y2026.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026

abstract class Y2026C08(part: Part) : Solution<Y2026C08.Parameters>(YEAR_2026, CHALLENGE_08, part) {

    private val regexSeed = Regex("""Seed: (\w+)""")
    private val regexStart = Regex("""Password start: (\d+)""")
    private val regexLength = Regex("""Password length: (\d+)""")

    data class Parameters(
        val seed: String,
        val start: Int,
        val length: Int
    )

    override fun getProcessedInput(raw: String) : Parameters {
        val seed = regexSeed.find(raw)!!.groupValues[1]
        val start = regexStart.find(raw)!!.groupValues[1].toInt()
        val length = regexLength.find(raw)!!.groupValues[1].toInt()

        return Parameters(seed, start, length)
    }

}
