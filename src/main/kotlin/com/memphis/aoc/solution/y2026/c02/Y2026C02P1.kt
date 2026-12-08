package com.memphis.aoc.solution.y2026.c02

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C02P1 : Y2026C02() {

    override val part = PART_1

    override fun getSolution(input: List<Waypoint>): Int {
        val sorted =
            input.sortedWith(compareByDescending<Waypoint> { it == Waypoint.RED }.thenByDescending { it.value })
        return getDistance(sorted)
    }

}
