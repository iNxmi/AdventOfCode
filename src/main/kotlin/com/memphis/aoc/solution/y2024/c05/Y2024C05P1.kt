package com.memphis.aoc.solution.y2024.c05

import com.memphis.aoc.challenge.Part.PART_1

object Y2024C05P1 : Y2024C05() {

    override val part = PART_1

    override fun getSolution(input: Input): Any? {
        //        val invalidUpdates = getInvalidUpdates(input)
        //
        //        val reverseRules = mutableMapOf<Int, MutableSet<Int>>()
        //        for (rule in input.rules) {
        //            val key = rule.key
        //            val set = rule.value
        //
        //            for (number in set) {
        //                if (reverseRules[number] == null)
        //                    reverseRules[number] = mutableSetOf()
        //
        //                reverseRules[number]!!.add(key)
        //            }
        //        }
        //
        //        val updates = mutableListOf<List<Int>>()
        //        for (update in invalidUpdates) {
        //            for (m in update) {
        //                val newUpdate = mutableListOf(m)
        //                for (n in update) {
        //                    if (m == n)
        //                        continue
        //
        //                    if (!reverseRules[m]!!.contains(n))
        //                        break
        //
        //                    newUpdate.add(n)
        //                }
        //
        //                if (newUpdate.size == update.size)
        //                    updates.add(newUpdate)
        //            }
        //        }
        //
        //        return getSolution(updates.map { it.toIntArray() })
        return null
    }

}
