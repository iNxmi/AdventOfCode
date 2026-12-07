package com.memphis.aoc

import com.memphis.aoc.challenge.Remote
import com.memphis.aoc.solution.y2015.c01.Y2015C01P0
import com.memphis.aoc.solution.y2015.c01.Y2015C01P1
import com.memphis.aoc.solution.y2016.c01.Y2016C01P1
import com.memphis.aoc.solution.y2026.c06.Y2026C06P0
import io.github.oshai.kotlinlogging.KotlinLogging

object Main {
    private val log = KotlinLogging.logger(this.javaClass.name)

    /*
        @JvmName("printVerifications")
        fun Set<Verification>.print() {
            val table = Table.Builder()
                .withAlignment(Table.ALIGN_RIGHT)
                .addRow("#", "ID", "Status", "Expected", "Actual", "Time")

            this.forEachIndexed { index, verification ->
                val result = verification.result
                table.addRow(
                    index,
                    "${result.part.task.year}_${result.part.task.challenge}_${result.part.suffix}",
                    verification.status,
                    verification.expected,
                    result.value,
                    result.duration
                )
            }

            println(table.build())
        }
    */

//    fun getResultTable(results: Map<String, TimedValue<Any>>): Table {
//        val builder = Table.Builder()
//            .withAlignment(Table.ALIGN_RIGHT)
//            .addRow("#", "ID", "Result", "Time")
//
//        results.entries.forEachIndexed { index, (key, result) ->
//            builder.addRow(index, key, result.value, result.duration)
//        }
//
//        return builder.build()
//    }

    fun run() {
        val solution = Y2016C01P1
        val raw = Remote.getInput(solution.year.value, solution.challenge.value)
//        val raw = """
//            7-8
//            6-9,8
//            1-4,6
//            5-7,6,2
//            9-2,4
//            3-1
//            8-3
//        """.trimIndent()
        val input = solution.getProcessedInput(raw)
        val result = solution.getSolution(input)
        log.info{ result }

//        val raw = Remote.getInput(challenge)
//        val input = challenge.getProcessedInput(raw)
//
//        val benchmark = runBenchmark {
//            challenge.getSolutionA(input)
//        }
//
//        log.debug{benchmark}

//        val table = getResultTable(results)
//        table.toString().trim().lines().forEach {
//            log.info{it}
//        }
    }
}


fun main() {
    Main.run()
}