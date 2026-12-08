package com.memphis.aoc.solution.y2015.c08

import com.memphis.aoc.challenge.Challenge.CHALLENGE_08
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C08 : Solution<List<String>>() {

    override val year = YEAR_2015
    override val challenge = CHALLENGE_08

    override fun getProcessedInput(raw: String): List<String> = raw.lines()

}
