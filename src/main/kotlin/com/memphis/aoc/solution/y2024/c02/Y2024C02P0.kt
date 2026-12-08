package com.memphis.aoc.solution.y2024.c02

import com.memphis.aoc.challenge.Part.PART_0

object Y2024C02P0 : Y2024C02() {

    override val part = PART_0
    override val bonus = 3.0

    override fun getSolution(input: List<String>): Any {
        val valid = mutableSetOf<List<Int>>()
        val invalid = mutableSetOf<List<Int>>()
        for (line in input) {
            val split = line.split(" ").map { it.toInt() }
            if (isAscending(split.toMutableList(), 0) || isDescending(split.toMutableList(), 0))
                valid.add(split)
            else
                invalid.add(split)
        }

        return valid.size
    }

}
