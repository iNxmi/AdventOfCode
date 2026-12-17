package com.memphis.aoc

import com.github.ajalt.clikt.core.NoOpCliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands
import com.memphis.aoc.command.CommandBenchmark
import com.memphis.aoc.command.CommandExport
import com.memphis.aoc.command.CommandRun
import com.memphis.aoc.command.CommandTest
import com.memphis.aoc.command.CommandVerify

object Application: NoOpCliktCommand()

fun main(arguments: Array<String>)  = Application.subcommands(
    CommandRun,
    CommandBenchmark,
    CommandVerify,
    CommandTest,
    CommandExport
).main(arguments)