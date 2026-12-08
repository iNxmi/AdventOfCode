package com.memphis.aoc.solution.y2025.c02

import com.memphis.aoc.challenge.Part.PART_0

object Y2025C02P0 : Y2025C02() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Set<LongRange>) = solve(input, Regex("(.+)\\1"))

}
