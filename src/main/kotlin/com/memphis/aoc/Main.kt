package com.memphis.aoc

import com.memphis.aoc.extension.print
import com.memphis.aoc.solution.y2026.c01.Y2026C01P0
import com.memphis.aoc.solution.y2026.c01.Y2026C01P1
import com.memphis.aoc.solution.y2026.c02.Y2026C02P0
import com.memphis.aoc.solution.y2026.c02.Y2026C02P1
import com.memphis.aoc.solution.y2026.c03.Y2026C03P0
import com.memphis.aoc.solution.y2026.c03.Y2026C03P1
import com.memphis.aoc.solution.y2026.c04.Y2026C04P0
import com.memphis.aoc.solution.y2026.c05.Y2026C05P1
import com.memphis.aoc.solution.y2026.c07.Y2026C07P0
import com.memphis.aoc.solution.y2026.c07.Y2026C07P1
import io.github.oshai.kotlinlogging.KotlinLogging

object Main {
    private val log = KotlinLogging.logger(this.javaClass.name)

    fun run() {
//        val solutions = setOf(
//            Y2026C01P0,
//            Y2026C01P1,
//            Y2026C02P0,
//            Y2026C02P1,
//            Y2026C03P0,
//            Y2026C03P1,
//            Y2026C04P0,
//            Y2026C05P1
//        )
//
//        val verifications = buildSet{
//            solutions.forEach { solution ->
//                addAll(solution.getTests().map { Pair(solution.id, it) })
//            }
//        }
//
//        verifications.print(log)

        val solution = Y2026C05P1
//        val result = solution.getTests()
        val result = solution.getBenchmark()
        println(result)
    }
}


fun main() {
    Main.run()
}