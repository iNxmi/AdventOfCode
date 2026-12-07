package com.memphis.aoc.solution.y2025.c05

import com.memphis.aoc.challenge.Challenge.CHALLENGE_05
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025

abstract class Y2025C05(part: Part) : Solution<Y2025C05.Database>(YEAR_2025, CHALLENGE_05, part) {

    data class Database(
        val ranges: Set<LongRange>,
        val ids: Set<Long>
    )

    override fun getProcessedInput(raw: String): Database {
        val split = raw.split("\n\n")
        val ranges = split[0].trim().lines().map { line ->
            val rangeSplit = line.split("-")
            LongRange(rangeSplit[0].toLong(), rangeSplit[1].toLong())
        }.toSet()

        val ids = split[1].trim().lines().map { line ->
            line.toLong()
        }.toSet()

        return Database(ranges, ids)
    }

}
