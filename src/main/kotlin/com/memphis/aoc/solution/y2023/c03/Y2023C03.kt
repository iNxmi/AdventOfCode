package com.memphis.aoc.solution.y2023.c03

import com.memphis.aoc.challenge.Challenge.CHALLENGE_03
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2023
import org.joml.Vector2i

abstract class Y2023C03(part: Part) : Solution<Y2023C03.Input>(YEAR_2023, CHALLENGE_03, part) {

    data class Input(
        val numbers: Map<MultiPosition, Int>,
        val points: Set<Vector2i>
    )

    data class MultiPosition(val x: IntRange, val y: Int) {
        fun getAllPositions() = x.map { x -> Vector2i(x, y) }

        private fun getAllDirections(position: Vector2i): Set<Vector2i> {
            val set = mutableSetOf<Vector2i>()
            for (y in -1..1)
                for (x in -1..1)
                    set.add(Vector2i(position).add(x, y))
            return set
        }

        fun getAllDirections() = getAllPositions().flatMap { getAllDirections(it) }.toSet()
    }

    override fun getProcessedInput(raw: String): Input {
        val numbers = mutableMapOf<MultiPosition, Int>()
        val points = mutableSetOf<Vector2i>()
        raw.lines().withIndex().forEach { (y, line) ->
            numbers.putAll(
                Regex("[0-9]+")
                    .findAll(line)
                    .associate {
                        val position = MultiPosition(it.range, y)
                        val value = it.value.toInt()
                        Pair(position, value)
                    }
            )

            points.addAll(
                Regex("[^0-9.\n]")
                    .findAll(line)
                    .map { Vector2i(it.range.first, y) }
                    .toSet()
            )
        }
        return Input(numbers, points)
    }

}
