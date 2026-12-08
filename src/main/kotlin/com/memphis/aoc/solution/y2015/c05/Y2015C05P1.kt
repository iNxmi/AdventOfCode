package com.memphis.aoc.solution.y2015.c05

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C05P1 : Y2015C05() {

    override val part = PART_1
    override val bonus = 10.0

        private fun containsTwoLetterPair(string: String): Boolean {
        for (x in 1..<string.length) {
            val x0 = x - 1
            val sequenceA = string.subSequence(x0..x)

            for (y in 1..<string.length) {
                val y0 = y - 1
                if (y0 == x0 || y0 == x || y == x0 || y == x)
                    continue

                val sequenceB = string.subSequence(y0..y)
                if (sequenceA == sequenceB)
                    return true
            }
        }

        return false
    }

    private fun containsLetterTwiceWithSpace(string: String): Boolean {
        for (x in 0..<string.length - 2) {
            val letterA = string[x]
            val letterB = string[x + 2]
            if (letterA == letterB)
                return true
        }

        return false
    }

    override fun getSolution(input: List<String>) =
        input.count { containsTwoLetterPair(it) && containsLetterTwiceWithSpace(it) }

}
