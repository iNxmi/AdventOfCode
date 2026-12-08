package com.memphis.aoc.solution.y2016.c02

import com.memphis.aoc.challenge.Part.PART_0
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i

object Y2016C02P0 : Y2016C02() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<List<Direction>>): Any {
        val keypad = mapOf(
            Vector2i(-1, 1) to "1",
            Vector2i(0, 1) to "2",
            Vector2i(1, 1) to "3",
            Vector2i(-1, 0) to "4",
            Vector2i(0, 0) to "5",
            Vector2i(1, 0) to "6",
            Vector2i(-1, -1) to "7",
            Vector2i(0, -1) to "8",
            Vector2i(1, -1) to "9"
        )

        val sb = StringBuilder()

        val position = Vector2i()
        for (directions in input) {
            for (direction in directions) {
                position.add(direction.vector)
                position.x = position.x.coerceIn(-1, 1)
                position.y = position.y.coerceIn(-1, 1)
            }

            sb.append(keypad[position]!!)
        }

        return sb.toString()
    }

}
