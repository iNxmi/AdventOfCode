package com.memphis.aoc.solution.y2024.c04

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i

object Y2024C04P1 : Y2024C04() {

    override val part = PART_1
    override val bonus = 7.0

    private fun findStringX(string: String, position: Vector2i, list: List<CharArray>): Boolean {
        var count = 0

        for (y in -1..1)
            for (x in -1..1) {
                if (x == 0 || y == 0)
                    continue

                if (findString(string, Pair(position.x + x, position.y + y), Pair(-x, -y), list))
                    count++
            }

        return count >= 2
    }

    override fun getSolution(input: List<CharArray>): Any {
        var count = 0
        for (y in input.indices)
            for (x in input[y].indices)
                if (findStringX("MAS", Vector2i(x, y), input))
                    count++

        return count
    }

}
