package com.memphis.aoc.solution.y2015.c03

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i

object Y2015C03P1 : Y2015C03() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Direction>): Any {
        val santa = Vector2i()
        val robot = Vector2i()

        val houses = mutableSetOf<Vector2i>()
        houses.add(Vector2i())

        input.forEachIndexed { index, direction ->
            val position = if (index % 2 == 0) santa else robot
            position.add(direction.vector)
            houses.add(Vector2i(position))
        }

        return houses.size
    }

}
