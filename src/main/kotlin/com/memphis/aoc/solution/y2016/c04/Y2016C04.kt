package com.memphis.aoc.solution.y2016.c04

import com.memphis.aoc.challenge.Challenge.CHALLENGE_04
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2016

abstract class Y2016C04(part: Part) : Solution<List<Y2016C04.Room>>(YEAR_2016, CHALLENGE_04, part) {

    data class Room(val name: String, val id: Int, val checksum: String) {

        private fun checksum(): String {
            val sanitized = Regex("\\w*").findAll(name).map { it.groupValues[0] }.toList().joinToString("")
            val chars = sanitized.toCharArray()
            val count = chars.toSet().map { char -> Pair(char, chars.count { it == char }) }
            val sorted = count.sortedWith(compareByDescending<Pair<Char, Int>> { it.second }.thenBy { it.first })
            val checksum = sorted.subList(0, 5).joinToString("") { it.first.toString() }
            return checksum
        }

        fun isValid() = checksum() == checksum

        private val BASE = ('a').code
        private val ALPHABET_SIZE = 26
        private fun decrypt(): String {
            val shifted = name
                .replace("-", " ")
                .toCharArray()
                .joinToString("") { char ->
                    if (!char.isLetter())
                        char.toString()

                    val offset = char.code - BASE
                    (BASE + ((id + offset) % ALPHABET_SIZE)).toChar().toString()
                }
            return shifted
        }

        fun getDecrypted() = Room(decrypt(), id, checksum)

    }

    override fun getProcessedInput(raw: String) = raw.lines().map { line ->
        val name = Regex("(.*?)-\\d").find(line)!!.groupValues[1]
        val id = Regex("\\d+").find(line)!!.groupValues[0].toInt()
        val checksum = Regex("\\[(\\w+)\\]").find(line)!!.groupValues[1]
        Room(name, id, checksum)
    }

}
