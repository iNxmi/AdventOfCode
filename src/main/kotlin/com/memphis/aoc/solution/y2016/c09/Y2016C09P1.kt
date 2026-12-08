package com.memphis.aoc.solution.y2016.c09

import com.memphis.aoc.challenge.Part.PART_1

object Y2016C09P1 : Y2016C09() {

    override val part = PART_1

    /*
   override fun solve(input: List<String>): Any {
            val sbRoot = StringBuilder()
            input.forEach { line ->
                var result = line
                println(result)
                while (true) {
                    val match = Regex("(\\(\\d+x\\d+\\))((\\(\\d+x\\d+\\))*\\w+)").find(result) ?: break
                    println(match.groupValues)

                    val operation = match.groupValues[1]
                    val length = Regex("\\d+").findAll(operation).toList()[0].value.toInt()
                    val repetition = Regex("\\d+").findAll(operation).toList()[1].value.toInt()

                    result =
                        result.replaceRange(
                            match.range.start,
                            operation.length + length + match.range.start,
                            match.groupValues[2].substring(0, length).repeat(repetition).replace("(", "[")
                                .replace(")", "]")
                        )
                }
                sbRoot.append(result)
                sbRoot.appendLine()
            }
     */

    override fun getSolution(input: String) = null

}
