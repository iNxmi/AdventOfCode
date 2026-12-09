package com.memphis.aoc.solution.y2026.c09

import com.memphis.aoc.challenge.Challenge.CHALLENGE_09
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import com.memphis.aoc.exception.AOCException
import org.joml.Vector2i

abstract class Y2026C09 : Solution<Map<Vector2i, Y2026C09.Component>>() {

    override val year = YEAR_2026
    override val challenge = CHALLENGE_09

    enum class Component {
        OBSTRUCTION,
        TRACE_DAMAGED,

        TRACE_VERTICAL,
        TRACE_HORIZONTAL,

        TRACE_BOTTOM_RIGHT,
        TRACE_BOTTOM_LEFT,

        TRACE_TOP_RIGHT,
        TRACE_TOP_LEFT
    }

    override fun getProcessedInput(raw: String) : Map<Vector2i, Component> = buildMap {
        raw.trim().lineSequence().forEachIndexed { y, line ->
            line.forEachIndexed { x, character ->
                val position = Vector2i(x, y)
                val component = when(character) {
                    '#' -> Component.OBSTRUCTION
                    '.' -> Component.TRACE_DAMAGED

                    '|' -> Component.TRACE_VERTICAL
                    '-' -> Component.TRACE_HORIZONTAL

                    'F' -> Component.TRACE_BOTTOM_RIGHT
                    '7' -> Component.TRACE_BOTTOM_LEFT

                    'L' -> Component.TRACE_TOP_RIGHT
                    'J' -> Component.TRACE_TOP_LEFT

                    else -> throw AOCException(log, "Invalid character '$character'")
                }
                put(position, component)
            }
        }
    }

}
