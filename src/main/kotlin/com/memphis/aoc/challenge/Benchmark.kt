package com.memphis.aoc.challenge

import kotlin.time.Duration

data class Benchmark(
    val p50: Duration,
    val p95: Duration,
    val p99: Duration,
    val sink: Long
)