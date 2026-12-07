package com.memphis.aoc.solution.y2015.c22

import com.memphis.aoc.challenge.Challenge.CHALLENGE_22
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015

abstract class Y2015C22(part: Part) : Solution<Y2015C22.Entity>(YEAR_2015, CHALLENGE_22, part) {

    data class Entity(var health: Int, val damage: Int) {
        constructor(entity: Entity) : this(entity.health, entity.damage)
    }

    enum class Spell(
        val cost: Int,
        val duration: Int,
        val damage: Int,
        val armor: Int,
        val health: Int,
        val mana: Int
    ) {
        MAGIC_MISSILE(53, 0, 4, 0, 0, 0),
        DRAIN(73, 0, 2, 0, 2, 0),
        SHIELD(113, 6, 0, 7, 0, 0),
        POISON(173, 6, 3, 0, 0, 0),
        RECHARGE(229, 5, 0, 0, 0, 101);
    }

    data class State(
        val player: Entity,
        val boss: Entity,
        val spells: List<Spell>,
        val durations: Map<Spell, Int>
    ) {
        constructor(state: State) : this(
            Entity(state.player),
            Entity(state.boss),
            state.spells.toList(),
            state.durations.toMap()
        )
    }

//    private fun getSimulations(states: List<State>): List<State> {
//        for (spell in Spell.entries) {
//            val state = State(start)
//        }
//    }

    override fun getProcessedInput(raw: String): Entity {
        val values = Regex("\\d+").findAll(raw).toList()
        val attributes = values.map { it.value.toInt() }
        return Entity(attributes[0], attributes[1])
    }

}
