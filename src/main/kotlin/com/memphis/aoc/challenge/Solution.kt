package com.memphis.aoc.challenge

import io.github.oshai.kotlinlogging.KotlinLogging
import kotlinx.serialization.json.Json
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.time.Duration
import kotlin.time.measureTimedValue

abstract class Solution<InputClass: Any> {

    abstract val year: Year
    abstract val challenge: Challenge
    abstract val part: Part

    val id: String by lazy {
        ("%04d_%02d_%01d").format(year.value, challenge.value, part.value)
    }

    protected val log by lazy {
        KotlinLogging.logger(id)
    }

    open val bonus: Double? = null
    open val comment: String? = null

    fun getRawInput() = Remote.getInput(year.value, challenge.value)
    abstract fun getProcessedInput(raw: String): InputClass

    abstract fun getSolution(input: InputClass): Any?

    private fun percentile(durations: List<Duration>, percentile: Double): Duration {
        val index = ((percentile / 100.0) * (durations.size - 1)).toInt()
        return durations[index]
    }

    fun getBenchmark(
        raw: String = getRawInput(),
        iterationsWarmup: Int = 1024,
        iterationsMeasure: Int = 4096
    ): Benchmark {
        val input = getProcessedInput(raw)

        var sink = 0L

        // 1. Warmup (discarded)
        repeat(iterationsWarmup) {
            val value = getSolution(input)
            sink += value.hashCode().toLong()
        }

        // 2. Measurement
        val durations = ArrayList<Duration>(iterationsMeasure)
        repeat(iterationsMeasure) {
            val (value, duration) = measureTimedValue {
                getSolution(input)
            }
            sink += value.hashCode().toLong()
            durations.add(duration)
        }

        // 3. Percentiles
        val sorted = durations.sorted()
        val p50 = percentile(sorted,50.0)
        val p95 = percentile(sorted,95.0)
        val p99 = percentile(sorted,99.0)

        return Benchmark(p50, p95, p99, sink)
    }

    fun getResult(raw: String = getRawInput()) : Result {
        val input = getProcessedInput(raw)
        val (value, duration) = measureTimedValue {
            getSolution(input)
        }
        return Result(value, duration)
    }

    fun getVerification(
        raw: String = getRawInput(),
        expected: String? = Remote.getSolution(year.value, challenge.value, part.value)
    ): Verification {
        val result = getResult(raw)

        return Verification(
            expected = expected,
            value = result.value,
            duration = result.duration
        )
    }

    fun getTests() : List<Verification> {
        val pathString = ("src/main/resources/test/%04d/%04d_%02d_%01d.json").format(year.value, year.value, challenge.value, part.value)
        val path = Paths.get(pathString)

        val jsonString = Files.readString(path)
        val json = Json.decodeFromString<Map<String, Set<String>>>(jsonString)

        val tests : Set<Pair<String, String>> = json.flatMap { (key, values) ->
            values.map { value -> value to key }
        }.toSet()

        return tests.map {(raw, expected) -> getVerification(raw, expected) }
    }

}