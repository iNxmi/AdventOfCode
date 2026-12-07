package com.memphis.aoc.solution.y2015.c15

import com.memphis.aoc.challenge.Challenge.CHALLENGE_15
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

/*
    STARS AND BARS
    TODO i am not very satisfied with the current solution so i want to rewrite it more universally
 */

abstract class Y2015C15(part: Part) : Solution<Set<Y2015C15.Ingredient>>(YEAR_2015, CHALLENGE_15, part) {

    data class Recipe(val ingredients: Map<Ingredient, Int>) {
        fun score(): Int {
            val capacity = ingredients.entries
                .sumOf { (key, value) -> key.capacity * value }
                .coerceAtLeast(0)
            val durability = ingredients.entries
                .sumOf { (key, value) -> key.durability * value }
                .coerceAtLeast(0)
            val flavor = ingredients.entries
                .sumOf { (key, value) -> key.flavor * value }
                .coerceAtLeast(0)
            val texture = ingredients.entries
                .sumOf { (key, value) -> key.texture * value }
                .coerceAtLeast(0)

            return capacity * durability * flavor * texture
        }

        fun calories() = ingredients.entries.sumOf { (key, value) -> key.calories * value }
    }

    data class Ingredient(
        val name: String,
        val capacity: Int,
        val durability: Int,
        val flavor: Int,
        val texture: Int,
        val calories: Int
    )

    override fun getProcessedInput(raw: String): Set<Ingredient> {
        val regex = Regex("(capacity|durability|flavor|texture|calories|\\h)")
        val string = raw
            .replace(":", ",")
            .replace(regex, "")

        return string.lines().map { line ->
            val split = line.split(",")

            val name = split[0]
            val capacity = split[1].toInt()
            val durability = split[2].toInt()
            val flavor = split[3].toInt()
            val texture = split[4].toInt()
            val calories = split[5].toInt()

            Ingredient(name, capacity, durability, flavor, texture, calories)
        }.toSet()
    }

}
