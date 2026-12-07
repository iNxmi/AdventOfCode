package com.memphis.aoc.solution.y2026.c02

import com.memphis.aoc.challenge.Challenge.CHALLENGE_02
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2026
import com.memphis.aoc.exception.AOCException

abstract class Y2026C02(part: Part) : Solution<List<Y2026C02.Waypoint>>(YEAR_2026, CHALLENGE_02, part) {

    enum class Waypoint(val value: Int) {
        RED(0),
        ORANGE(1),
        YELLOW(2),
        GREEN(3),
        BLUE(4),
        VIOLET(5)
    }

    override fun getProcessedInput(raw: String) = raw.map { character ->
        when (character) {
            'r' -> Waypoint.RED
            'o' -> Waypoint.ORANGE
            'y' -> Waypoint.YELLOW
            'g' -> Waypoint.GREEN
            'b' -> Waypoint.BLUE
            'v' -> Waypoint.VIOLET
            else -> throw AOCException(log, "Invalid character $character")
        }
    }

    protected fun getDistance(instructions: List<Waypoint>): Int {
        var position = Waypoint.RED
        var result = 0

        for (color in instructions) {
            var distance = color.value - position.value
            if (distance <= 0)
                distance += 6

            result += distance

            position = color
        }

        return result
    }

}
