package com.memphis.aoc.task.solution.y2024

import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task

object Y2024C03 : Task<String>(2024, 3) {

    override fun getProcessedInput(raw: String) = raw

    override fun getPartA() = object : Part<String>(
        this, Suffix.A,
        bonus = 3.0,
        comment = "needs cleanup"
    ) {
        override fun solve(input: String): Any {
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

    override fun getPartB() = object : Part<String>(
        this, Suffix.B,
        bonus = 7.0
    ) {
        override fun solve(input: String): Any {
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

}