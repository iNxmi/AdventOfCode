package com.memphis.aoc

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.NoOpCliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands

class Application : NoOpCliktCommand()

class Test : CliktCommand() {
    override fun run() {}
}

class Run : CliktCommand() {
    override fun run() {}
}

class Benchmark : CliktCommand() {
    override fun run() {}
}

class Verify : CliktCommand() {
    override fun run() {}
}

fun main(args: Array<String>) = Application().subcommands(
    Test(),
    Run(),
    Benchmark(),
    Verify()
).main(args)