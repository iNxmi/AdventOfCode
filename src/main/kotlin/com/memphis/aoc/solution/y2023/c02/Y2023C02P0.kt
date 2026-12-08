package com.memphis.aoc.solution.y2023.c02

import com.memphis.aoc.challenge.Part.PART_0

object Y2023C02P0 : Y2023C02() {

    override val part = PART_0
    override val bonus = 2.0

    override fun getSolution(input: Map<Int, List<Draw>>): Any {
        val filtered = input.filter { (_, game) ->
            game.maxOf { it.red } <= 12 &&
                    game.maxOf { it.green } <= 13 &&
                    game.maxOf { it.blue } <= 14
        }

        //because the list starts with index 0 but the puzzle input starts with index 1
        return filtered.keys.sumOf { it + 1 }
    }

}
