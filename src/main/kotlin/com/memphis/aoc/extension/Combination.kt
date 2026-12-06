package com.memphis.aoc.extension

import kotlin.math.pow
import kotlin.math.roundToInt

fun <T> Collection<T>.combinations(): List<List<T>> {
    val bits: Int = this.size
    val limit = (2.0).pow(bits).roundToInt()

    return (0 until limit).mapNotNull { index ->
        val binary = Integer.toBinaryString(index)
            .padStart(bits, '0')
            .map { it.digitToInt() }

        this.mapIndexedNotNull { index, value ->
            if (binary[index] == 1) value else null
        }
    }
}