package com.nami.aoc.task.solution.y26

import com.nami.aoc.print
import com.nami.aoc.task.Part
import com.nami.aoc.task.Task
import com.nami.aoc.task.solution.exception.AOCException

class Y2026D02 : Task<List<Y2026D02.Waypoint>>(2026, 2) {

    enum class Waypoint(val value: Int) {
        RED(0),
        ORANGE(1),
        YELLOW(2),
        GREEN(3),
        BLUE(4),
        VIOLET(5)
    }

    override fun getProcessedInput(raw: String) = raw.map { character -> when(character) {
        'r' -> Waypoint.RED
        'o' -> Waypoint.ORANGE
        'y' -> Waypoint.YELLOW
        'g' -> Waypoint.GREEN
        'b' -> Waypoint.BLUE
        'v' -> Waypoint.VIOLET
        else -> throw AOCException(log, "Invalid character $character")
    } }

    private fun getDistance(instructions: List<Waypoint>): Int {
        var position = Waypoint.RED
        var result = 0

        for (color in instructions) {
            var distance = color.value - position.value
            if(distance <= 0)
                distance += 6

            result += distance

            position = color
        }

        return result
    }

    override fun getPartA() = object : Part.A<List<Waypoint>>(task = this) {
        override fun solve(input: List<Waypoint>) = getDistance(input)
    }

    override fun getPartB() = object : Part.B<List<Waypoint>>(task = this) {
        override fun solve(input: List<Waypoint>) : Int {
            val sorted = input.sortedWith (compareByDescending<Waypoint> {it == Waypoint.RED}.thenByDescending{it.value})
            return getDistance(sorted)
        }
    }

}

//fun main() = Y2026D02().getTestVerifications().print()
//fun main() = Y2026D02().getResults().print()
//fun main() = Y2026D02().getVerifications().print()