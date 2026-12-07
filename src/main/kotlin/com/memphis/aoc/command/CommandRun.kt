package com.memphis.aoc.command

import com.memphis.aoc.extension.print

object CommandRun : Command("run") {

    override fun run() {
        val solutions = getSolutions()
        val results = solutions.map { it.id to it.getResult() }
        results.print()
    }

}