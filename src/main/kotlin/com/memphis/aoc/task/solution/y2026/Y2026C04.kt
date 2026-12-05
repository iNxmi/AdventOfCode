package com.memphis.aoc.task.solution.y2026

import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.print
import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.io.path.Path
import kotlin.math.max

class Y2026C04 : Task<List<List<Y2026C04.Color>>>(2026, 4) {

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

    private fun getSmallestPattern(barcode: List<Color>): List<Color> {
        val numberOfColors = barcode.toSet().filter { it != Color.UNKNOWN }.size
        for(length in numberOfColors until barcode.size) {
            val pattern = barcode.subList(0, length).toMutableList()

            var success = true
            for (index in length until barcode.size) {
                val color = barcode[index]
                if(color == Color.UNKNOWN)
                    continue

                val patternIndex = index % length
                val patternColor = pattern[patternIndex]

                if(patternColor == Color.UNKNOWN) {
                    pattern[patternIndex] = color
                    continue
                }

                if(color == patternColor)
                    continue

                success = false
                break
            }

            if(success)
                return pattern
        }

        return barcode
    }

    override fun getPartA() = object : Part.A<List<List<Color>>>(this) {
        override fun solve(input: List<List<Color>>): Int {
            var result = 0

            for (barcode in input) {
                val pattern = getSmallestPattern(barcode)
                result += max(1, pattern.size)
            }

            return result
        }
    }

    override fun getPartB() = object : Part.B<List<List<Color>>>(this) {
        override fun solve(input: List<List<Color>>): Int {
            val barcode = input.flatten()
            val pattern = getSmallestPattern(barcode)

            return pattern.size
        }
    }

}

//fun main() = Y2026C04().getTestVerifications().print()
fun main() = Y2026C04().getResults().print()
//fun main() = Y2026C04().getVerifications().print()