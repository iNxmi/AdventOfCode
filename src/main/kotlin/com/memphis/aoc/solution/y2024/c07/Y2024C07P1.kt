package com.memphis.aoc.solution.y2024.c07

import com.memphis.aoc.challenge.Part.PART_1
import kotlin.math.pow

object Y2024C07P1 : Y2024C07() {

    override val part = PART_1
    override val bonus = 7.0

    private fun convertIntToBase(i: Int, base: Int): String {
        val chars: CharArray = ("012").toCharArray()

        var i = i
        val builder = StringBuilder()
        do {
            builder.append(chars[i % base])
            i /= base
        } while (i > 0)
        return builder.reverse().toString()
    }

    override fun getSolution(input: List<Equation>): Any {
        //0 = +
        //1 = *
        //1 = || -> concat

        val possibleEquations = mutableListOf<Equation>()
        for (equation in input) {
            val bit = equation.numbers.size - 1
            val highestNumber = ((3.0).pow(bit.toDouble()) - 1).toInt()

            for (i in 0..highestNumber) {
                val trinary = convertIntToBase(i, 3).padStart(bit, '0').toCharArray()

                var solution: Long = equation.numbers[0].toLong()
                var count = 0
                for (operator in 1..<equation.numbers.size) {
                    val n = equation.numbers[operator]

                    if (trinary[count] == '0') {
                        solution += n
                    } else if (trinary[count] == '1') {
                        solution *= n
                    } else if (trinary[count] == '2') {
                        solution = ("$solution$n").toLong()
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
