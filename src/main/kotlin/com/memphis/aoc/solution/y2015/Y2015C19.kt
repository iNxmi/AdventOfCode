package com.memphis.aoc.solution.y2015

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger

object Y2015C19 : Challenge<Y2015C19.Input>(2015, 19) {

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

    private fun getPossibleMolecules(molecule: String, rules: Set<Rule>): Set<String> {
        val result = mutableSetOf<String>()
        rules.forEach { rule ->
            val occurrences = rule.regex.findAll(molecule)
            for (occurrence in occurrences) {
                val range = occurrence.range
                val replaced = molecule.replaceRange(range, rule.replacement)
                result.add(replaced)
            }
        }

        return result
    }

    override fun getSolutionA(log: KLogger, input: Input) = getPossibleMolecules(input.molecule, input.rules).size

    // https://www.reddit.com/r/adventofcode/comments/3xflz8/comment/cy4k8ca/?utm_source=share&utm_medium=web3x&utm_name=web3xcss&utm_term=1&utm_content=share_button
    override fun getSolutionB(log: KLogger, input: Input): Any {
        val reversed = input.rules.map { rule -> Rule(rule.replacement, rule.pattern) }
        reversed.forEach { rule -> log.debug { rule } }

        return "TODO"
    }

}