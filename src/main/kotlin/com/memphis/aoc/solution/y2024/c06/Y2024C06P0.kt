package com.memphis.aoc.solution.y2024.c06

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2024C06P0 : Y2024C06() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Input): Any {
        var direction = Pair(0, -1)
        var positionX = input.position.x
        var positionY = input.position.y
        val visitedObstacles = mutableSetOf<Pair<Int, Int>>()

        val positionsVisited = mutableSetOf<Pair<Int, Int>>()
        positionsVisited.add(Pair(positionX, positionY))
        while (positionX in 0..<input.worldSize.x && positionY in 0..<input.worldSize.y) {
            val newPositionX = positionX + direction.first
            val newPositionY = positionY + direction.second

            if (newPositionX !in 0..<input.worldSize.x || newPositionY !in 0..<input.worldSize.y)
                break

            if (input.obstacles.contains(Vector2i(newPositionX, newPositionY))) {
                val newDirection = when (direction) {
                    Pair(0, -1) -> Pair(1, 0)
                    Pair(1, 0) -> Pair(0, 1)
                    Pair(0, 1) -> Pair(-1, 0)
                    Pair(-1, 0) -> Pair(0, -1)
                    else -> throw IllegalArgumentException("Unknown direction")
                }
                direction = newDirection
                visitedObstacles.add(Pair(newPositionX, newPositionY))
                continue
            }

            positionX = newPositionX
            positionY = newPositionY

            positionsVisited.add(Pair(newPositionX, newPositionY))
        }

        return positionsVisited.size
    }

}
