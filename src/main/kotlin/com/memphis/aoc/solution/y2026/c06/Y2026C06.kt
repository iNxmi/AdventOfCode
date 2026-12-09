package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import org.joml.Vector2i
import org.joml.plus
import space.kscience.kmath.nd.Floa64FieldOpsND.Companion.mutableStructureND
import space.kscience.kmath.nd.ShapeND
import space.kscience.kmath.nd.Structure2D
import space.kscience.kmath.nd.as2D
import kotlin.math.sqrt

abstract class Y2026C06 : Solution<Map<Int, Collection<Int>>>() {

    override val year = YEAR_2026
    override val challenge = CHALLENGE_06

    private val regex = Regex("""\d+""")
    override fun getProcessedInput(raw: String) = raw.trim().lineSequence().associate { line ->
        val numbers = regex.findAll(line).map { it.value.toInt() }.toList()
        numbers.first() to numbers.subList(1, numbers.size)
    }

    protected fun getConnections(input: Map<Int, Collection<Int>>): Map<Int, Collection<Int>> {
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
        return connections
    }

    private val offsets = setOf(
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

    protected fun getMatrix(connections: Map<Int, Collection<Int>>): Structure2D<Double> {
        val size = sqrt(connections.keys.size.toDouble()).toInt()
        val matrix = mutableStructureND(ShapeND(size,size)) { 0.0 }.as2D()

        val corners = connections.filter{ it.value.size == 2 }.keys.toMutableSet()
        val sides = connections.filter{ it.value.size == 3 }.keys.toMutableSet()
        val inside = connections.filter{ it.value.size == 4 }.keys.toMutableSet()

        val queue = ArrayDeque<Vector2i>()

        val position = Vector2i(0, 0)
        matrix[position.x, position.y] = corners.first().toDouble()
        for(offset in offsets) {
            val neighbor = position + offset

            if(neighbor.x < 0 || neighbor.x >= size)
                continue
            if(neighbor.y < 0 || neighbor.y >= size)
                continue

            queue.add(neighbor)
        }

        while(queue.isNotEmpty()) {
            val position = queue.removeFirst()

            val neighborLights = mutableSetOf<Int>()

            val con = when(getAggregate(size, position)) {
                Aggregate.CORNER -> corners
                Aggregate.SIDE -> sides
                Aggregate.INSIDE -> inside
            }

            for(offset in offsets) {
                val neighborPosition = position + offset

                if(neighborPosition.x < 0 || neighborPosition.x >= size)
                    continue
                if(neighborPosition.y < 0 || neighborPosition.y >= size)
                    continue

                if(matrix[neighborPosition.x, neighborPosition.y] != 0.0) {
                    neighborLights.add(matrix[neighborPosition.x, neighborPosition.y].toInt())
                    continue
                }

                if(!queue.contains(neighborPosition))
                    queue.add(neighborPosition)
            }

            val possible = con.filter{ connections[it]!!.containsAll(neighborLights) }
            val light = possible.first()
            matrix[position.x, position.y] = light.toDouble()
            con.remove(light)
        }

        return matrix
    }

}
