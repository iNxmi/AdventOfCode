package com.memphis.aoc.solution.y2025.c03

import com.memphis.aoc.challenge.Challenge.CHALLENGE_03
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2025

abstract class Y2025C03(part: Part) : Solution<Y2025C03.BankArray>(YEAR_2025, CHALLENGE_03, part) {

    data class BankArray(
        val banks: List<Bank>
    )

    data class Bank(
        val batteries: List<Int>
    )

    override fun getProcessedInput(raw: String) = BankArray(
        raw.lines().map { line ->
            Bank(line.map { char -> char.digitToInt() })
        }
    )

    fun getJoltage(array: BankArray, digits: Int): Long {
        var sum = 0L
        for (bank in array.banks) {
            val batteries = bank.batteries
            val selected = mutableListOf<Int>()

            var cursor = 0
            for (digit in 0..<digits) {

                var batteryIndex = cursor
                var battery = batteries[batteryIndex]
                for (index in (cursor + 1)..(batteries.size - digits + digit)) {
                    val current = batteries[index]
                    if (current > battery) {
                        battery = current
                        batteryIndex = index
                    }
                }

                selected.add(battery)
                cursor = batteryIndex + 1
            }

            sum += selected.joinToString("").toLong()
        }

        return sum
    }

}
