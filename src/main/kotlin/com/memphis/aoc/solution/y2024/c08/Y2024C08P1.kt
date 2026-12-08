package com.memphis.aoc.solution.y2024.c08

import com.memphis.aoc.challenge.Part.PART_1
import org.joml.Vector2i

object Y2024C08P1 : Y2024C08() {

    override val part = PART_1

    private fun getAntinodes(positionA: Vector2i, positionB: Vector2i, worldSize: Vector2i): Set<Vector2i> {
        val direction = Vector2i(positionB).sub(positionA)

        val antinodes = mutableSetOf<Vector2i>()

        var i = 0
        while (true) {
            val antinode = Vector2i(positionA).sub(Vector2i(direction).mul(i))

            if (antinode.x < 0 || antinode.x >= worldSize.x)
                break
            if (antinode.y < 0 || antinode.y >= worldSize.y)
                break

            antinodes.add(antinode)
            i++
        }

        i = 0
        while (true) {
            val antinode = Vector2i(positionA).add(Vector2i(direction).mul(i))

            if (antinode.x < 0 || antinode.x >= worldSize.x)
                break
            if (antinode.y < 0 || antinode.y >= worldSize.y)
                break

            antinodes.add(antinode)
            i++
        }

        antinodes.remove(positionA)
        antinodes.remove(positionB)

        return antinodes
    }

    override fun getSolution(input: Input): Any {
        val antinodes = mutableSetOf<Vector2i>()

        for (key in input.nodes.keys)
            for (p1 in input.nodes[key]!!)
                for (p2 in input.nodes[key]!!)
                    if (p1 != p2)
                        antinodes.addAll(getAntinodes(p1, p2, input.size))

        return antinodes.size
    }

}
