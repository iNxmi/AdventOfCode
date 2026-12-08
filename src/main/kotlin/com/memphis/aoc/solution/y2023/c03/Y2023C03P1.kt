package com.memphis.aoc.solution.y2023.c03

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i

object Y2023C03P1 : Y2023C03() {

    override val part = PART_1
    override val bonus = 3.0

    override fun getSolution(input: Input): Any {
        val map = mutableMapOf<Vector2i, MutableList<Int>>()
        input.numbers.forEach { (position, value) ->
            position.getAllDirections().forEach { p ->
                if (input.points.contains(p)) {
                    if (!map.containsKey(p))
                        map[p] = mutableListOf()

                    map[p]!!.add(value)
                }
            }
        }

        return map.filter { (_, list) -> list.size == 2 }
            .map { (_, list) -> list[0] * list[1] }
            .sum()
    }

}
