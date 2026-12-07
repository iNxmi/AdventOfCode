package com.memphis.aoc

import com.memphis.aoc.challenge.Remote
import com.memphis.aoc.solution.y2016.c01.Y2016C01P1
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

        log.debug {solution.getTests()}
        log.debug {solution.getResult()}
        log.debug {solution.getVerification()}
        log.debug {solution.getBenchmark()}
    }
}


fun main() {
    Main.run()
}