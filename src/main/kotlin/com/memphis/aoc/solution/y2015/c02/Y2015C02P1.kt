package com.memphis.aoc.solution.y2015.c02

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector3i

object Y2015C02P1 : Y2015C02() {

    override val part = PART_1
    override val bonus = 10.0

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