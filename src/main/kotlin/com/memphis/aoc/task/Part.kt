package com.memphis.aoc.task

import io.github.oshai.kotlinlogging.KotlinLogging
import kotlin.time.measureTimedValue

abstract class Part<InputClass>(
    val task: Task<*>,
    val suffix: Suffix,

    val bonus: Double? = null,
    val comment: String? = null
) {

    protected val log = KotlinLogging.logger(("%04d_%02d_%s").format(task.year, task.challenge, suffix))

    enum class Suffix(val string: String) { A("a"), B("b") }

    fun getResult(input: InputClass, test: Boolean = false): Result {
        val (value, duration) = measureTimedValue {
            if (test) test(input) else solve(input)
        }

        return Result(this, value, duration)
    }

    abstract fun solve(input: InputClass): Any?
    open fun test(input: InputClass): Any? = solve(input)

    abstract class A<InputClass>(task: Task<*>, bonus: Double? = null, comment: String? = null) :
        Part<InputClass>(task, Suffix.A, bonus, comment)

    abstract class B<InputClass>(task: Task<*>, bonus: Double? = null, comment: String? = null) :
        Part<InputClass>(task, Suffix.B, bonus, comment)

}