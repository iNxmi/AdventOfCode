package com.memphis.aoc.solution.y2016.c04

import com.memphis.aoc.challenge.Part.PART_1

object Y2016C04P1 : Y2016C04() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Room>) = input
        .map { it.getDecrypted() }
        .find { it.name.contains("north") }!!.id

}
