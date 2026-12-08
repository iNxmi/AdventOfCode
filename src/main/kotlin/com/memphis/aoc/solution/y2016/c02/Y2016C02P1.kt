package com.memphis.aoc.solution.y2016.c02

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.solution.common.Direction
import org.joml.Vector2i
import kotlin.math.absoluteValue

object Y2016C02P1 : Y2016C02() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<List<Direction>>): Any {
        val keypad = mapOf(
            Vector2i(0, 2) to "1",
            Vector2i(-1, 1) to "2",
            Vector2i(0, 1) to "3",
            Vector2i(1, 1) to "4",
            Vector2i(-2, 0) to "5",
            Vector2i(-1, 0) to "6",
            Vector2i(0, 0) to "7",
            Vector2i(1, 0) to "8",
            Vector2i(2, 0) to "9",
            Vector2i(-1, -1) to "A",
            Vector2i(0, -1) to "B",
            Vector2i(1, -1) to "C",
            Vector2i(0, -2) to "D"
        )

        val sb = StringBuilder()

        // We start at position 5 on the keypad
        val position = Vector2i(-2, 0)

        for (directions in input) {
            for (direction in directions) {
                val temp = Vector2i(position).add(direction.vector)
                if (temp.x.absoluteValue + temp.y.absoluteValue <= 2)
                    position.add(direction.vector)
            }

            sb.append(keypad[position]!!)
        }

        return sb.toString()
    }

}
