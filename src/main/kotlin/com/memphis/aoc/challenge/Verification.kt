package com.memphis.aoc.challenge

import kotlin.time.Duration

data class Verification(
    val expected: Any?,
    val value: Any?,
    val duration: Duration
) {

    val status = if(expected == null ) {
        Status.UNSOLVED
    } else if (value.toString() != expected.toString()) {
        Status.FAILED
    } else {
        Status.SOLVED
    }

}
