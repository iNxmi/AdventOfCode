package com.memphis.aoc.solution.y2015.c16

import com.memphis.aoc.challenge.Challenge.CHALLENGE_16
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C16(part: Part) : Solution<Set<Y2015C16.Aunt>>(YEAR_2015, CHALLENGE_16, part) {

    data class Aunt(
        val id: Int,

        val children: Int?,
        val cats: Int?,
        val samoyeds: Int?,
        val pomeranians: Int?,
        val akitas: Int?,
        val vizslas: Int?,
        val goldfish: Int?,
        val trees: Int?,
        val cars: Int?,
        val perfumes: Int?
    )

    override fun getProcessedInput(raw: String): Set<Aunt> {
        val string = raw
            .replace(("Sue \\d*:").toRegex(), "")
            .replace(" ", "")

        val set = mutableSetOf<Aunt>()
        string.lines().forEachIndexed { index, line ->
            val split = line.split(",")

            var children: Int? = null
            var cats: Int? = null
            var samoyeds: Int? = null
            var pomeranians: Int? = null
            var akitas: Int? = null
            var vizslas: Int? = null
            var goldfish: Int? = null
            var trees: Int? = null
            var cars: Int? = null
            var perfumes: Int? = null

            split.forEach { part ->
                val split2 = part.split(":")
                val data = split2[1].toInt()
                when (split2[0]) {
                    "children" -> children = data
                    "cats" -> cats = data
                    "samoyeds" -> samoyeds = data
                    "pomeranians" -> pomeranians = data
                    "akitas" -> akitas = data
                    "vizslas" -> vizslas = data
                    "goldfish" -> goldfish = data
                    "trees" -> trees = data
                    "cars" -> cars = data
                    "perfumes" -> perfumes = data
                }
            }

            set.add(
                Aunt(
                    index + 1, children, cats, samoyeds, pomeranians, akitas, vizslas, goldfish, trees, cars, perfumes
                )
            )
        }

        return set
    }

}
