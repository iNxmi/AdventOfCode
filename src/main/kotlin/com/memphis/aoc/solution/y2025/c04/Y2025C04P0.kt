package com.memphis.aoc.solution.y2025.c04

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2025C04P0 : Y2025C04() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Set<Vector2i>) = getRemovable(input).size

}
