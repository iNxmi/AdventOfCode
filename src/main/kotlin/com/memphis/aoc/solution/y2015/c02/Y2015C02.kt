package com.memphis.aoc.solution.y2015.c02

import com.memphis.aoc.challenge.Challenge.CHALLENGE_02
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import org.joml.Vector3i

abstract class Y2015C02(part: Part) : Solution<List<Vector3i>>(YEAR_2015, CHALLENGE_02, part) {

    override fun getProcessedInput(raw: String) = raw.lines().map { line ->
        val array = line.split("x")
            .map { it.toInt() }
            .toIntArray()

        Vector3i(array)
    }

}