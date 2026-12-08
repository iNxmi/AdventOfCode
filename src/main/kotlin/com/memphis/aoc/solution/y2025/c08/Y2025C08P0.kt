package com.memphis.aoc.solution.y2025.c08

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector3i
import java.text.NumberFormat

object Y2025C08P0 : Y2025C08() {

    override val part = PART_0

    override fun getSolution(input: Set<Vector3i>): Long {
        input.forEach {
            log.debug { it.toString(NumberFormat.getNumberInstance()) }
        }
        log.debug { input.size }
        return 0
    }

}
