package com.memphis.aoc.commands

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.options.help
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.options.required
import com.github.ajalt.clikt.parameters.types.int
import com.memphis.aoc.task.Task

abstract class Command(name: String): CliktCommand(name = name) {
    val year: Int by option("-y", "--year")
        .int()
        .help("Year")
        .required()

    val challenge: Int by option("-c", "--challenge")
        .int()
        .help("Challenge / Day")
        .required()

    val part: Int? by option("-p", "--part")
        .int()
        .help("Part (0=A, 1=B)")

    val path: String by lazy {
        ("com.memphis.aoc.task.solution.y%04d.Y%04dC%02d").format(year, year, challenge)
    }
    val solution: Task<*> by lazy {
        Class.forName(path).kotlin.objectInstance as Task<*>
    }
}