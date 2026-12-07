package com.memphis.aoc.solution.y2016.c01

import com.memphis.aoc.challenge.Challenge.CHALLENGE_01
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i

abstract class Y2016C01(part: Part) : Solution<List<Y2016C01.Move>>(YEAR_2016, CHALLENGE_01, part) {

    data class Move(
        val direction: Direction,
        val distance: Int
    )

    override fun getProcessedInput(raw: String): List<Move> {
        val string = raw.replace(" ", "")
        val result = string.split(",").map {
            val direction = when (it.first()) {
                'R' -> Direction.RIGHT
                'L' -> Direction.LEFT
                else -> throw IllegalStateException("Error: Unexpected direction: $it")
            }
            val distance = it.substring(1).toInt()
            Move(direction, distance)
        }
        return result
    }

    fun rotateLeft(vector: Vector2i): Vector2i {
        val result = when (vector) {
            Vector2i(0, 1) -> Vector2i(-1, 0)
            Vector2i(-1, 0) -> Vector2i(0, -1)
            Vector2i(0, -1) -> Vector2i(1, 0)
            Vector2i(1, 0) -> Vector2i(0, 1)
            else -> throw IllegalArgumentException("Cannot rotate")
        }
        return result
    }

    fun rotateRight(vector: Vector2i): Vector2i {
        val result = when (vector) {
            Vector2i(0, 1) -> Vector2i(1, 0)
            Vector2i(1, 0) -> Vector2i(0, -1)
            Vector2i(0, -1) -> Vector2i(-1, 0)
            Vector2i(-1, 0) -> Vector2i(0, 1)
            else -> throw IllegalArgumentException("Cannot rotate")
        }
        return result
    }

}
