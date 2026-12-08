package com.memphis.aoc.solution.y2015.c05

import com.memphis.aoc.challenge.Part.PART_0

object Y2015C05P0 : Y2015C05() {

    override val part = PART_0
    override val bonus = 5.0

    private val vowels = setOf('a', 'e', 'i', 'o', 'u')
    private fun containsThreeVowels(string: String) = vowels.sumOf { vowel -> string.count { it == vowel } } >= 3

    private val alphabet = ("abcdefghijklmnopqrstuvwxyz").toCharArray()
    private fun containsOneLetterTwice(string: String) = alphabet.any { string.contains("$it$it") }

    private val specifics = setOf("ab", "cd", "pq", "xy")
    private fun containsSpecifics(string: String) = specifics.any { string.contains(it) }

    override fun getSolution(input: List<String>) =
        input.count { containsThreeVowels(it) && containsOneLetterTwice(it) && !containsSpecifics(it) }

}
