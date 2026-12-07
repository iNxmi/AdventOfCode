package com.memphis.aoc.solution.y2023.c01

import com.memphis.aoc.challenge.Challenge.CHALLENGE_01
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2023

abstract class Y2023C01(part: Part) : Solution<List<String>>(YEAR_2023, CHALLENGE_01, part) {

    override fun getProcessedInput(raw: String) = raw.lines()

}
