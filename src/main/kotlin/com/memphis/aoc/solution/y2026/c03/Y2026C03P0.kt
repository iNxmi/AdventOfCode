package com.memphis.aoc.solution.y2026.c03

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2026C03P0 : Y2026C03() {

    override val part = PART_0

    override fun getSolution(input: Map): Int {
        val horizontal = mutableMapOf<Int, MutableSet<Int>>()
        val vertical = mutableMapOf<Int, MutableSet<Int>>()
        input.positions.forEach { position ->
            if (!horizontal.containsKey(position.y))
                horizontal[position.y] = mutableSetOf()

            horizontal[position.y]!!.add(position.x)

            if (!vertical.containsKey(position.x))
                vertical[position.x] = mutableSetOf()

            vertical[position.x]!!.add(position.y)
        }

        var result = 0
        input.positions.forEach { position ->
            horizontal[position.y]!!.filter { it > position.x }.forEach { x ->
                vertical[position.x]!!.filter { it > position.y }.forEach { y ->
                    if (x - position.x == y - position.y) {
                        val corner = Vector2i(x, y)
                        if (input.positions.contains(corner))
                            result++
                    }
                }
            }
        }

        return result
    }

}
