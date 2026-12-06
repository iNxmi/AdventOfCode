package com.memphis.aoc.commands

import com.memphis.aoc.print

class CommandVerify : Command("verify") {
    override fun run() = solution.getVerifications().print()
}