package com.memphis.aoc.challenge

import kotlin.time.Duration

data class Verification(
    val expected: Any,
    val value: Any?,
    val duration: Duration
)
