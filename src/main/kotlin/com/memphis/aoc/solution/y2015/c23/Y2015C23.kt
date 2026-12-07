package com.memphis.aoc.solution.y2015.c23

import com.memphis.aoc.challenge.Challenge.CHALLENGE_23
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import kotlin.math.absoluteValue

abstract class Y2015C23(part: Part) : Solution<List<String>>(YEAR_2015, CHALLENGE_23, part) {

    override fun getProcessedInput(raw: String) = raw.lines()

    protected fun simulate(registers: MutableMap<String, UInt>, instructions: List<String>) {
        if (!registers.containsKey("a"))
            registers["a"] = 0u
        if (!registers.containsKey("b"))
            registers["b"] = 0u
        if (!registers.containsKey("pc"))
            registers["pc"] = 0u

        while (registers["pc"]!! < instructions.size.toUInt()) {
            val instruction = instructions[registers["pc"]!!.toInt()]
            val split = instruction.replace(",", "").split(" ")
            val opcode = split[0]
            val arg0 = split[1]
            when (opcode) {
                "hlf" -> {
                    registers[arg0] = registers[arg0]!! / 2u
                    registers["pc"] = registers["pc"]!! + 1u
                }

                "tpl" -> {
                    registers[arg0] = registers[arg0]!! * 3u
                    registers["pc"] = registers["pc"]!! + 1u
                }

                "inc" -> {
                    registers[arg0] = registers[arg0]!! + 1u
                    registers["pc"] = registers["pc"]!! + 1u
                }

                "jmp" -> {
                    val offset = arg0.toInt()
                    val uOffset = offset.absoluteValue.toUInt()
                    if ("+" in instruction) {
                        registers["pc"] = registers["pc"]!! + uOffset
                    } else if ("-" in instruction) {
                        registers["pc"] = registers["pc"]!! - uOffset
                    }
                }

                "jie" -> {
                    val register = arg0
                    if (registers[register]!! % 2u == 0u) {
                        val offset = split[2].toInt()
                        val uOffset = offset.absoluteValue.toUInt()
                        if ("+" in instruction) {
                            registers["pc"] = registers["pc"]!! + uOffset
                        } else if ("-" in instruction) {
                            registers["pc"] = registers["pc"]!! - uOffset
                        }
                    } else {
                        registers["pc"] = registers["pc"]!! + 1u
                    }
                }

                "jio" -> {
                    val register = arg0
                    if (registers[register]!! == 1u) {
                        val offset = split[2].toInt()
                        val uOffset = offset.absoluteValue.toUInt()
                        if ("+" in instruction) {
                            registers["pc"] = registers["pc"]!! + uOffset
                        } else if ("-" in instruction) {
                            registers["pc"] = registers["pc"]!! - uOffset
                        }
                    } else {
                        registers["pc"] = registers["pc"]!! + 1u
                    }
                }
            }
        }
    }

}
