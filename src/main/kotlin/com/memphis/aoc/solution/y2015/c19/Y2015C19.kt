package com.memphis.aoc.solution.y2015.c19

import com.memphis.aoc.challenge.Challenge.CHALLENGE_19
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C19(part: Part) : Solution<Y2015C19.Input>(YEAR_2015, CHALLENGE_19, part) {

    data class Rule(val pattern: String, val replacement: String) {
        val regex = Regex(pattern)
    }

    data class Input(val molecule: String, val rules: Set<Rule>)

    override fun getProcessedInput(raw: String): Input {
        val split = raw.replace("Rn", "(")
            .replace("Ar", ")")
            .split("\n\n")

        val molecule = split[1].trim()
        val rules = split[0].trim().lines().map { line ->
            val split = line.split(" => ")
            val pattern = split[0].trim()
            val replacement = split[1].trim()

            Rule(pattern, replacement)
        }.toSet()

        return Input(molecule, rules)
    }

}
