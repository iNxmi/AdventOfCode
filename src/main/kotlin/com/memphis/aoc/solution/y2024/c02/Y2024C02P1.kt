package com.memphis.aoc.solution.y2024.c02

import com.memphis.aoc.challenge.Part.PART_1

object Y2024C02P1 : Y2024C02() {

    override val part = PART_1
    override val bonus = 7.0

    override fun getSolution(input: List<String>): Any {
        val valid = mutableSetOf<List<Int>>()
        val invalid = mutableSetOf<List<Int>>()
        for (line in input) {
            val split = line.split(" ").map { it.toInt() }.toMutableList()
            if (isAscending(split.toMutableList(), 1) || isDescending(split.toMutableList(), 1))
                valid.add(split)
            else
                invalid.add(split)
        }

        return valid.size
    }

}
