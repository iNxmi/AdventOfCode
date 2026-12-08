package com.memphis.aoc.solution.y2023.c03

import com.memphis.aoc.challenge.Part.PART_0

object Y2023C03P0 : Y2023C03() {

    override val part = PART_0
    override val bonus = 2.0

    override fun getSolution(input: Input) = input.numbers.filter { (position, _) ->
        position.getAllDirections().any { input.points.contains(it) }
    }.map { (_, value) -> value }.sum()

}
