package com.memphis.aoc.solution.y2015.c15

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C15P1 : Y2015C15() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Set<Ingredient>): Int {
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

}
