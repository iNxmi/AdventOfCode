package com.memphis.aoc.solution.y2015.c14

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C14P1 : Y2015C14() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Set<Racer>) = race(input, 2503).maxOf { it.value.points }

}
