package com.memphis.aoc.solution.y2026.c09

import com.memphis.aoc.challenge.Challenge.CHALLENGE_09
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import com.memphis.aoc.exception.AOCException
import com.memphis.aoc.solution.y2026.c09.Y2026C09.Direction.*
import org.joml.Vector2i
import kotlin.time.Duration
import kotlin.time.Duration.Companion.microseconds

abstract class Y2026C09 : Solution<Y2026C09.Motherboard>() {

    override val year = YEAR_2026
    override val challenge = CHALLENGE_09

    enum class Direction(val vector: Vector2i) {
        UP(Vector2i(0, -1)),
        DOWN(Vector2i(0, 1)),
        LEFT(Vector2i(-1, 0)),
        RIGHT(Vector2i(1, 0))
    }

    enum class Component(
        val character: Char,
        val duration: Duration = Duration.ZERO,
        val normals: Set<Direction> = emptySet()
    ) {
        OBSTRUCTION('#'),
        TRACE_DAMAGED(
            character = '.',
            normals = setOf(UP, DOWN, LEFT, RIGHT)
        ),

        TRACE_VERTICAL(
            character = '|',
            duration = (2).microseconds,
            normals = setOf(UP, DOWN)
        ),
        TRACE_HORIZONTAL(
            character = '-',
            duration = (3).microseconds,
            normals = setOf(LEFT, RIGHT)
        ),

        TRACE_BOTTOM_RIGHT(
            character = 'F',
            duration =(5).microseconds,
            normals = setOf(DOWN, RIGHT)
        ),
        TRACE_BOTTOM_LEFT(
            character = '7',
            duration =(7).microseconds,
            normals = setOf(DOWN, LEFT)
        ),

        TRACE_TOP_RIGHT(
            character = 'L',
            duration =(11).microseconds,
            normals = setOf(UP, RIGHT)
        ),
        TRACE_TOP_LEFT(
            character = 'J',
            duration =(13).microseconds,
            normals = setOf(UP, LEFT)
        )
    }

    data class Motherboard(
        val size: Vector2i,
        val components: Map<Vector2i, Component>
    )

    override fun getProcessedInput(raw: String) : Motherboard {
        val lines = raw.trim().lines()

        val width = lines.first().length
        val height = lines.size
        val size = Vector2i(width, height)

        val components = buildMap {
            lines.forEachIndexed { y, line ->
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

        return Motherboard(size, components)
    }

}
