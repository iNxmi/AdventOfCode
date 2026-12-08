package com.memphis.aoc.solution.y2015.c13

import com.memphis.aoc.challenge.Part.PART_0
import com.memphis.aoc.extension.permutations

object Y2015C13P0 : Y2015C13() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Input): Any {
        val permutations = input.people.toList().permutations()

        val sums = mutableSetOf<Int>()
        for (list in permutations) {
            var sum = 0
            for (i in list.indices) {
                val personA = list[i]
                val personB = list[(i + 1) % list.size]

                val ruleA = Pair(personA, personB)
                val happinessA = input.rules[ruleA] ?: throw IllegalStateException("no  rule '$ruleA'")

                val ruleB = Pair(personB, personA)
                val happinessB = input.rules[ruleB] ?: throw IllegalStateException("no  rule '$ruleB'")

                sum += happinessA + happinessB
            }
            sums.add(sum)
        }

        return sums.max()
    }

}
