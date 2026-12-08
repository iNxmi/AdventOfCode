package com.memphis.aoc.solution.y2026.c04

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C04P1 : Y2026C04() {

    override val part = PART_1

    override fun getSolution(input: List<List<Color>>): Int {
        val barcode = input.flatten()
        val pattern = getSmallestPattern(barcode)

        return pattern.size
    }

}
