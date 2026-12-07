package com.memphis.aoc.solution.y2015.c20

import com.memphis.aoc.challenge.Challenge.CHALLENGE_20
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C20(part: Part) : Solution<Int>(YEAR_2015, CHALLENGE_20, part) {

    override fun getProcessedInput(raw: String) = raw.toInt()

}
