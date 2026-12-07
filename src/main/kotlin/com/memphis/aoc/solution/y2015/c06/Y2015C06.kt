package com.memphis.aoc.solution.y2015.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import com.memphis.aoc.exception.AOCException
import org.joml.Vector2i

abstract class Y2015C06(part: Part) : Solution<List<Y2015C06.Operation>>(YEAR_2015, CHALLENGE_06, part) {

    enum class Type { ON, TOGGLE, OFF }
    data class Operation(val type: Type, val start: Vector2i, val end: Vector2i)

    protected val size = 1000

    override fun getProcessedInput(raw: String): List<Operation> {
        val string = raw
            .replace("turn on", "on")
            .replace("turn off", "off")
            .replace(" through", "")

        val operations = mutableListOf<Operation>()
        string.lines().forEach { line ->
            val type = with(line) {
                when {
                    line.contains("on") -> Type.ON
                    line.contains("toggle") -> Type.TOGGLE
                    line.contains("off") -> Type.OFF
                    else -> throw AOCException(log, "Unexpected line $line")
                }
            }

            val split = line.split(" ")
            val strStart = split[1].trim()
            val strEnd = split[2].trim()

            val start = Vector2i(strStart.split(",")[0].toInt(), strStart.split(",")[1].toInt())
            val end = Vector2i(strEnd.split(",")[0].toInt(), strEnd.split(",")[1].toInt())

            operations.add(Operation(type, start, end))
        }

        return operations
    }

}
