package com.memphis.aoc.command

import com.memphis.aoc.extension.print

object CommandVerify : Command("verify") {

    override fun run() {
        val solutions = getSolutions()
        val results = solutions.map { it.id to it.getVerification() }
        results.print()
    }

}