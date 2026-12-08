package com.memphis.aoc.solution.y2015.c08

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C08P1 : Y2015C08() {

    override val part = PART_1
    override val bonus = 10.0

    private fun unescape(string: String): String {
        var result = string
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")

        result = "\"$result\""

        return result
    }

    override fun getSolution(input: List<String>): Any {
        val newlyEncoded = input.map { unescape(it) }.sumOf { it.length }
        val original = input.sumOf { it.length }
        return newlyEncoded - original
    }

}
