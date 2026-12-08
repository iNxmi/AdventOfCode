package com.memphis.aoc.solution.y2024.c03

import com.memphis.aoc.challenge.Part.PART_0

object Y2024C03P0 : Y2024C03() {

    override val part = PART_0
    override val bonus = 3.0

    // needs cleanup
    override fun getSolution(input: String): Any {
        val regex = ("mul\\(\\d+,\\d+\\)").toRegex()
        val matches = regex.findAll(input).map {
            it.value
                .replace("m", "")
                .replace("u", "")
                .replace("l", "")
                .replace("(", "")
                .replace(")", "")
        }.toList().map {
            Pair(it.split(",")[0].toInt(), it.split(",")[1].toInt())
        }

        return matches.sumOf { it.first * it.second }
    }

}
