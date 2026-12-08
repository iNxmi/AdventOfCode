package com.memphis.aoc.solution.y2023.c01

import com.memphis.aoc.challenge.Part.PART_0

object Y2023C01P0 : Y2023C01() {

    override val part = PART_0
    override val bonus = 2.0

    override fun getSolution(input: List<String>): Any {
        val numbers = mutableListOf<Int>()

        for (line in input) {
            val chars = line.toCharArray()

            val digits = mutableListOf<Int>()
            for (c in chars)
                if (c.isDigit())
                    digits.add(c.digitToIntOrNull()!!)

            numbers.add(digits.first() * 10 + digits.last())
        }

        return numbers.sum()
    }

}
