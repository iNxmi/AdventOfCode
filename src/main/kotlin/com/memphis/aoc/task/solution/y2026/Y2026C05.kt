package com.memphis.aoc.task.solution.y2026

import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.print
import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task

class Y2026C05 : Task<Set<Y2026C05.Instruction>>(2026, 5) {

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

            fun parse(raw: String): Instruction? = PARSER.firstNotNullOfOrNull{ (regex, factory) ->
                regex.matchEntire(raw.trim())?.let(factory)
            }
        }
    }

    private val regex = Regex("\\[([^\\[\\]]*)\\]")
    override fun getProcessedInput(raw: String) = regex.findAll(raw.trim()).map { match ->
        val rawInstruction = match.groupValues[1]
        Instruction.parse(rawInstruction) ?:
            throw AOCException(log, "Invalid instruction '$rawInstruction'.")
    }.toSet()

    override fun getPartA() = object : Part.A<Set<Instruction>>(this) {
        override fun solve(input: Set<Instruction>): Int {
            val results = mutableSetOf<Int>()

            for (instructionA in input)
                for (instructionB in input)
                    for (instructionC in input) {
                        var value = 0
                        value = instructionA.convert(value)
                        value = instructionB.convert(value)
                        value = instructionC.convert(value)
                        results.add(value)
                    }

            return results.sum()
        }
    }

    override fun getPartB() = object : Part.B<Set<Instruction>>(this) {
        override fun solve(input: Set<Instruction>): Int {
            val stack = ArrayDeque<Int>()
            stack.add(0)

            val results = mutableSetOf<Int>()
            while(stack.isNotEmpty()) {
                val value = stack.removeLast()
                for(instruction in input) {
                    val result = instruction.convert(value)
                    if(result >= 10000)
                        continue

                    if(results.contains(result))
                        continue

                    stack.add(result)
                    results.add(result)
                }
            }

            return results.sum()
        }
    }

}

//fun main() = Y2026C05().getTestVerifications().print()
fun main() = Y2026C05().getResults().print()
//fun main() = Y2026C05().getVerifications().print()