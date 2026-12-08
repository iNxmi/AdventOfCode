package com.memphis.aoc.solution.y2023.c04

import com.memphis.aoc.challenge.Part.PART_1

object Y2023C04P1 : Y2023C04() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: List<Card>): Any {
        val cards = input.associate { it.id to 1 }.toMutableMap()
        input.forEach { card ->
            val countWinning = card.getMatchingCount()
            val countCards = cards.getOrDefault(card.id, 0)
            for (i in 1..countWinning)
                cards[card.id + i] = cards.getOrDefault(card.id + i, 0) + countCards
        }

        return cards.map { it.value }.sum()
    }

}
