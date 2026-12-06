package com.memphis.aoc.commands

import com.memphis.aoc.print

class CommandRun : Command("run") {
    override fun run() = solution.getResults().print()
}