package com.memphis.aoc.solution.y2026.c10

import com.memphis.aoc.challenge.Part
import org.joml.Vector2i
import org.joml.plus

object Y2026C10P0 : Y2026C10() {

    override val part = Part.PART_0

    private fun getReconstructedPath(cameFrom: Map<Vector2i, Vector2i>, current: Vector2i): List<Vector2i> {
        val result = mutableListOf(current)
        var position = current
        while(position in cameFrom.keys) {
            position = cameFrom[position]!!
            result.add(position)
        }
        return result
    }

    private val OFFSETS = setOf(
        Vector2i(0, -1),
        Vector2i(0, 1),
        Vector2i(-1, 0),
        Vector2i(1, 0),
    )

    private fun getAStar(
        start: Vector2i,
        destination: Vector2i,
        possiblePositions: Set<Vector2i>,
        heuristic: (Vector2i, Vector2i) -> Double
    ): List<Vector2i>? {
        val open = mutableSetOf(start)
        val cameFrom = mutableMapOf<Vector2i, Vector2i>()

        val gScore = mutableMapOf<Vector2i, Double>()
        gScore[start] = 0.0

        val fScore = mutableMapOf<Vector2i, Double>()
        fScore[start] = heuristic(start, destination)

        while(open.isNotEmpty()) {
            val current = open.minBy { fScore.getOrDefault(it, Double.MAX_VALUE) }
            if(current == destination)
                return getReconstructedPath(cameFrom, current)

            open.remove(current)
            for(offset in OFFSETS) {
                val neighbor = current + offset
                if(neighbor !in possiblePositions)
                    continue

                val tentativeGScore = gScore.getOrDefault(current, Double.MAX_VALUE) + 1
                if(tentativeGScore >= gScore.getOrDefault(neighbor, Double.MAX_VALUE))
                    continue

                cameFrom[neighbor] = current
                gScore[neighbor] = tentativeGScore
                fScore[neighbor] = tentativeGScore + heuristic(neighbor, destination)

                if(neighbor in open)
                    continue

                open.add(neighbor)
            }
        }

        return null
    }

    data class SubRegion (
        val robot: Vector2i,
        val shelter: Vector2i,
        val possiblePositions: Set<Vector2i>
    )

    override fun getSolution(input: Collection<Region>) = null
//    override fun getSolution(input: Collection<Region>): Int {
//        val subRegions = mutableSetOf<SubRegion>()
//        for(region in input) {
//            for(robot in region.robots) {
//                val queue = ArrayDeque<Vector2i>()
//                queue.add(robot)
//
//                val possiblePositions = mutableSetOf<Vector2i>()
//                possiblePositions.add(robot)
//                val shelter = Vector2i()
//
//                while(queue.isNotEmpty()) {
//                    val position = queue.removeFirst()
//                    for(offset in OFFSETS) {
//                        val neighbor = position + offset
//                        if(neighbor !in region.possiblePositions)
//                            continue
//
//                        possiblePositions.add(neighbor)
//                        queue.add(neighbor)
//
//                        if(region.)
//                    }
//                }
//            }
//        }
//
//        return 0
//    }

}
