package com.memphis.aoc.solution.y2015

import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.challenge.Challenge
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i

object Y2015C03 : Challenge<List<Direction>>(2015, 3) {

    override fun getProcessedInput(raw: String) = raw.map { char ->
        when (char) {
            '^' -> Direction.UP
            'v' -> Direction.DOWN
            '<' -> Direction.LEFT
            '>' -> Direction.RIGHT
            else -> throw AOCException(log, "Character '$char' is not valid")
        }
    }

    override fun getPartA() = object : Part<List<Direction>>(
        this, Suffix.A,
        bonus = 5.0
    ) {
        override fun solve(input: List<Direction>): Any {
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

    override fun getPartB() = object : Part<List<Direction>>(
        this, Suffix.B,
        bonus = 10.0
    ) {
        override fun solve(input: List<Direction>): Any {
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

}
