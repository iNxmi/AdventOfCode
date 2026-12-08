package com.memphis.aoc.solution.y2026.c02

import com.memphis.aoc.challenge.Part.PART_0

object Y2026C02P0 : Y2026C02() {

    override val part = PART_0

    override fun getSolution(input: List<Waypoint>) = getDistance(input)

}
