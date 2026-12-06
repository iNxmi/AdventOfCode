package com.memphis.aoc.export

import com.memphis.aoc.export
import com.memphis.aoc.format
import com.memphis.aoc.challenge.Challenge
import java.nio.file.Paths

fun main() {
    val challenges = Challenge.getAll()

    tasks.flatMapIndexed { index, task ->
        println("${task.year}_${task.challenge.format("%02d")} (${index + 1}/${tasks.size})")
        task.getTestVerifications()
    }
        .toSet()
        .export(Paths.get("export/tests.md"))
}