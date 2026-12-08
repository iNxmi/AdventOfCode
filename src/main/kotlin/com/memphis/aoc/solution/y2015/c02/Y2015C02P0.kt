package com.memphis.aoc.solution.y2015.c02

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector3i

object Y2015C02P0 : Y2015C02() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: List<Vector3i>) = input.sumOf { dimension ->
        val length = dimension.x
        val width = dimension.y
        val height = dimension.z

        val x = length * width
        val y = width * height
        val z = height * length

        2 * (x + y + z) + minOf(x, y, z)
    }

}