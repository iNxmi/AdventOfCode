package com.memphis.aoc.solution.y2026

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger
import org.joml.Vector2i
import org.joml.plus
import kotlin.math.sqrt

object Y2026C06 : Challenge<Map<Int, Set<Int>>>(2026, 6) {

    override fun getProcessedInput(raw: String) = raw.lineSequence().associate { line ->
        val split = line.split("-")

        val startLight = split[0].toInt()
        val endLights = split[1].split(",").map(String::toInt).toSet()

        startLight to endLights
    }

    private val OFFSETS = setOf(
        Vector2i(0, 1),
        Vector2i(1, 0),
        Vector2i(0, -1),
        Vector2i(-1, 0)
    )

    private enum class Aggregate {
        CORNER,
        SIDE,
        INSIDE
    }

    private fun getAggregate(size: Int, position: Vector2i): Aggregate {
        if(position.x > 0 && position.y > 0 && position.x < (size - 1) && position.y < (size - 1))
            return Aggregate.INSIDE

        if(position == Vector2i(0, 0) || position == Vector2i(size - 1, 0) || position == Vector2i(0, size - 1)|| position == Vector2i(size - 1, size-1))
            return Aggregate.CORNER

        return Aggregate.SIDE
    }

    override fun getSolutionA(log: KLogger, input: Map<Int, Set<Int>>): Int {
        val connections = mutableMapOf<Int, MutableList<Int>>()
        for((start, endList) in input) {
            if(!connections.containsKey(start))
                connections[start] = mutableListOf()

            for(end in endList) {
                if(!connections.containsKey(end))
                    connections[end] = mutableListOf()

                connections[start]!!.add(end)
                connections[end]!!.add(start)
            }
        }

        val size = sqrt(connections.keys.size.toDouble()).toInt()

        val corners = connections.filter{ it.value.size == 2 }.keys
        val sides = connections.filter{ it.value.size == 3 }.keys
        val inside = connections.filter{ it.value.size == 4 }.keys

        val queue = ArrayDeque<Vector2i>()
        val lights = mutableMapOf<Vector2i, Int>()

        val position = Vector2i(0, 0)
        lights[position] = corners.first()
        for(offset in OFFSETS) {
            val neighbor = position + offset

            if(neighbor.x < 0 || neighbor.x >= size)
                continue
            if(neighbor.y < 0 || neighbor.y >= size)
                continue

            queue.add(neighbor)
        }

        while(queue.isNotEmpty()) {
            val position = queue.removeFirst()
            log.debug {"queue=$queue"}
            log.debug {"lights=$lights"}
            log.debug {"position=$position"}

            val neighborLights = mutableSetOf<Int>()

            for(offset in OFFSETS) {
                val neighborPosition = position + offset

                if(neighborPosition.x < 0 || neighborPosition.x >= size)
                    continue
                if(neighborPosition.y < 0 || neighborPosition.y >= size)
                    continue

                if(lights.containsKey(neighborPosition)) {
                    neighborLights.add(lights[neighborPosition]!!)
                } else {
                    if(!queue.contains(neighborPosition) && !lights.keys.contains(neighborPosition))
                        queue.add(neighborPosition)
                }
            }
            log.debug {"neighborLights=$neighborLights"}

            val con = when(getAggregate(size, position)) {
                Aggregate.CORNER -> corners
                Aggregate.SIDE -> sides
                Aggregate.INSIDE -> inside
            }

            val possible = con.filter{it !in lights.values}.filter{ connections[it]!!.containsAll(neighborLights) }
            log.debug {"possible=$possible"}
            val light = possible.first()
            lights[position] = light
            log.debug {"light=$light"}

            log.debug {""}
        }

        for(y in 0 until size) {
            for (x in 0 until size) {
                val position = Vector2i(x, y)
                val light = lights[position]
                print("$light ".padEnd(5))
            }
            println()
        }
        log.debug { size }

        return lights[Vector2i(size/2 , size/2 )]!!
    }

    override fun getSolutionB(log: KLogger, input: Map<Int, Set<Int>>) = null

}