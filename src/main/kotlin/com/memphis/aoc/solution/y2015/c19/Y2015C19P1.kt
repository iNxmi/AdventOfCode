package com.memphis.aoc.solution.y2015.c19

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C19P1 : Y2015C19() {

    override val part = PART_1

    // https://www.reddit.com/r/adventofcode/comments/3xflz8/comment/cy4k8ca/?utm_source=share&utm_medium=web3x&utm_name=web3xcss&utm_term=1&utm_content=share_button
    override fun getSolution(input: Input): Any {
        val reversed = input.rules.map { rule -> Rule(rule.replacement, rule.pattern) }
        reversed.forEach { rule -> log.debug { rule } }

        return "TODO"
    }

}
