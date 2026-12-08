package com.memphis.aoc.solution.y2015.c13

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.extension.permutations

object Y2015C13P1 : Y2015C13() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Input): Any {
        val permutations = input.people.toList().permutations()

        val sums = mutableSetOf<Int>()
        for (list in permutations) {
            for (i in list.indices) {
                var sum = 0
                for (j in list.indices) {
                    if (i == j)
                        continue

                    val personA = list[j]
                    val personB = list[(j + 1) % list.size]

                    val ruleA = Pair(personA, personB)
                    val happinessA = input.rules[ruleA] ?: 0

                    val ruleB = Pair(personB, personA)
                    val happinessB = input.rules[ruleB] ?: 0

                    sum += happinessA + happinessB
                }
                sums.add(sum)
            }
        }

        return sums.max()
    }

}
