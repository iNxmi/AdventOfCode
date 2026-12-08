package com.memphis.aoc.solution.y2016.c05

import com.memphis.aoc.challenge.Part.PART_1
import java.security.MessageDigest

object Y2016C05P1 : Y2016C05() {

    override val part = PART_1
    override val bonus = 10.0

    override fun getSolution(input: String): Any {
        val password = mutableMapOf<Int, String>()
        var i = 0
        while (password.size < 8) {
            val bytes = ("$input${i++}").toByteArray()
            val hash = MessageDigest.getInstance("MD5").digest(bytes).toHexString()

            if (hash.startsWith("00000")) {
                val position = hash.elementAt(5)
                if (!("01234567").toCharArray().contains(position))
                    continue

                if (password.containsKey(position.digitToInt()))
                    continue

                val char = hash.elementAt(6).toString()
                password[position.digitToInt()] = char
            }
        }

        return password.toSortedMap().map { it.value }.joinToString("")
    }

}
