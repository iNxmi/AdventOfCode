package com.memphis.aoc.solution.y2024.c04

import com.memphis.aoc.challenge.Challenge.CHALLENGE_04
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2024

abstract class Y2024C04 : Solution<List<CharArray>>() {

    override val year = YEAR_2024
    override val challenge = CHALLENGE_04

    override fun getProcessedInput(raw: String) = raw.lines().map { it.toCharArray() }.toList()

    protected fun findString(
        string: String,
        position: Pair<Int, Int>,
        direction: Pair<Int, Int>,
        list: List<CharArray>
    ): Boolean {
        for (i in string.indices) {

            val x = position.first + i * direction.first
            val y = position.second + i * direction.second

            if (y < 0 || y >= list.size)
                return false

            if (x < 0 || x >= list[y].size)
                return false

            if (list[y][x] != string[i])
                return false
        }

        return true
    }

}
