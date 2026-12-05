package com.memphis.aoc.task.solution.y2015

import com.memphis.aoc.task.Part
import com.memphis.aoc.task.Task

/*
    STARS AND BARS
    TODO i am not very satisfied with the current solution so i want to rewrite it more universally
 */

object Y2015C15 : Task<Set<Y2015C15.Ingredient>>(2015, 15) {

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

    override fun getPartA() = object : Part<Set<Ingredient>>(
        this, Suffix.A,
        bonus = 5.0,
        comment = "Needs Improvement (Stars and Bars)"
    ) {
        override fun solve(input: Set<Ingredient>): Int {
            var recipe = Recipe(mapOf())

            for (x in 0..100)
                for (y in 0..100 - x)
                    for (z in 0..100 - x - y) {
                        val w = 100 - x - y - z

                        val map = mutableMapOf<Ingredient, Int>()
                        map[input.elementAt(0)] = x
                        map[input.elementAt(1)] = y
                        map[input.elementAt(2)] = z
                        map[input.elementAt(3)] = w

                        val current = Recipe(map)

                        if (current.score() > recipe.score())
                            recipe = current
                    }

            return recipe.score()
        }

        override fun test(input: Set<Ingredient>): Int {
            var recipe = Recipe(mapOf())

            for (x in 0..100) {
                val y = 100 - x

                val map = mutableMapOf<Ingredient, Int>()
                map[input.elementAt(0)] = x
                map[input.elementAt(1)] = y

                val current = Recipe(map)

                if (current.score() > recipe.score())
                    recipe = current
            }

            return recipe.score()
        }
    }

    override fun getPartB() = object : Part<Set<Ingredient>>(
        this, Suffix.B,
        bonus = 10.0,
        comment = "Needs Improvement (Stars and Bars)"
    ) {
        override fun solve(input: Set<Ingredient>): Int {
            var recipe = Recipe(mapOf())

            for (x in 0..100)
                for (y in 0..100 - x)
                    for (z in 0..100 - x - y) {
                        val w = 100 - x - y - z

                        val map = mutableMapOf<Ingredient, Int>()
                        map[input.elementAt(0)] = x
                        map[input.elementAt(1)] = y
                        map[input.elementAt(2)] = z
                        map[input.elementAt(3)] = w

                        val current = Recipe(map)

                        if (current.calories() == 500 && current.score() > recipe.score())
                            recipe = current
                    }

            return recipe.score()
        }

        override fun test(input: Set<Ingredient>): Int {
            var recipe = Recipe(mapOf())

            for (x in 0..100) {
                val y = 100 - x

                val map = mutableMapOf<Ingredient, Int>()
                map[input.elementAt(0)] = x
                map[input.elementAt(1)] = y

                val current = Recipe(map)

                if (current.calories() == 500 && current.score() > recipe.score())
                    recipe = current
            }

            return recipe.score()
        }
    }

}