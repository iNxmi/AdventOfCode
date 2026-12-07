package com.memphis.aoc.solution.y2016.c07

import com.memphis.aoc.challenge.Challenge.CHALLENGE_07
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016

abstract class Y2016C07(part: Part) : Solution<List<Y2016C07.IPv7>>(YEAR_2016, CHALLENGE_07, part) {

    data class IPv7(val supernet: List<String>, val hypernet: List<String>) {

        private val abba = Regex("(.)(?!\\1)(.)\\2\\1")
        private fun isABBA(string: String) = abba.containsMatchIn(string)
        fun canTLS() = supernet.any { isABBA(it) } && !hypernet.any { isABBA(it) }

        private val aba = Regex("(.)(?!\\1)(.)\\1")
        private fun isABA(string: String) = aba.containsMatchIn(string)
        private fun isBAB(string: String, charB: Char, charA: Char) =
            Regex("$charB$charA$charB").containsMatchIn(string)

        fun canSSL(): Boolean {
            val allABA = mutableSetOf<String>()
            supernet.forEach { supernet ->
                for (i in 0 until supernet.length - (3 - 1)) {
                    val substring = supernet.substring(i, i + 3)
                    if (isABA(substring))
                        allABA.add(substring)
                }
            }

            if (allABA.isEmpty())
                return false

            hypernet.forEach { hypernet ->
                allABA.forEach { aba ->
                    if (isBAB(hypernet, aba[1], aba[0]))
                        return true
                }
            }

            return false
        }

    }

    override fun getProcessedInput(raw: String) = raw.lines().map { line ->
        val split = Regex("[\\[\\]]").split(line)
        val supernet = split.filterIndexed { index, _ -> index % 2 == 0 }
        val hypernet = split.filterIndexed { index, _ -> index % 2 == 1 }

        IPv7(supernet, hypernet)
    }

}
