package com.memphis.aoc.solution.y2015.c04

import com.memphis.aoc.challenge.Challenge.CHALLENGE_04
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import java.security.MessageDigest

abstract class Y2015C04(part: Part) : Solution<String>(YEAR_2015, CHALLENGE_04, part) {

    override fun getProcessedInput(raw: String) = raw

    private fun md5(input: String): String {
        val md = MessageDigest.getInstance("MD5")
        val digest = md.digest(input.toByteArray())
        return digest.toHexString()
    }

    protected fun crack(secret: String, prefix: String): Int {
        var index = 0
        while (true) {
            val string = "$secret$index"
            val hash = md5(string)

            if (hash.startsWith(prefix))
                break

            index++
        }

        return index
    }

}
