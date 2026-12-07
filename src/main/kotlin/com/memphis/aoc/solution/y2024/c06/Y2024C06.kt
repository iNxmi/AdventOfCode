package com.memphis.aoc.solution.y2024.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024
import org.joml.Vector2i

abstract class Y2024C06(part: Part) : Solution<Y2024C06.Input>(YEAR_2024, CHALLENGE_06, part) {

    data class Input(
        val worldSize: Vector2i,
        val position: Vector2i,
        val obstacles: Set<Vector2i>
    )

    override fun getProcessedInput(raw: String): Input {
        var position = Vector2i(0, 0)
        val obstacles = mutableSetOf<Vector2i>()

        val lines = raw.lines()
        for ((y, line) in lines.withIndex())
            for ((x, c) in line.toCharArray().withIndex()) {
                if (c == '^')
                    position = Vector2i(x, y)

                if (c == '#')
                    obstacles.add(Vector2i(x, y))
            }

        val worldSize = Vector2i(lines[0].toCharArray().size, lines.size)

        return Input(worldSize, position, obstacles)
    }

}
