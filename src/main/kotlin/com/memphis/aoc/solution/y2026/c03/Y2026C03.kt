package com.memphis.aoc.solution.y2026.c03

import com.memphis.aoc.challenge.Challenge.CHALLENGE_03
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import org.joml.Vector2i

abstract class Y2026C03(part: Part) : Solution<Y2026C03.Map>(YEAR_2026, CHALLENGE_03, part) {

    data class Map(
        val size: Vector2i,
        val positions: Set<Vector2i>
    )

    override fun getProcessedInput(raw: String): Map {
        val lines = raw.trim().lines()

        val height = lines.size
        val width = lines.first().length
        val size = Vector2i(width, height)

        val positions = buildSet {
            lines.forEachIndexed { y, line ->
                line.forEachIndexed { x, character ->
                    if (character == '#')
                        add(Vector2i(x, y))
                }
            }
        }

        return Map(size, positions)
    }

}
