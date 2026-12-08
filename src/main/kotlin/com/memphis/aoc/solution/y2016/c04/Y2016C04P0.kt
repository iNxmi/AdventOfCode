package com.memphis.aoc.solution.y2016.c04

import com.memphis.aoc.challenge.Part.PART_0

object Y2016C04P0 : Y2016C04() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Room>) = input
        .filter { it.isValid() }
        .sumOf { it.id }

}
