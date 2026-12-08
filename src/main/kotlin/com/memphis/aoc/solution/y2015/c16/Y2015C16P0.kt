package com.memphis.aoc.solution.y2015.c16

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C16P0 : Y2015C16() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: Set<Aunt>): Any {
        val aunts = input.asSequence()
            .filter { it.children == null || it.children == 3 }
            .filter { it.cats == null || it.cats == 7 }
            .filter { it.samoyeds == null || it.samoyeds == 2 }
            .filter { it.pomeranians == null || it.pomeranians == 3 }
            .filter { it.akitas == null || it.akitas == 0 }
            .filter { it.vizslas == null || it.vizslas == 0 }
            .filter { it.goldfish == null || it.goldfish == 5 }
            .filter { it.trees == null || it.trees == 3 }
            .filter { it.cars == null || it.cars == 2 }
            .filter { it.perfumes == null || it.perfumes == 1 }
            .toList()

        if (aunts.size > 1)
            throw IllegalStateException("Error (A): More than 1 aunt Sue found -> $aunts")

        return aunts.first().id
    }

}
