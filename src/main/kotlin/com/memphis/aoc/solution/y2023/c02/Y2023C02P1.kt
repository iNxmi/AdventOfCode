package com.memphis.aoc.solution.y2023.c02

import com.memphis.aoc.challenge.Part.PART_1

object Y2023C02P1 : Y2023C02() {

    override val part = PART_1
    override val bonus = 3.0

    override fun getSolution(input: Map<Int, List<Draw>>): Any {
        val minimal = input.map { (_, game) ->
            val red = game.maxOf { it.red }
            val green = game.maxOf { it.green }
            val blue = game.maxOf { it.blue }
            Draw(red, green, blue)
        }

        return minimal.sumOf { it.red * it.green * it.blue }
    }

}
