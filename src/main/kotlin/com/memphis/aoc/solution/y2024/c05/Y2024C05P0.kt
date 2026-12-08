package com.memphis.aoc.solution.y2024.c05

import com.memphis.aoc.challenge.Part.PART_0

object Y2024C05P0 : Y2024C05() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Input): Any {
        val validUpdates = getValidUpdatesOld(input)
        return getSolution(validUpdates)
    }

}
