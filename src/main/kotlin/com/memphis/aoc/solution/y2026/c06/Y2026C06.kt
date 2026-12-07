package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026

abstract class Y2026C06(part: Part) : Solution<Map<Int, Set<Int>>>(YEAR_2026, CHALLENGE_06, part) {

    override fun getProcessedInput(raw: String) = raw.trim().lineSequence().associate { line ->
        val split = line.split("-")

        val startLight = split[0].toInt()
        val endLights = split[1].split(",").map(String::toInt).toSet()

        startLight to endLights
    }

}
