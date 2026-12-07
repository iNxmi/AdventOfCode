package com.memphis.aoc.solution.y2016.c03

import com.memphis.aoc.challenge.Challenge.CHALLENGE_03
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016

abstract class Y2016C03(part: Part) : Solution<List<Int>>(YEAR_2016, CHALLENGE_03, part) {

    override fun getProcessedInput(raw: String) = raw.lines().flatMap { line ->
        val regex = ("\\d+").toRegex()
        regex.findAll(line).map { it.groupValues[0].toInt() }.toList()
    }

    fun condition(x: Int, y: Int, z: Int): Boolean {
        val a = x + y > z
        val b = y + z > x
        val c = x + z > y

        return a && b && c
    }

}
