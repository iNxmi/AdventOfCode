package com.memphis.aoc.solution.y2015.c20

import com.memphis.aoc.challenge.Challenge.CHALLENGE_20
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C20 : Solution<Int>() {

    override val year = YEAR_2015
    override val challenge = CHALLENGE_20

    override fun getProcessedInput(raw: String) = raw.toInt()

}
