package com.memphis.aoc.solution.y2015.c05

import com.memphis.aoc.challenge.Challenge.CHALLENGE_05
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C05 : Solution<List<String>>() {

    override val year = YEAR_2015
    override val challenge = CHALLENGE_05

    override fun getProcessedInput(raw: String) = raw.lines()

}
