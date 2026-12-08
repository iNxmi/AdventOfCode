package com.memphis.aoc.solution.y2015.c21

import com.memphis.aoc.challenge.Part.PART_1

object Y2015C21P1 : Y2015C21() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: Entity): Any {
        val combinations = getCombinations()
        val simulations = combinations.filter { combination ->
            val damage = combination.sumOf { item -> item.damage }
            val armor = combination.sumOf { item -> item.armor }
            val player = Entity(100, damage, armor)
            val boss = Entity(input)

            !simulate(player, boss)
        }

        val expensive = simulations.maxBy { combination -> combination.sumOf { item -> item.cost } }
        return expensive.sumOf { item -> item.cost }
    }

}
