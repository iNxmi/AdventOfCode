package com.memphis.aoc.solution.y2024.c07

import com.memphis.aoc.challenge.Part.PART_0
import kotlin.math.pow

object Y2024C07P0 : Y2024C07() {

    override val part = PART_0
    override val bonus = 3.0

    override fun getSolution(input: List<Equation>): Any {
        //0 = +
        //1 = *

        val possibleEquations = mutableListOf<Equation>()
        for (equation in input) {
            val bit = equation.numbers.size - 1
            val highestNumber = ((2.0).pow(bit.toDouble()) - 1).toInt()

            for (i in 0..highestNumber) {
                val binary = Integer.toBinaryString(i).padStart(bit, '0').toCharArray()

                var solution: Long = equation.numbers[0].toLong()
                var count = 0
                for (operator in 1..<equation.numbers.size) {
                    val n = equation.numbers[operator]

                    if (binary[count] == '0') {
                        solution += n
                    } else if (binary[count] == '1') {
                        solution *= n
                    }

                    count++
                }

                if (solution == equation.solution) {
                    possibleEquations.add(equation)
                    break
                }

            }

        }

        return possibleEquations.sumOf { it.solution }
    }

}
