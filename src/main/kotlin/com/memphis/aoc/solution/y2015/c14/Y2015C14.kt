package com.memphis.aoc.solution.y2015.c14

import com.memphis.aoc.challenge.Challenge.CHALLENGE_14
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C14(part: Part) : Solution<Set<Y2015C14.Racer>>(YEAR_2015, CHALLENGE_14, part) {

    data class Racer(
        val name: String,
        val speed: Int,
        val timeMove: Int,
        val timeRest: Int
    )

    data class RaceResult(val distance: Int, val points: Int)

    override fun getProcessedInput(raw: String): Set<Racer> {
        val string = raw
            .replace(("\\.*\\,*").toRegex(), "")
            .replace("can fly", ",")
            .replace("km/s for", ",")
            .replace("seconds but then must rest for", ",")
            .replace("seconds", "")
            .replace(" ", "")

        val result = mutableSetOf<Racer>()
        string.lines().forEach { line ->
            val split = line.split(",")

            val name = split[0]
            val speed = split[1].toInt()
            val timeMove = split[2].toInt()
            val timeRest = split[3].toInt()
            val racer = Racer(name, speed, timeMove, timeRest)

            result.add(racer)
        }

        return result
    }

    protected fun race(racers: Set<Racer>, duration: Int): Map<Racer, RaceResult> {
        val distances = HashMap<Racer, Int>()
        val points = mutableMapOf<Racer, Int>()
        racers.forEach {
            distances[it] = 0
            points[it] = 0
        }

        for (time in 0..<duration) {
            for (racer in racers) {
                val sum = racer.timeMove + racer.timeRest
                val current = time % sum
                if (current < racer.timeMove)
                    distances[racer] = distances[racer]!! + racer.speed
            }

            val sorted = distances.entries.sortedByDescending { it.value }
            val distance = sorted.first().value
            distances.filter { it.value == distance }.forEach { points[it.key] = points[it.key]!! + 1 }
        }

        val result = mutableMapOf<Racer, RaceResult>()
        racers.forEach { result[it] = RaceResult(distances[it]!!, points[it]!!) }

        return result
    }

}
