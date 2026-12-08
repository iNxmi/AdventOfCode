package com.memphis.aoc.solution.y2025.c03

import com.memphis.aoc.challenge.Part.PART_1

object Y2025C03P1 : Y2025C03() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: BankArray) = getJoltage(input, 12)

}
