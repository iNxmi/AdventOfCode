package com.memphis.aoc.solution.y2026.c09

import com.memphis.aoc.challenge.Part.PART_0
import com.memphis.aoc.exception.AOCException
import org.joml.Vector2i
import org.joml.plus
import kotlin.time.Duration
import kotlin.time.DurationUnit

object Y2026C09P0 : Y2026C09() {

    override val part = PART_0

    private val UP = Vector2i(0, -1)
    private val DOWN = Vector2i(0, 1)
    private val LEFT = Vector2i(-1, 0)
    private val RIGHT = Vector2i(1, 0)
    private val OFFSETS = setOf(UP, DOWN, LEFT, RIGHT)

    private fun getRepairedMotherboard(broken: Motherboard): Motherboard {
        val components = broken.components.toMutableMap()

        var running = true
        while(running) {
            running = false

            for((position, component) in components) {
                if(component != Component.TRACE_DAMAGED)
                    continue

                val neighborOffsets = mutableSetOf<Vector2i>()
                for(offset in OFFSETS) {
                    val positionNeighbor = position + offset

                    if(position.x < 0 || position.x >= broken.size.x)
                        continue
                    if(position.y < 0 || position.y >= broken.size.y)
                        continue

                    if(!components.containsKey(positionNeighbor))
                        continue

                    val componentNeighbor = components[positionNeighbor]!!
                    if(componentNeighbor == Component.OBSTRUCTION)
                        continue

                    for(normal in componentNeighbor.normals) {
                        val comparison = normal.vector + offset
                        if(comparison.lengthSquared() != 0L)
                            continue

                        neighborOffsets.add(offset)
                        break
                    }
                }

                if(neighborOffsets.size != 2)
                    continue

                log.debug{neighborOffsets}

                val component = if(neighborOffsets.contains(UP) && neighborOffsets.contains(DOWN)) {
                    Component.TRACE_VERTICAL
                } else if(neighborOffsets.contains(LEFT) && neighborOffsets.contains(RIGHT)) {
                    Component.TRACE_HORIZONTAL
                } else if(neighborOffsets.contains(UP) && neighborOffsets.contains(RIGHT)) {
                    Component.TRACE_TOP_RIGHT
                } else if(neighborOffsets.contains(UP) && neighborOffsets.contains(LEFT)) {
                    Component.TRACE_TOP_LEFT
                } else if(neighborOffsets.contains(DOWN) && neighborOffsets.contains(RIGHT)) {
                    Component.TRACE_BOTTOM_RIGHT
                } else if(neighborOffsets.contains(DOWN) && neighborOffsets.contains(LEFT)) {
                    Component.TRACE_BOTTOM_LEFT
                } else {
                    throw AOCException(log, "some exception")
                }

                components[position] = component
                running = true

//                for(y in 0 until broken.size.y) {
//                    for (x in 0 until broken.size.x) {
//                        val position = Vector2i(x, y)
//                        val component = components[position]
//                        print("${component!!.character}")
//                    }
//                    println()
//                }
            }
        }

        return Motherboard(broken.size, components)
    }

    private fun getPositionFactor(x: Int, y: Int): Double = 1000.0 * x + y + 1

    override fun getSolution(input: Motherboard): Long {
        val motherboard = getRepairedMotherboard(input)

        var duration = Duration.ZERO
        motherboard.components.forEach { (position, component) ->
            duration += component.duration * getPositionFactor(position.x, position.y)
        }

        return duration.toLong(DurationUnit.MICROSECONDS)
    }

}
