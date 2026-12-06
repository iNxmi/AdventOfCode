package com.memphis.aoc

import com.memphis.aoc.challenge.Remote
import com.memphis.aoc.extension.runBenchmark
import com.memphis.aoc.solution.y2026.Y2026C04
import com.memphis.aoc.solution.y2026.Y2026C05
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
        val challenge = Y2026C04

        val raw = Remote.getInput(challenge)
        val input = challenge.getProcessedInput(raw)

        val benchmark = runBenchmark {
            challenge.getSolutionA(input)
        }

        log.debug{benchmark}

//        val table = getResultTable(results)
//        table.toString().trim().lines().forEach {
//            log.info{it}
//        }
    }
}


fun main() {
    Main.run()
}