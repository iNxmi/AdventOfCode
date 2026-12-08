package com.memphis.aoc.solution.y2026.c03

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i
import org.joml.minus

object Y2026C03P1 : Y2026C03() {

    override val part = PART_1

    override fun getSolution(input: Map): Int {
        var result = 0
        for (positionA in input.positions) {
            for (positionB in input.positions) {
                if (positionA == positionB)
                    continue

                val delta = positionB - positionA

                val positionC = Vector2i(positionB.x - delta.y, positionB.y + delta.x)
                if (!input.positions.contains(positionC))
                    continue

                val positionD = Vector2i(positionC.x - delta.x, positionC.y - delta.y)
                if (!input.positions.contains(positionD))
                    continue

                result++
            }
        }

        return result / 4
    }

}
