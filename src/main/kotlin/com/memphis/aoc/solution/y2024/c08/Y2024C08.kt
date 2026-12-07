package com.memphis.aoc.solution.y2024.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024
import org.joml.Vector2i

abstract class Y2024C08(part: Part) : Solution<Y2024C08.Input>(YEAR_2024, CHALLENGE_08, part) {

    data class Input(
        val size: Vector2i,
        val nodes: Map<Char, Set<Vector2i>>
    )

    override fun getProcessedInput(raw: String): Input {
        var width = 0

        val map = mutableMapOf<Char, MutableSet<Vector2i>>()
        val height = raw.lines().size
        for ((y, line) in raw.lines().withIndex()) {
            width = line.length
            for ((x, char) in line.toCharArray().withIndex()) {
                if (char == '.')
                    continue

                if (!map.containsKey(char))
                    map[char] = mutableSetOf()

                map[char]!!.add(Vector2i(x, y))
            }
        }

        val size = Vector2i(width, height)
        return Input(size, map)
    }

}
