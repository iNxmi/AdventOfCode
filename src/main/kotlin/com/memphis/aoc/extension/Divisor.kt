package com.memphis.aoc.extension

import kotlin.math.sqrt

fun Int.divisors() = this.toLong().divisors().map { it.toInt() }
fun Long.divisors(): Set<Long> {
    val sqrt = sqrt(this.toDouble()).toLong()
    val divisors = mutableSetOf<Long>()
    (1L..sqrt).forEach { i ->
        if (this % i == 0L) {
            divisors.add(i)

            val counterpart = this / i
            if (i != counterpart)
                divisors.add(counterpart)
        }
    }
    return divisors.toSet()
}