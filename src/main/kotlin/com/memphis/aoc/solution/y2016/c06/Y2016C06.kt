package com.memphis.aoc.solution.y2016.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016

abstract class Y2016C06(part: Part) : Solution<List<String>>(YEAR_2016, CHALLENGE_06, part) {

    override fun getProcessedInput(raw: String) = raw.lines()

}
