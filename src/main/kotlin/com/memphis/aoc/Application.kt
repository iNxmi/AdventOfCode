package com.memphis.aoc

import com.github.ajalt.clikt.core.NoOpCliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands
import com.memphis.aoc.command.CommandBenchmark
import com.memphis.aoc.command.CommandExport
import com.memphis.aoc.command.CommandRun
import com.memphis.aoc.command.CommandTest
import com.memphis.aoc.command.CommandVerify
import com.memphis.aoc.solution.y2026.c05.Y2026C05P1
import io.github.oshai.kotlinlogging.KotlinLogging

object Main {
    private val log = KotlinLogging.logger(this.javaClass.name)

    fun run() {
//        val solutions = setOf(
//            Y2026C01P0,
//            Y2026C01P1,
//            Y2026C02P0,
//            Y2026C02P1,
//            Y2026C03P0,
//            Y2026C03P1,
//            Y2026C04P0,
//            Y2026C05P1
//        )
//
//        val verifications = buildSet{
//            solutions.forEach { solution ->
//                addAll(solution.getTests().map { Pair(solution.id, it) })
//            }
//        }
//
//        verifications.print(log)

        val solution = Y2026C05P1
        val raw = ("""
            [*6] [1->9] [9] [3] [0->4] [oct] [bksp] [/3] [*5]
        """).trimIndent()
//        val result = solution.getResult(raw)
//        val result = solution.getTests()
        val result = solution.getBenchmark(raw)
        log.info{result}
    }
}

object Application: NoOpCliktCommand()

fun main(arguments: Array<String>)  = Application.subcommands(
    CommandRun,
    CommandBenchmark,
    CommandVerify,
    CommandTest,
    CommandExport
).main(arguments)