package com.memphis.aoc.solution.y2015.c09

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C09P1 : Y2015C09() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Input): Any {
        val distances = distances(input)
        val result = distances.toSortedMap().reversed().firstEntry()
        return result.key
    }

}
