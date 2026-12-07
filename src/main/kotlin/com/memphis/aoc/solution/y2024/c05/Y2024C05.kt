package com.memphis.aoc.solution.y2024.c05

import com.memphis.aoc.challenge.Challenge.CHALLENGE_05
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024

abstract class Y2024C05(part: Part) : Solution<Y2024C05.Input>(YEAR_2024, CHALLENGE_05, part) {

    data class Input(val rules: Map<Int, Set<Int>>, val updates: List<List<Int>>)

    override fun getProcessedInput(raw: String): Input {
        val split = raw.split(("(?m)^\\s*$").toRegex())

        val rulesRaw = split[0].trim()
        val rules = mutableMapOf<Int, MutableSet<Int>>()
        for (rule in rulesRaw.lines()) {
            val first = rule.split("|")[0].toInt()
            val second = rule.split("|")[1].toInt()

            if (rules[first] == null)
                rules[first] = mutableSetOf()

            rules[first]!!.add(second)
        }

        val updatesRaw = split[1].trim()
        val updates = mutableListOf<List<Int>>()
        for (update in updatesRaw.lines())
            updates.add(update.split(",").map { it.toInt() }.toList())

        return Input(rules, updates)
    }

    protected fun isUpdateValidOld(update: List<Int>, rules: Map<Int, Set<Int>>): Int {
        val validRules = mutableSetOf(update.first())
        for (i in 0..<update.size - 1) {
            val m = update[i]
            val n = update[i + 1]

            if (!validRules.contains(m))
                return i
            if (!rules.containsKey(m))
                return i
            if (!rules[m]!!.contains(n))
                return i

            validRules.add(n)
        }

        return -1
    }

    protected fun isUpdateValid(update: List<Int>, rules: Map<Int, Set<Int>>): Int {
        val validPages = mutableSetOf<Int>()

        if (!rules.containsKey(update.first()))
            return 0

        validPages.addAll(rules[update.first()]!!.toList())

        for ((i, n) in update.withIndex()) {
            if (i == 0)
                continue

            if (!validPages.contains(n))
                return i

            if (i == update.size - 1)
                continue

            if (!rules.containsKey(n))
                return i

            validPages.addAll(rules[n]!!.toList())
        }

        return -1
    }

    protected fun getValidUpdates(input: Input): Set<List<Int>> {
        val validUpdates = mutableSetOf<List<Int>>()
        for (update in input.updates)
            if (isUpdateValid(update.toList(), input.rules) == -1)
                validUpdates.add(update)

        return validUpdates
    }

    protected fun getValidUpdatesOld(input: Input): Set<List<Int>> {
        val validUpdates = mutableSetOf<List<Int>>()
        for (update in input.updates)
            if (isUpdateValidOld(update.toList(), input.rules) == -1)
                validUpdates.add(update)

        return validUpdates
    }

    protected fun getInvalidUpdates(input: Input): Set<List<Int>> {
        val validUpdates = mutableSetOf<List<Int>>()
        for (update in input.updates)
            if (isUpdateValid(update.toList(), input.rules) != -1)
                validUpdates.add(update)

        return validUpdates
    }

    protected fun getSolution(updates: Set<List<Int>>) = updates.sumOf { it[(it.size - 1) / 2] }

}
