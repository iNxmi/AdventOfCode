package com.memphis.aoc.task.solution.y2026

import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.print
import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task

class Y2026C05 : Task<Set<Y2026C05.Instruction>>(2026, 5) {

    sealed class Instruction(val convert: (Int) -> Int) {
        data class Set(val number: Int) : Instruction({ it * 10 + number })

        data class Multiply(val number: Int) : Instruction({ it * number })

        data class Divide(val number: Int) : Instruction({ it / number })

        data class Replace(val old: Int, val new: Int) : Instruction({
            it.toString().replace(old.toString(), new.toString()).toInt()
        })

        data object Octal : Instruction({ it.toString(8).toInt() })

        data object Backspace : Instruction({ it / 10 })
    }

    override fun getProcessedInput(raw: String) = raw.trim().replace("[", "").replace("]", "").split(" ").map { value ->
        if (value.startsWith("*")) {
            val number = value.drop(1).toInt()
            Instruction.Multiply(number)
        } else if (value.startsWith("/")) {
            val number = value.drop(1).toInt()
            Instruction.Divide(number)
        } else if (value.contains("->")) {
            val split = value.split("->")
            val numberA = split.first().toInt()
            val numberB = split.last().toInt()
            Instruction.Replace(numberA, numberB)
        } else if (value == "oct") {
            Instruction.Octal
        } else if (value == "bksp") {
            Instruction.Backspace
        } else if (value.toIntOrNull() != null) {
            val number = value.toInt()
            Instruction.Set(number)
        } else {
            throw AOCException(log, "Invalid instruction string '$value'.")
        }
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
            return 0
        }
    }

}

fun main() = Y2026C05().getTestVerifications().print()
//fun main() = Y2026C05().getResults().print()
//fun main() = Y2026C05().getVerifications().print()