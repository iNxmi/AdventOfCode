package com.memphis.aoc.solution.y2026.c04

import com.memphis.aoc.challenge.Challenge.CHALLENGE_04
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import com.memphis.aoc.exception.AOCException

abstract class Y2026C04(part: Part) : Solution<List<List<Y2026C04.Color>>>(YEAR_2026, CHALLENGE_04, part) {

    enum class Color {
        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE,
        VIOLET,
        UNKNOWN
    }

    override fun getProcessedInput(raw: String) = raw.trim().lines().map { line ->
        line.trim().map { character ->
            when (character) {
                'r' -> Color.RED
                'o' -> Color.ORANGE
                'y' -> Color.YELLOW
                'g' -> Color.GREEN
                'b' -> Color.BLUE
                'v' -> Color.VIOLET
                '?' -> Color.UNKNOWN
                else -> throw AOCException(log, "Invalid character '$character'.")
            }
        }
    }

    protected fun getSmallestPattern(barcode: List<Color>): List<Color> {
        val numberOfColors = barcode.toSet().filter { it != Color.UNKNOWN }.size
        for (length in numberOfColors until barcode.size) {
            val pattern = barcode.subList(0, length).toMutableList()

            var success = true
            for (index in length until barcode.size) {
                val color = barcode[index]
                if (color == Color.UNKNOWN)
                    continue

                val patternIndex = index % length
                val patternColor = pattern[patternIndex]

                if (patternColor == Color.UNKNOWN) {
                    pattern[patternIndex] = color
                    continue
                }

                if (color == patternColor)
                    continue

                success = false
                break
            }

            if (success)
                return pattern
        }

        return barcode
    }

}
