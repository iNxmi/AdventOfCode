package com.memphis.aoc.solution.y2026.c05

import com.memphis.aoc.challenge.Challenge.CHALLENGE_05
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import com.memphis.aoc.exception.AOCException

abstract class Y2026C05(part: Part) : Solution<Set<Y2026C05.Instruction>>(YEAR_2026, CHALLENGE_05, part) {

    sealed class Instruction(val convert: (Int) -> Int) {
        data class Set(val number: Int) : Instruction({
            it * 10 + number
        })

        data class Multiply(val number: Int) : Instruction({
            it * number
        })

        data class Divide(val number: Int) : Instruction({
            it / number
        })

        data class Replace(val old: Int, val new: Int) : Instruction({
            it.toString().replace(old.toString(), new.toString()).toInt()
        })

        data object Octal : Instruction({
            it.toString(8).toInt()
        })

        data object Backspace : Instruction({
            it / 10
        })

        companion object {
            private val PARSER: List<Pair<Regex, (MatchResult) -> Instruction>> = listOf(
                Regex("""\d+""") to {
                    Set(it.value.toInt())
                },
                Regex("""\*(\d+)""") to {
                    Multiply(it.groupValues[1].toInt())
                },
                Regex("""/(\d+)""") to {
                    Divide(it.groupValues[1].toInt())
                },
                Regex("""(\d+)->(\d+)""") to {
                    Replace(it.groupValues[1].toInt(), it.groupValues[2].toInt())
                },
                Regex("oct") to { Octal },
                Regex("bksp") to { Backspace }
            )

            fun parse(raw: String): Instruction? = PARSER.firstNotNullOfOrNull { (regex, factory) ->
                regex.matchEntire(raw.trim())?.let(factory)
            }
        }
    }

    private val regex = Regex("\\[([^\\[\\]]*)\\]")
    override fun getProcessedInput(raw: String) = regex.findAll(raw.trim()).map { match ->
        val rawInstruction = match.groupValues[1]
        Instruction.parse(rawInstruction) ?: throw AOCException(log, "Invalid instruction '$rawInstruction'.")
    }.toSet()

}
