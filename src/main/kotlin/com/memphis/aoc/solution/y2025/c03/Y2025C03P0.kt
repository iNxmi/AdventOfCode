package com.memphis.aoc.solution.y2025.c03

import com.memphis.aoc.challenge.Part.PART_0

object Y2025C03P0 : Y2025C03() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: BankArray) = getJoltage(input, 2)

}
