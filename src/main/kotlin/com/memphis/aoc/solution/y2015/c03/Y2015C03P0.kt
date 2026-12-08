package com.memphis.aoc.solution.y2015.c03

import com.memphis.aoc.challenge.Part.PART_0
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i

object Y2015C03P0 : Y2015C03() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Direction>): Any {
        val position = Vector2i()

        val houses = mutableSetOf<Vector2i>()
        houses.add(Vector2i(position))

        input.forEach { direction ->
            position.add(direction.vector)
            houses.add(Vector2i(position))
        }

        return houses.size
    }

}
