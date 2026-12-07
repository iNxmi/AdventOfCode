package com.memphis.aoc.solution.y2016.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016
import org.joml.Vector2i

abstract class Y2016C08(part: Part) : Solution<List<Y2016C08.Instruction>>(YEAR_2016, CHALLENGE_08, part) {

    companion object {
        val DISPLAY_SIZE = Vector2i(50, 6)
    }

    interface Instruction {
        fun execute(display: MutableSet<Vector2i>)
    }

    class InstructionSet(val width: Int, val height: Int) : Instruction {
        override fun execute(display: MutableSet<Vector2i>) {
            for (y in 0 until height)
                for (x in 0 until width)
                    display.add(Vector2i(x, y))
        }
    }

    class InstructionShiftColumn(val x: Int, val amount: Int) : Instruction {
        override fun execute(display: MutableSet<Vector2i>) {
            val pixels = display.filter { it.x == x }
            display.removeAll(pixels)
            val updated = pixels.map {
                val value = (it.y + amount) % DISPLAY_SIZE.y
                Vector2i(it.x, value)
            }
            display.addAll(updated)
        }
    }

    class InstructionShiftRow(val y: Int, val amount: Int) : Instruction {
        override fun execute(display: MutableSet<Vector2i>) {
            val pixels = display.filter { it.y == y }
            display.removeAll(pixels)
            val updated = pixels.map {
                val value = (it.x + amount) % DISPLAY_SIZE.x
                Vector2i(value, it.y)
            }
            display.addAll(updated)
        }
    }

    override fun getProcessedInput(raw: String) = raw.lines().map { line ->
        val arguments = Regex("\\d+").findAll(line).toList()
        val arg0 = arguments[0].value.toInt()
        val arg1 = arguments[1].value.toInt()

        if (line.startsWith("rect")) {
            InstructionSet(arg0, arg1)
        } else if (line.startsWith("rotate column")) {
            InstructionShiftColumn(arg0, arg1)
        } else if (line.startsWith("rotate row")) {
            InstructionShiftRow(arg0, arg1)
        } else {
            throw IllegalStateException("Unexpected line '$line'")
        }
    }

}
