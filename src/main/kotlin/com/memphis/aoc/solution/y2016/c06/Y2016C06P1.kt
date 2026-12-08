package com.memphis.aoc.solution.y2016.c06

import com.memphis.aoc.challenge.Part.PART_1

object Y2016C06P1 : Y2016C06() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<String>): Any {
        val length = input[0].length
        val count = Array(length) { mutableMapOf<Char, Int>() }
        input.forEach { line ->
            for (i in 0 until length) {
                val char = line[i]
                count[i][char] = count[i].getOrDefault(char, 0) + 1
            }
        }

        val sb = StringBuilder()
        count.forEach { map ->
            val sorted = map.toList().sortedBy { (_, value) -> value }
            sb.append(sorted.first().first)
        }

        return sb.toString()
    }

}
