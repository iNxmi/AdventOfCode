package com.memphis.aoc.extension

import com.memphis.aoc.challenge.Benchmark
import io.github.oshai.kotlinlogging.KLogger
import com.memphis.aoc.challenge.Result
import com.memphis.aoc.challenge.Verification
import net.steppschuh.markdowngenerator.table.Table

@JvmName("printResults")
fun Collection<Pair<String, Result>>.print(log: KLogger? = null) {
    val builder = Table.Builder()
        .withAlignment(Table.ALIGN_RIGHT)
        .addRow("#", "ID", "Result", "Time")

    this.forEachIndexed { index, (id, result) ->
        builder.addRow(index, id, result.value, result.duration)
    }

    val string = builder.build().toString()
    if(log != null) {
        string.trim().lineSequence().forEach { line ->
            log.info { line }
        }
    } else {
        print(string)
    }
}

@JvmName("printVerifications")
fun Collection<Pair<String, Verification>>.print(log: KLogger? = null) {
    val builder = Table.Builder()
        .withAlignment(Table.ALIGN_RIGHT)
        .addRow("#", "ID", "Status", "Expected", "Actual", "Time")

    this.forEachIndexed { index, (id, verification) ->
        builder.addRow(index, id, verification.status, verification.expected, verification.value, verification.duration)
    }

    val string = builder.build().toString()
    if(log != null) {
        string.trim().lineSequence().forEach { line ->
            log.info { line }
        }
    } else {
        println(string)
    }
}

fun Collection<Pair<String, Benchmark>>.print(log: KLogger? = null) {
    val builder = Table.Builder()
        .withAlignment(Table.ALIGN_RIGHT)
        .addRow("#", "ID", "P50", "P95", "P99", "Sink")

    this.forEachIndexed { index, (id, benchmark) ->
        builder.addRow(index, id, benchmark.p50, benchmark.p95, benchmark.p99, benchmark.sink)
    }

    val string = builder.build().toString()
    if(log != null) {
        string.trim().lineSequence().forEach { line ->
            log.info { line }
        }
    } else {
        print(string)
    }
}