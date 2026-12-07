package com.memphis.aoc.extension

import com.memphis.aoc.challenge.Challenge
import kotlin.time.Duration
import kotlin.time.measureTimedValue

fun <T> runExecution(
    challenge: Challenge<*>
): BenchmarkResult {
    var sink = 0L

    // 1. Warmup (discarded)
    repeat(warmupIterations) {
        sink += block().hashCode().toLong()
    }

    // 2. Measurement
    val durations = ArrayList<Duration>(measureIterations)
    repeat(measureIterations) {
        val (value, duration) = measureTimedValue(block)
        sink += value.hashCode().toLong()
        durations.add(duration)
    }

    // 3. Percentiles
    durations.sort()
    fun percentile(p: Double): Duration {
        val index = ((p / 100.0) * (durations.size - 1)).toInt()
        return durations[index]
    }

    return BenchmarkResult(
        p50 = percentile(50.0),
        p95 = percentile(95.0),
        p99 = percentile(99.0),
        sink = sink
    )
}