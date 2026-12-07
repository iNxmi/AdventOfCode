package com.memphis.aoc.solution.y2015.c21

import com.memphis.aoc.challenge.Challenge.CHALLENGE_21
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import com.memphis.aoc.extension.combinations
import kotlin.math.max

abstract class Y2015C21(part: Part) : Solution<Y2015C21.Entity>(YEAR_2015, CHALLENGE_21, part) {

    data class Entity(var health: Int, val damage: Int, val armor: Int) {
        constructor(entity: Entity) : this(entity.health, entity.damage, entity.armor)
    }

    protected interface Item {
        val cost: Int
        val damage: Int
        val armor: Int
    }

    private enum class Weapon(override val cost: Int, override val damage: Int, override val armor: Int) : Item {
        DAGGER(8, 4, 0),
        SHORTSWORD(10, 5, 0),
        WARHAMMER(25, 6, 0),
        LONGSWORD(40, 7, 0),
        GREATAXE(74, 8, 0)
    }

    private enum class Armor(override val cost: Int, override val damage: Int, override val armor: Int) : Item {
        LEATHER(13, 0, 1),
        CHAINMAIL(31, 0, 2),
        SPLINTMAIL(53, 0, 3),
        BANDEDMAIL(75, 0, 4),
        PLATEMAIL(102, 0, 5)
    }

    private enum class Ring(override val cost: Int, override val damage: Int, override val armor: Int) : Item {
        DAMAGE_1(25, 1, 0),
        DAMAGE_2(50, 2, 0),
        DAMAGE_3(100, 3, 0),
        DEFENSE_1(20, 0, 1),
        DEFENSE_2(40, 0, 2),
        DEFENSE_3(80, 0, 3)
    }

    protected fun getCombinations(): Set<Set<Item>> {
        val items = mutableSetOf<Item>().apply {
            addAll(Weapon.entries.toTypedArray())
            addAll(Armor.entries.toTypedArray())
            addAll(Ring.entries.toTypedArray())
        }

        return items.combinations().filter { combination ->
            combination.count { item -> item is Weapon } == 1 &&
                    combination.count { item -> item is Armor } in 0..1 &&
                    combination.count { item -> item is Ring } in 0..2
        }.map { it.toSet() }.toSet()
    }

    //returns true if player wins
    protected fun simulate(player: Entity, boss: Entity): Boolean {
        var turn = true
        while (boss.health > 0 && player.health > 0) {
            val attacker: Entity = if (turn) player else boss
            val defender: Entity = if (turn) boss else player

            defender.health -= max(attacker.damage - defender.armor, 1)

            turn = !turn
        }

        return player.health > 0
    }

    override fun getProcessedInput(raw: String): Entity {
        val values = Regex("\\d+").findAll(raw).toList()
        val attributes = values.map { it.value.toInt() }
        return Entity(attributes[0], attributes[1], attributes[2])
    }

}
