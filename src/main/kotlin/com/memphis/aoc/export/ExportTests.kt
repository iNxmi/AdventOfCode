package com.memphis.aoc.export

import com.memphis.aoc.export
import com.memphis.aoc.format
import com.memphis.aoc.task.Task
import java.nio.file.Paths

fun main() {
    val tasks = Task.getAll()

    tasks.withIndex()
        .flatMap { (index, task) ->
            println("${task.year}_${task.challenge.format("%02d")} (${index + 1}/${tasks.size})")
            task.getTestVerifications()
        }
        .toSet()
        .export(Paths.get("export/tests.md"))
}