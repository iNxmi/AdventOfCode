package com.memphis.aoc.solution.y2025.c02

import com.memphis.aoc.challenge.Part.PART_1

object Y2025C02P1 : Y2025C02() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Set<LongRange>) = solve(input, Regex("(.+)\\1+"))

}
