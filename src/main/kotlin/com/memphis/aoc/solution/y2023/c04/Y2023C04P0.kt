package com.memphis.aoc.solution.y2023.c04

import com.memphis.aoc.challenge.Part.PART_0
import kotlin.math.pow

object Y2023C04P0 : Y2023C04() {

    override val part = PART_0
    override val bonus = 2.0

    override fun getSolution(input: List<Card>) = input.sumOf { card ->
        val count = card.getMatchingCount()
        if (count > 0) (2.0).pow(count - 1) else 0.0
    }.toInt()

}
