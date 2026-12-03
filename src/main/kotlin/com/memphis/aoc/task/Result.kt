package com.memphis.aoc.task

import kotlin.time.Duration

data class Result(
    val part: Part<*>,
    val value: Any?,
    val duration: Duration
) {

    fun getVerification(): Verification? {
        val solutions = Remote.getSolutions(part.task.year, part.task.challenge)
        val expected = solutions[part.suffix]
        return Verification(this, expected)
    }

}