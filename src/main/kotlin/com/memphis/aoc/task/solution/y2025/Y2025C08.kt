package com.memphis.aoc.task.solution.y2025

import com.memphis.aoc.print
import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task
import org.joml.Vector3i
import java.text.NumberFormat

object Y2025C08 : Task<Set<Vector3i>>(2025, 8) {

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

fun main() = Y2025C08.getTestVerifications().print()
//fun main() = Y2025C08().getResults().print()
//fun main() = Y2025C08().getVerifications().print()