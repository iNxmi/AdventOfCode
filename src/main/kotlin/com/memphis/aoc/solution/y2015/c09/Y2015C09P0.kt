package com.memphis.aoc.solution.y2015.c09

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C09P0 : Y2015C09() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Input): Any {
        val distances = distances(input)
        val result = distances.toSortedMap().firstEntry()
        return result.key
    }

}
