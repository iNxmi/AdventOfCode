package com.memphis.aoc.solution.y2026.c10

import com.memphis.aoc.challenge.Challenge
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year
import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.solution.y2026.c10.Y2026C10.Region
import org.joml.Vector2i

abstract class Y2026C10 : Solution<Collection<Region>>() {

    override val year = Year.YEAR_2026
    override val challenge = Challenge.CHALLENGE_10

    data class Region (
        val size: Vector2i,

        val robots: Collection<Vector2i>,
        val shelters: Collection<Vector2i>,

        val possiblePositions: Collection<Vector2i>
    )

    override fun getProcessedInput(raw: String): Collection<Region> = raw.trim().split("\n\n").map { regionString ->
        val lines = regionString.trim().lines()

        val height = lines.size
        val width = lines.first().length
        val size = Vector2i(width, height)

        val robots = mutableSetOf<Vector2i>()
        val shelters = mutableSetOf<Vector2i>()
        val possiblePositions = mutableSetOf<Vector2i>()

        lines.forEachIndexed { y, line ->
            line.forEachIndexed { x, character ->
                val position = Vector2i(x, y)
                when(character) {
                    '.' -> possiblePositions.add(position)
                    '@' -> {
                        robots.add(position)
                        possiblePositions.add(position)
                    }
                    'S' -> {
                        shelters.add(position)
                        possiblePositions.add(position)
                    }
                    '#' -> {}
                    else-> throw AOCException(log, "Invalid character '$character'")
                }
            }
        }

        Region(size, robots, shelters, possiblePositions)
    }

}
