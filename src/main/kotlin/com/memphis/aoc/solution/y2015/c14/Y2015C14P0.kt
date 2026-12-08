package com.memphis.aoc.solution.y2015.c14

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C14P0 : Y2015C14() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Set<Racer>) = race(input, 2503).maxOf { it.value.distance }

}
