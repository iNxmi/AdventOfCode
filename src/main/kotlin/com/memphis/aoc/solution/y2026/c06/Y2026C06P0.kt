package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Part.PART_0
import org.jetbrains.kotlinx.multik.ndarray.data.get
import kotlin.math.sqrt

object Y2026C06P0 : Y2026C06() {

    override val part = PART_0

    override fun getSolution(input: Map<Int, Collection<Int>>): Int {
        val connections = getConnections(input)
        val grid = getGrid(connections)

        val size = sqrt(grid.size.toDouble()).toInt()

        return grid[size / 2, size / 2]
    }

}
