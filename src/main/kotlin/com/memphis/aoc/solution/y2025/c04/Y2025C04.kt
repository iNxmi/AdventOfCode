package com.memphis.aoc.solution.y2025.c04

import com.memphis.aoc.challenge.Challenge.CHALLENGE_04
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025
import org.joml.Vector2i

abstract class Y2025C04(part: Part) : Solution<Set<Vector2i>>(YEAR_2025, CHALLENGE_04, part) {

    companion object {
        private const val MAX_ADJACENT_ROLLS = 4
    }

    override fun getProcessedInput(raw: String): Set<Vector2i> {
        val result = mutableSetOf<Vector2i>()

        val lines = raw.lines()
        for ((y, line) in lines.withIndex()) {
            val chars = line.toCharArray()
            for ((x, char) in chars.withIndex())
                if (char == '@')
                    result.add(Vector2i(x, y))
        }

        return result
    }

    private val offsets = getOffsets()
    private fun getOffsets(): Set<Vector2i> {
        val result = mutableSetOf<Vector2i>()

        for (y in -1..1)
            for (x in -1..1) {
                if (x == 0 && y == 0)
                    continue

                result.add(Vector2i(x, y))
            }

        return result
    }

    protected fun getRemovable(grid: Set<Vector2i>) = grid.filter { position ->
        var adjacent = 0
        for (offset in offsets) {
            val offsetPosition = Vector2i(position).add(offset)
            if (grid.contains(offsetPosition))
                adjacent++
        }

        adjacent < MAX_ADJACENT_ROLLS
    }.toSet()

}
