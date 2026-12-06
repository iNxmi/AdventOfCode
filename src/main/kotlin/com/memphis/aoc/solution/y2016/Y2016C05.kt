package com.memphis.aoc.solution.y2016

import com.memphis.aoc.challenge.Challenge
import io.github.oshai.kotlinlogging.KLogger
import java.security.MessageDigest

object Y2016C05 : Challenge<String>(2016, 5) {

    override fun getProcessedInput(raw: String) = raw

    override fun getSolutionA(log: KLogger, input: String): Any {
        val password = mutableListOf<String>()
        var i = 0
        while (password.size < 8) {
            val bytes = ("$input$i").toByteArray()
            val hash = MessageDigest.getInstance("MD5").digest(bytes).toHexString()

            if (hash.startsWith("00000"))
                password.add(hash.elementAt(5).toString())

            i++
        }

        return password.joinToString("")
    }

    override fun getSolutionB(log: KLogger, input: String): Any {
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
