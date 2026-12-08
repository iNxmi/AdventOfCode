package com.memphis.aoc.solution.y2026.c08

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C08P1 : Y2026C08() {

    override val part = PART_1

    override fun getSolution(input: Parameters) = getPassword(
        input.seed,
        100_000_000_000_000L + input.start - 1L,
        input.length
    )

}
