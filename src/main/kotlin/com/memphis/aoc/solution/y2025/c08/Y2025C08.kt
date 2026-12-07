package com.memphis.aoc.solution.y2025.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025
import org.joml.Vector3i

abstract class Y2025C08(part: Part) : Solution<Set<Vector3i>>(YEAR_2025, CHALLENGE_08, part) {

    override fun getProcessedInput(raw: String) = raw.lines().map {
        val split = it.split(",")

        val x = split[0].toInt()
        val y = split[1].toInt()
        val z = split[2].toInt()

        Vector3i(x, y, z)
    }.toSet()

}
