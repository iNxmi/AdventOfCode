package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i

object Y2026C06P1 : Y2026C06(PART_1) {

    private val ORIENTATION = mapOf(
        1 to Vector2i(47, 30),
        2 to Vector2i(29, 59),
        3 to Vector2i(56, 35)
    )

    override fun getSolution(input: Map<Int, Collection<Int>>) = null

}
