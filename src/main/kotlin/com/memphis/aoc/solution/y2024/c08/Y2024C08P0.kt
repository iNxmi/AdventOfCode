package com.memphis.aoc.solution.y2024.c08

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2024C08P0 : Y2024C08() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Input): Any {
        val antinodes = mutableSetOf<Vector2i>()
        for (key in input.nodes.keys) {
            for (p1 in input.nodes[key]!!)
                for (p2 in input.nodes[key]!!) {
                    if (p1 == p2)
                        continue

                    val direction = Vector2i(p2).sub(p1)

                    val antinode1 = Vector2i(p2).add(direction)
                    if (antinode1.x in 0..<input.size.x && antinode1.y in 0..<input.size.y)
                        antinodes.add(antinode1)

                    val antinode2 = Vector2i(p1).sub(direction)
                    if (antinode2.x in 0..<input.size.x && antinode2.y in 0..<input.size.y)
                        antinodes.add(antinode2)
                }
        }

        return antinodes.size
    }

}
