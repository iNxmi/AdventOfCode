package com.memphis.aoc.solution.y2015.c18

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C18P0 : Y2015C18() {

    override val part = PART_0
    override val bonus = 5.0

    private fun simulateA(world: World, iterations: Int): Int {
        val cells = world.cells.toMutableSet()
        for (i in 0..<iterations) {
            val updated = update(world, cells)
            cells.clear()
            cells.addAll(updated)
        }

        return cells.size
    }

    override fun getSolution(input: World) = simulateA(input, 100)

}
