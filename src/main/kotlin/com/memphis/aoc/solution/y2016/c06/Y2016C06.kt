package com.memphis.aoc.solution.y2016.c06

import com.memphis.aoc.challenge.Challenge.CHALLENGE_06
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016

abstract class Y2016C06 : Solution<List<String>>() {

    override val year = YEAR_2016
    override val challenge = CHALLENGE_06

    override fun getProcessedInput(raw: String) = raw.lines()

}
