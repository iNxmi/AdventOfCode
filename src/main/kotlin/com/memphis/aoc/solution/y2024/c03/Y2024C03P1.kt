package com.memphis.aoc.solution.y2024.c03

import com.memphis.aoc.challenge.Part.PART_1

object Y2024C03P1 : Y2024C03() {

    override val part = PART_1
    override val bonus = 7.0

    override fun getSolution(input: String): Any {
        val regex = ("mul\\(\\d+,\\d+\\)|do\\(\\)|don't\\(\\)").toRegex()
        val matches = regex.findAll(input).map { it.value }.toList()

        val queue = mutableListOf<Pair<Int, Int>>()

        var apply = true
        for (match in matches) {
            if (match == "do()") {
                apply = true
                continue
            }

            if (match == "don't()") {
                apply = false
                continue
            }

            if (!apply)
                continue

            val clean = match.replace("m", "").replace("u", "").replace("l", "").replace("(", "").replace(")", "")
            val pair = Pair(clean.split(",")[0].toInt(), clean.split(",")[1].toInt())
            queue.add(pair)
        }

        return queue.sumOf { it.first * it.second }
    }

}
