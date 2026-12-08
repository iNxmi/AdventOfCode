package com.memphis.aoc.solution.y2015.c18

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i

object Y2015C18P1 : Y2015C18() {

    override val part = PART_1
    override val bonus = 10.0

    private fun simulateB(world: World, iterations: Int): Int {
        val cells = world.cells.toMutableSet()
        for (i in 0..<iterations) {
            val updated = update(world, cells).toMutableSet()
            updated.add(Vector2i(0, 0))
            updated.add(Vector2i(0, world.size.y - 1))
            updated.add(Vector2i(world.size.x - 1, 0))
            updated.add(Vector2i(world.size.x - 1, world.size.y - 1))

            cells.clear()
            cells.addAll(updated)
        }

        return cells.size
    }

    override fun getSolution(input: World) = simulateB(input, 100)

}
