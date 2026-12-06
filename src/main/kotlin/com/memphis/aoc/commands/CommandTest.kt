package com.memphis.aoc.commands

import com.memphis.aoc.print

class CommandTest : Command("test") {
    override fun run() = solution.getTestVerifications().print()
}