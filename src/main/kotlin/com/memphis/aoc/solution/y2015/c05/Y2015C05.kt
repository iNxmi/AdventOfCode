package com.memphis.aoc.solution.y2015.c05

import com.memphis.aoc.challenge.Challenge.CHALLENGE_05
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C05(part: Part) : Solution<List<String>>(YEAR_2015, CHALLENGE_05, part) {

    override fun getProcessedInput(raw: String) = raw.lines()

}
