package com.memphis.aoc.solution.y2015.c08

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C08P0 : Y2015C08() {

    override val part = PART_0
    override val bonus = 5.0

    private fun escape(string: String): String {
        var result = string
            .subSequence(1..<string.length - 1).toString()
            .replace("\\\\", "\\")
            .replace("\\\"", "\"")

        val regex = ("\\\\x([a-f]|\\d){2}").toRegex()
        val finds = regex.findAll(result)

        finds.forEach { a ->
            result = result.replace(a.value, a.value.substring(2..3).hexToInt().toChar().toString())
        }

        return result
    }

    override fun getSolution(input: List<String>): Any {
        val code = input.sumOf { it.length }
        val memory = input.map { escape(it) }.sumOf { it.length }
        return code - memory
    }

}
