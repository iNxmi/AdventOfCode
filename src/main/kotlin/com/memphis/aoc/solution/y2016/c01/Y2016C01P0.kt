package com.memphis.aoc.solution.y2016.c01

import com.memphis.aoc.challenge.Part.PART_0
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i
import kotlin.math.absoluteValue

object Y2016C01P0 : Y2016C01() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Move>): Any {
        val position = Vector2i()
        var direction = Vector2i(0, 1)
        input.forEach { move ->
            if (move.direction == Direction.LEFT)
                direction = rotateLeft(direction)
            else if (move.direction == Direction.RIGHT)
                direction = rotateRight(direction)

            position.add(Vector2i(direction).mul(move.distance))
        }
        return position.x.absoluteValue + position.y.absoluteValue
    }

}
