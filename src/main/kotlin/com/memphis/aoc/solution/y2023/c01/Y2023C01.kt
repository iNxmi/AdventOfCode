package com.memphis.aoc.solution.y2023.c01

import com.memphis.aoc.challenge.Challenge.CHALLENGE_01
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2023

abstract class Y2023C01 : Solution<List<String>>() {

    override val year = YEAR_2023
    override val challenge = CHALLENGE_01

    override fun getProcessedInput(raw: String) = raw.lines()

}
