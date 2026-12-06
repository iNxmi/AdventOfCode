package com.memphis.aoc.export

import com.memphis.aoc.export
import com.memphis.aoc.format
import com.memphis.aoc.challenge.Challenge
import java.nio.file.Paths

fun main() {
    val challenges = Challenge.getAll()

    tasks.withIndex()
        .flatMap { (index, task) ->
            println("${task.year}_${task.challenge.format("%02d")} (${index + 1}/${tasks.size})")
            task.getVerifications()
        }.toSet()
        .export(Paths.get("export/verifications.md"))
}


