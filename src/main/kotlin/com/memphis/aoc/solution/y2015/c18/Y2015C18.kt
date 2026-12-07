package com.memphis.aoc.solution.y2015.c18

import com.memphis.aoc.challenge.Challenge.CHALLENGE_18
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import org.joml.Vector2i

abstract class Y2015C18(part: Part) : Solution<Y2015C18.World>(YEAR_2015, CHALLENGE_18, part) {

    data class World(
        val size: Vector2i,
        val cells: Set<Vector2i>
    )

    override fun getProcessedInput(raw: String): World {
        val width = raw.lines()[0].length
        val height = raw.lines().size
        val size = Vector2i(width, height)

        val cells = mutableSetOf<Vector2i>()
        raw.lines().withIndex().forEach { (y, line) ->
            line.toCharArray().withIndex().forEach { (x, char) ->
                if (char != '#')
                    return@forEach

                val position = Vector2i(x, y)
                cells.add(position)
            }
        }

        return World(size, cells)
    }

    private fun getNeighborCount(cells: Set<Vector2i>, position: Vector2i): Int {
        var count = 0
        for (y in -1..1)
            for (x in -1..1) {
                if (x == 0 && y == 0)
                    continue

                val offset = Vector2i(position).add(x, y)
                if (cells.contains(offset))
                    count++
            }

        return count
    }

    protected fun update(world: World, cells: Set<Vector2i>): Set<Vector2i> {
        val updated = mutableSetOf<Vector2i>()
        for (y in 0..<world.size.y)
            for (x in 0..<world.size.x) {
                val position = Vector2i(x, y)
                val count = getNeighborCount(cells, position)
                val on = cells.contains(position)

                if (on && count in 2..3)
                    updated.add(position)
                else if (!on && count == 3)
                    updated.add(position)
            }

        return updated
    }

}
