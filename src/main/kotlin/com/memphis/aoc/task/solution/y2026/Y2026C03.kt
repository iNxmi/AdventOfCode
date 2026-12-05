package com.memphis.aoc.task.solution.y2026

import com.memphis.aoc.print
import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task
import org.joml.Vector2i
import org.joml.minus

object Y2026C03 : Task<Y2026C03.Map>(2026, 3) {

    data class Map(
        val size: Vector2i,
        val positions: Set<Vector2i>
    )

    override fun getProcessedInput(raw: String): Map {
        val lines = raw.trim().lines()

        val height = lines.size
        val width = lines.first().length
        val size = Vector2i(width, height)

        val positions = buildSet {
            lines.forEachIndexed { y, line ->
                line.forEachIndexed { x, character ->
                    if (character == '#')
                        add(Vector2i(x, y))
                }
            }
        }

        return Map(size, positions)
    }

    override fun getPartA() = object : Part.A<Map>(this) {
        override fun solve(input: Map): Int {
            val horizontal = mutableMapOf<Int, MutableSet<Int>>()
            val vertical = mutableMapOf<Int, MutableSet<Int>>()
            input.positions.forEach { position ->
                if (!horizontal.containsKey(position.y))
                    horizontal[position.y] = mutableSetOf()

                horizontal[position.y]!!.add(position.x)

                if (!vertical.containsKey(position.x))
                    vertical[position.x] = mutableSetOf()

                vertical[position.x]!!.add(position.y)
            }

            var result = 0
            input.positions.forEach { position ->
                horizontal[position.y]!!.filter { it > position.x }.forEach { x ->
                    vertical[position.x]!!.filter { it > position.y }.forEach { y ->
                        if (x - position.x == y - position.y) {
                            val corner = Vector2i(x, y)
                            if (input.positions.contains(corner))
                                result++
                        }
                    }
                }
            }

            return result
        }
    }

    override fun getPartB() = object : Part.B<Map>(this) {
        override fun solve(input: Map): Int {
            var result = 0
            for (positionA in input.positions) {
                for (positionB in input.positions) {
                    if (positionA == positionB)
                        continue

                    val delta = positionB - positionA

                    val positionC = Vector2i(positionB.x - delta.y, positionB.y + delta.x)
                    if (!input.positions.contains(positionC))
                        continue

                    val positionD = Vector2i(positionC.x - delta.x, positionC.y - delta.y)
                    if (!input.positions.contains(positionD))
                        continue

                    result++
                }
            }

            return result / 4
        }
    }

}

//fun main() = Y2026C03().getTestVerifications().print()
//fun main() = Y2026C03().getResults().print()
fun main(): Unit = Y2026C03.getVerifications().print()