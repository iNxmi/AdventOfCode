package com.memphis.aoc.solution.y2015.c06

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C06P1 : Y2015C06() {

    override val part = PART_1
    override val bonus = 10.0

        override fun getSolution(input: List<Operation>): Any {
        val lights = IntArray(size * size) { 0 }
        input.forEach { operation ->
            for (y in operation.start.y..operation.end.y)
                for (x in operation.start.x..operation.end.x) {
                    val index = x + y * size
                    val value = lights[index]

                    val result = when (operation.type) {
                        Type.ON -> value + 1
                        Type.TOGGLE -> value + 2
                        Type.OFF -> value - 1
                    }

                    lights[index] = if (result >= 0) result else 0
                }
        }
        return lights.sum()
    }

}
