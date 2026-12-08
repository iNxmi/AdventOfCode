package com.memphis.aoc.solution.y2016.c08

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2016C08P0 : Y2016C08() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Instruction>): Any {
        val display = mutableSetOf<Vector2i>()
        input.forEach { it.execute(display) }
        return display.size
    }

}
