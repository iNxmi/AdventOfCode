package com.memphis.aoc.solution.y2016.c05

import com.memphis.aoc.challenge.Part.PART_0
import java.security.MessageDigest

object Y2016C05P0 : Y2016C05() {

    override val part = PART_0
    override val bonus = 5.0

    override fun getSolution(input: String): Any {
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

}
