package com.memphis.aoc.solution.y2016.c01

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i
import kotlin.math.absoluteValue

object Y2016C01P1 : Y2016C01() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Move>): Any {
        val visited = mutableSetOf<Vector2i>()
        val position = Vector2i()
        var direction = Vector2i(0, 1)
        for (move in input) {
            if (move.direction == Direction.LEFT)
                direction = rotateLeft(direction)
            else if (move.direction == Direction.RIGHT)
                direction = rotateRight(direction)

            for (i in 0..<move.distance) {
                position.add(Vector2i(direction))
                if (visited.contains(position))
                    return position.x.absoluteValue + position.y.absoluteValue

                visited.add(Vector2i(position))
            }
        }
        return position.x.absoluteValue + position.y.absoluteValue
    }

}
