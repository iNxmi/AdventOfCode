package com.memphis.aoc.command

import com.memphis.aoc.extension.print

object CommandTest : Command("test") {

    override fun run() {
        val solutions = getSolutions()
        val results = solutions.flatMap { solution -> solution.getTests().map { solution.id to it } }
        results.print()
    }

}