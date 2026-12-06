package com.memphis.aoc

import com.github.ajalt.clikt.core.NoOpCliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands
import com.memphis.aoc.commands.CommandBenchmark
import com.memphis.aoc.commands.CommandRun
import com.memphis.aoc.commands.CommandTest
import com.memphis.aoc.commands.CommandVerify

class Application : NoOpCliktCommand()

fun main(args: Array<String>) = Application().subcommands(
    CommandTest(),
    CommandRun(),
    CommandBenchmark(),
    CommandVerify()
).main(args)