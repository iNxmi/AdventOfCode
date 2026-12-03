package com.memphis.aoc.task.solution.y2015

import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task

class Y2015C08 : Task<List<String>>(2015, 8) {

    override fun getProcessedInput(raw: String): List<String> = raw.lines()

    @OptIn(ExperimentalStdlibApi::class)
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

    private fun unescape(string: String): String {
        var result = string
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")

        result = "\"$result\""

        return result
    }

    override fun getPartA() = object : Part<List<String>>(
        this, Suffix.A,
        bonus = 5.0
    ) {
        override fun solve(input: List<String>): Any {
            val code = input.sumOf { it.length }
            val memory = input.map { escape(it) }.sumOf { it.length }
            return code - memory
        }
    }

    override fun getPartB() = object : Part<List<String>>(
        this, Suffix.B,
        bonus = 10.0
    ) {
        override fun solve(input: List<String>): Any {
            val newlyEncoded = input.map { unescape(it) }.sumOf { it.length }
            val original = input.sumOf { it.length }
            return newlyEncoded - original
        }
    }

}
