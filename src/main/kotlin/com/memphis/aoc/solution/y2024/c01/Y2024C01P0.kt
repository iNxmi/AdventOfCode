package com.memphis.aoc.solution.y2024.c01

import com.memphis.aoc.challenge.Part.PART_0
import kotlin.math.abs

object Y2024C01P0 : Y2024C01() {

    override val part = PART_0
    override val bonus = 3.0

    override fun getSolution(input: Input): Any {
        val distances = mutableListOf<Int>()

        for (i in input.left.indices)
            distances.add(abs(input.left[i] - input.right[i]))

        return distances.sum()
    }

}
