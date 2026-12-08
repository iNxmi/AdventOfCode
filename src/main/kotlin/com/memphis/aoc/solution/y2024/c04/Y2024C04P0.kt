package com.memphis.aoc.solution.y2024.c04

import com.memphis.aoc.challenge.Part.PART_0

object Y2024C04P0 : Y2024C04() {

    override val part = PART_0
    override val bonus = 3.0

    override fun getSolution(input: List<CharArray>): Any {
        var count = 0
        for (y in input.indices)
            for (x in input[y].indices)
                for (yDirection in -1..1)
                    for (xDirection in -1..1) {
                        if (xDirection == 0 && yDirection == 0)
                            continue

                        if (findString("XMAS", Pair(x, y), Pair(xDirection, yDirection), input))
                            count++
                    }

        return count
    }

}
