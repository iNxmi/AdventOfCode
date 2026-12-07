package com.memphis.aoc.solution.y2015.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C08(part: Part) : Solution<List<String>>(YEAR_2015, CHALLENGE_08, part) {

    override fun getProcessedInput(raw: String): List<String> = raw.lines()

}
