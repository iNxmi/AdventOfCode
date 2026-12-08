package com.memphis.aoc.solution.y2016.c08

import com.memphis.aoc.challenge.Part.PART_1
import com.memphis.aoc.solution.common.ASCIILetter
import org.joml.Vector2i

object Y2016C08P1 : Y2016C08() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Instruction>): Any {
        val display = mutableSetOf<Vector2i>()
        input.forEach { it.execute(display) }

        val letters = mutableListOf<String>()
        for (i in 0 until DISPLAY_SIZE.x / ASCIILetter.LETTER_SIZE.x) {
            val sb = StringBuilder()
            for (y in 0 until ASCIILetter.LETTER_SIZE.y) {
                for (xOffset in 0 until ASCIILetter.LETTER_SIZE.x) {
                    val x = i * ASCIILetter.LETTER_SIZE.x + xOffset
                    val char = if (display.contains(Vector2i(x, y))) '@' else '.'
                    sb.append(char)
                }
                sb.appendLine()
            }
            letters.add(sb.toString().trimIndent())
        }

        return letters.joinToString("") { ASCIILetter.getCharacter(it).toString() }
    }

}
