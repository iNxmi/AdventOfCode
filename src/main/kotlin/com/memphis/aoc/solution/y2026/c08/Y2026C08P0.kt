package com.memphis.aoc.solution.y2026.c08

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2026C08P0 : Y2026C08(PART_0) {

//    override fun getSolution(input: Parameters): String {
//        var result = input.seed
//
//        var iteration = 0
//        while(result.length < input.start + input.length) {
//            val substring = result.substring(iteration, iteration * 2 + 1)
//            val reversed = substring.reversed()
//            result += reversed
//
//            iteration++
//        }
//
//        return result.substring(input.start - 1, input.start + input.length - 1)
//    }

//    override fun getSolution(input: Parameters) = getPassword(input.seed, input.start.toLong(), input.length)
    override fun getSolution(input: Parameters) = getPassword(input.seed, input.start.toLong() - 1L, input.length)

}
