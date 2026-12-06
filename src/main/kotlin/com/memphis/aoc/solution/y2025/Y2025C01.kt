package com.memphis.aoc.solution.y2025

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger

object Y2025C01 : Challenge<List<Y2025C01.Rotation>>(2025, 1) {

    private const val DIAL_START = 50
    private const val DIAL_SIZE = 100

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

    override fun getSolutionA(log: KLogger, input: List<Rotation>): Int {
        var position = DIAL_START
        val result = input.count {
            position = (position + it.numeric).mod(DIAL_SIZE)
            position == 0
        }
        return result
    }

    override fun getSolutionB(log: KLogger, input: List<Rotation>): Int {
        var position = DIAL_START
        val result = input.sumOf { rotation ->
            (0..<rotation.amount).count { _ ->
                position = (position + rotation.direction.sign).mod(DIAL_SIZE)
                position == 0
            }
        }
        return result
    }

}