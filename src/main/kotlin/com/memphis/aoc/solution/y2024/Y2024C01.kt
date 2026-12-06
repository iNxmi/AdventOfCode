package com.memphis.aoc.solution.y2024

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger
import kotlin.math.abs

object Y2024C01 : Challenge<Y2024C01.Input>(2024, 1) {

    data class Input(
        val left: List<Int>,
        val right: List<Int>
    )

    override fun getProcessedInput(raw: String): Input {
        val lines = raw.replace(" ", "").lines()

        val left = lines.map { it.substring(0, it.length / 2).toInt() }.sorted().toList()
        val right = lines.map { it.substring(it.length / 2, it.length).toInt() }.sorted().toList()

        return Input(left, right)
    }

    override fun getSolutionA(log: KLogger, input: Input): Any {
        val distances = mutableListOf<Int>()

        for (i in input.left.indices)
            distances.add(abs(input.left[i] - input.right[i]))

        return distances.sum()
    }

    override fun getSolutionB(log: KLogger, input: Input): Any {
        var value = 0
        for (number in input.left) {
            val count = input.right.count { it == number }
            value += number * count
        }

        return value
    }

}
