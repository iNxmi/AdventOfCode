package com.memphis.aoc.solution.y2015.c13

import com.memphis.aoc.challenge.Challenge.CHALLENGE_13
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C13(part: Part) : Solution<Y2015C13.Input>(YEAR_2015, CHALLENGE_13, part) {

    data class Input(
        val people: Set<String>,
        val rules: Map<Pair<String, String>, Int>
    )

    override fun getProcessedInput(raw: String): Input {
        val string = raw
            .replace("gain", "")
            .replace("lose", "-")
            .replace("would", ",")
            .replace("happiness units by sitting next to", ",")
            .replace(".", "")
            .replace(" ", "")

        val people = mutableSetOf<String>()
        val rules = mutableMapOf<Pair<String, String>, Int>()
        string.lines().forEach { line ->
            val split = line.split(",")
            val personA = split[0]
            val personB = split[2]
            val happiness = split[1].toInt()

            people.add(personA)
            people.add(personB)

            rules[Pair(personA, personB)] = happiness
        }

        return Input(people, rules)
    }

}
