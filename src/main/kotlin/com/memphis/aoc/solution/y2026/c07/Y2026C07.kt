package com.memphis.aoc.solution.y2026.c07

import com.memphis.aoc.challenge.Challenge.CHALLENGE_07
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import org.joml.Vector2i
import org.joml.plus

abstract class Y2026C07(part: Part) : Solution<Collection<Y2026C07.Instruction>>(YEAR_2026, CHALLENGE_07, part) {

    sealed class Instruction(
        val name: String,
        val convert: (Map<String, Vector2i>) -> Vector2i
    ) {

        class Define(
            name: String,
            val x: Int,
            val y: Int
        ): Instruction(name, { Vector2i(x, y) })

        class Offset(
            name: String,
            val xOffset: Int,
            val yOffset: Int,
            val origin: String
        ): Instruction(name, { values ->
            val start = values[origin]!!
            Vector2i(start.x + xOffset, start.y + yOffset)
        })

        class Between(
            name: String,
            val first: String,
            val second: String
        ): Instruction(name, {values ->
            val a = values[first]!!
            val b = values[second]!!

            (a + b) / 2
        })
    }

    data class Input(
        val defines: Collection<Instruction.Define>,
        val offsets: Collection<Instruction.Offset>,
        val betweens: Collection<Instruction.Between>,
    )

    private val regexDefine = Regex("""(\w+) is at (\d+),(\d+)""")
    private val regexOffset = Regex("""(\w+) is ([+-]\d+),([+-]\d+) from (\w+)""")
    private val regexBetween = Regex("""(\w+) is between (\w+) and (\w+)""")

    override fun getProcessedInput(raw: String) : Set<Instruction> {
        val defines = regexDefine.findAll(raw).map { match ->
            val name = match.groupValues[1]
            val x = match.groupValues[2].toInt()
            val y = match.groupValues[3].toInt()

            Instruction.Define(name, x, y)
        }.toSet()

        val offsets = regexOffset.findAll(raw).map { match ->
            val name = match.groupValues[1]
            val offsetX = match.groupValues[2].toInt()
            val offsetY = match.groupValues[3].toInt()
            val origin = match.groupValues[4]

            Instruction.Offset(name, offsetX, offsetY, origin)
        }.toSet()

        val betweens = regexBetween.findAll(raw).map { match ->
            val name = match.groupValues[1]
            val betweenA = match.groupValues[2]
            val betweenB = match.groupValues[3]

            Instruction.Between(name, betweenA, betweenB)
        }.toSet()

        return buildSet {
            addAll(defines)
            addAll(offsets)
            addAll(betweens)
        }
    }

}
