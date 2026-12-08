package com.memphis.aoc.solution.y2015.c19

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C19P0 : Y2015C19() {

    override val part = PART_0
    override val bonus = 5.0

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

    override fun getSolution(input: Input) = getPossibleMolecules(input.molecule, input.rules).size

}
