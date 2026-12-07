package com.memphis.aoc.challenge

import io.github.oshai.kotlinlogging.KotlinLogging

abstract class Solution<InputClass: Any>(
    val year: Year,
    val challenge: Challenge,
    val part: Part
) {

    val id: String = ("%04d_%02d_%01d").format(year.value, challenge.value, part.value)
    protected val log = KotlinLogging.logger(id)

    abstract fun getProcessedInput(raw: String): InputClass

    abstract fun getSolution(input: InputClass): Any?

}