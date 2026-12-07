package com.memphis.aoc.solution.y2016.c09

import com.memphis.aoc.challenge.Challenge.CHALLENGE_09
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016

abstract class Y2016C09(part: Part) : Solution<String>(YEAR_2016, CHALLENGE_09, part) {

    override fun getProcessedInput(raw: String) = raw.replace(Regex("\\s"), "")

}
