package com.memphis.aoc.solution.y2025.c01

import com.memphis.aoc.challenge.Challenge.CHALLENGE_01
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025

abstract class Y2025C01(part: Part) : Solution<List<Y2025C01.Rotation>>(YEAR_2025, CHALLENGE_01, part) {

    companion object {
        const val DIAL_START = 50
        const val DIAL_SIZE = 100
    }

    enum class Direction(val sign: Int) {
        LEFT(-1),
        RIGHT(+1)
    }

    data class Rotation(
        val direction: Direction,
        val amount: Int
    ) {
        val numeric = amount * direction.sign
    }

    override fun getProcessedInput(raw: String) = raw.lines().map { line ->
        val direction = when (val char = line[0]) {
            'R' -> Direction.RIGHT
            'L' -> Direction.LEFT
            else -> throw IllegalArgumentException("Unexpected direction '$char'.")
        }
        val amount = line.substring(1).toInt()
        Rotation(direction, amount)
    }

}
