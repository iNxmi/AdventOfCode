package com.memphis.aoc.solution.y2025.c07

import com.memphis.aoc.challenge.Part.PART_1
import kotlin.math.pow

object Y2025C07P1 : Y2025C07() {

    override val part = PART_1

    override fun getSolution(input: Diagram) = (2.0).pow(getNumberSplits(input).toDouble()).toLong()

}
