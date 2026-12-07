package com.memphis.aoc.solution.y2015.c02

import com.memphis.aoc.challenge.Part
import org.joml.Vector3i

object Y2015C02P1 : Y2015C02(Part.PART_1) {

    override fun getSolution(input: List<Vector3i>) = input.sumOf { dimension ->
        val length = dimension.x
        val width = dimension.y
        val height = dimension.z

        val sorted = listOf(length, width, height).sorted()
        val a = sorted[0]
        val b = sorted[1]

        2 * (a + b) + length * width * height
    }

}