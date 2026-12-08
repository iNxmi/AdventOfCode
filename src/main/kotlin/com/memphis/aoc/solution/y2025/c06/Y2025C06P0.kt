package com.memphis.aoc.solution.y2025.c06

import com.memphis.aoc.challenge.Part.PART_0

object Y2025C06P0 : Y2025C06() {

    override val part = PART_0

    override fun getSolution(input: List<Problem>) = input.sumOf {
        if (it.operation == Operation.MULTIPLICATION) {
            var result = it.numbers[0]
            for (i in 1 until it.numbers.size)
                result *= it.numbers[i]
            result
        } else {
            it.numbers.sum()
        }
    }

}
