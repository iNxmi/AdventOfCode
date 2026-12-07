package com.memphis.aoc.command

import com.memphis.aoc.extension.print

object CommandBenchmark : Command("benchmark") {

    override fun run() {
        val solutions = getSolutions()
        val results = solutions.map { it.id to it.getBenchmark() }
        results.print()
    }

}