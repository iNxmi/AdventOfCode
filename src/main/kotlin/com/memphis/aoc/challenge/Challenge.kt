package com.memphis.aoc.challenge

import io.github.oshai.kotlinlogging.KLogger
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlin.time.TimedValue
import kotlin.time.measureTimedValue

abstract class Challenge<InputClass : Any>(
    val year: Int,
    val challenge: Int,
    val id: String = ("%04d_%02d").format(year, challenge)
) {

    protected val log = KotlinLogging.logger(id)

    abstract fun getProcessedInput(raw: String): InputClass

    private val logA = KotlinLogging.logger("${id}_A")
    fun getSolutionA(input: InputClass) =  getSolutionA(logA, input)
    protected abstract fun getSolutionA(log: KLogger, input: InputClass): Any?

    private val logB = KotlinLogging.logger("${id}_B")
    fun getSolutionB(input: InputClass) =  getSolutionB(logB, input)
    protected abstract fun getSolutionB(log: KLogger, input: InputClass): Any?

}