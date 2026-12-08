package com.memphis.aoc.solution.y2025.c04

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i

object Y2025C04P1 : Y2025C04() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Set<Vector2i>): Int {
        val grid = input.toMutableSet()

        while (true) {
            val previous = grid.toSet()

            val removable = getRemovable(grid)
            grid.removeAll(removable)

            if (previous == grid)
                break
        }

        return input.size - grid.size
    }

}
