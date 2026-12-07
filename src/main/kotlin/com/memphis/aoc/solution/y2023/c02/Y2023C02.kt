package com.memphis.aoc.solution.y2023.c02

import com.memphis.aoc.challenge.Challenge.CHALLENGE_02
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2023

abstract class Y2023C02(part: Part) : Solution<Map<Int, List<Y2023C02.Draw>>>(YEAR_2023, CHALLENGE_02, part) {

    data class Draw(
        val red: Int,
        val green: Int,
        val blue: Int
    )

    override fun getProcessedInput(raw: String): Map<Int, List<Draw>> {
        val string = raw
            .replace(("Game \\d*:").toRegex(), "")
            .replace("red", "r")
            .replace("green", "g")
            .replace("blue", "b")
            .replace(" ", "")

        val result = mutableMapOf<Int, List<Draw>>()
        val lines = string.lines()
        lines.withIndex().forEach { (index, line) ->
            val list = mutableListOf<Draw>()

            val split = line.split(";")
            split.forEach { drawRaw ->
                val drawSplit = drawRaw.split(",")

                var red = 0
                var green = 0
                var blue = 0

                drawSplit.forEach {
                    val color = it.last()
                    val count = it.substring(0..<it.length - 1).toInt()

                    if (color == 'r')
                        red = count
                    if (color == 'g')
                        green = count
                    if (color == 'b')
                        blue = count
                }

                list.add(Draw(red, green, blue))
            }

            result[index] = list
        }

        return result
    }

}
