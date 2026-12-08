package com.memphis.aoc.solution.y2026.c08

import com.memphis.aoc.challenge.Part.PART_0

object Y2026C08P0 : Y2026C08() {

    override val part = PART_0

    override fun getSolution(input: Parameters) = getPassword(
        input.seed,
        input.start.toLong() - 1L,
        input.length
    )

}
