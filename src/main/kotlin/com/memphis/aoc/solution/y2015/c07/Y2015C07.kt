package com.memphis.aoc.solution.y2015.c07

import com.memphis.aoc.challenge.Challenge.CHALLENGE_07
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C07(part: Part) : Solution<Map<String, String>>(YEAR_2015, CHALLENGE_07, part) {

    override fun getProcessedInput(raw: String): Map<String, String> {
        val string = raw
            .replace("NOT", "!")
            .replace("AND", "&")
            .replace("OR", "|")
            .replace("LSHIFT", "<")
            .replace("RSHIFT", ">")
            .replace("->", "=")
            .replace(" ", "")

        val wires = mutableMapOf<String, String>()
        string.lines().forEach { line ->
            val split = line.split("=")
            val id = split[1]
            val value = split[0]
            wires[id] = value
        }

        return wires
    }

    private fun UShort.shl(bits: Int): UShort = this.toInt().shl(bits).toUShort()
    private fun UShort.shr(bits: Int): UShort = this.toInt().shr(bits).toUShort()

    protected fun evaluate(
        states: MutableMap<String, UShort>,
        wires: Map<String, String>,
        id: String
    ): UShort {
        if (states.containsKey(id))
            return states[id]!!

        val value = wires[id] ?: throw IllegalStateException("No value for '$id'")
        val operator = extract(value, setOf('!', '&', '|', '<', '>'))

        val split = value.split(operator)
        val a = if (split[0].isEmpty()) 0u else getOrEvaluate(
            states,
            wires,
            split[0]
        ) // 'NOT' operator has no variable in position 0 so this is a workaround
        val b = getOrEvaluate(states, wires, split[1])

        states[id] = when (operator) {
            "!" -> b.inv()
            "&" -> a and b
            "|" -> a or b
            "<" -> a.shl(b.toInt())
            ">" -> a.shr(b.toInt())
            else -> getOrEvaluate(states, wires, value)
        }
        return states[id]!!
    }

    private fun getOrEvaluate(cache: MutableMap<String, UShort>, wires: Map<String, String>, string: String): UShort =
        string.toUShortOrNull() ?: evaluate(cache, wires, string)

    private fun extract(string: String, chars: Set<Char>): String {
        chars.forEach { char ->
            if (string.contains(char))
                return char.toString()
        }

        return ""
    }

}
