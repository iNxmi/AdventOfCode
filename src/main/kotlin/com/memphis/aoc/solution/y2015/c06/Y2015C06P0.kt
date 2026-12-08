package com.memphis.aoc.solution.y2015.c06

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C06P0 : Y2015C06() {

    override val part = PART_0
    override val bonus = 5.0

        override fun getSolution(input: List<Operation>): Any {
        val lights = BooleanArray(size * size) { false }
        input.forEach { operation ->
            for (y in operation.start.y..operation.end.y)
                for (x in operation.start.x..operation.end.x) {
                    val index = x + y * size

                    lights[index] = when (operation.type) {
                        Type.ON -> true
                        Type.TOGGLE -> !lights[index]
                        Type.OFF -> false
                    }
                }
        }
        return lights.count { it }
    }

}
