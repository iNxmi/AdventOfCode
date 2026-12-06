package com.memphis.aoc.solution.y2025

import com.memphis.aoc.challenge.Challenge
import org.joml.Vector3i
import java.text.NumberFormat

object Y2025C08 : Challenge<Set<Vector3i>>(2025, 8) {

    override fun getProcessedInput(raw: String) = raw.lines().map {
        val split = it.split(",")

        val x = split[0].toInt()
        val y = split[1].toInt()
        val z = split[2].toInt()

        Vector3i(x, y, z)
    }.toSet()

    override fun getPartA() = object : Part.A<Set<Vector3i>>(this) {
        override fun solve(input: Set<Vector3i>): Long {
            input.forEach {
                log.debug { it.toString(NumberFormat.getNumberInstance()) }
            }
            log.debug { input.size }
            return 0
        }
    }

    override fun getPartB() = object : Part.B<Set<Vector3i>>(this) {
        override fun solve(input: Set<Vector3i>) = null
    }

}