package com.memphis.aoc.solution.y2025

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger

object Y2025C03 : Challenge<Y2025C03.BankArray>(2025, 3) {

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

    override fun getSolutionA(log: KLogger, input: BankArray) = getJoltage(input, 2)

    override fun getSolutionB(log: KLogger, input: BankArray) = getJoltage(input, 12)

}