package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Part.PART_1
import space.kscience.kmath.linear.Float64LinearSpace
import space.kscience.kmath.structures.Float64Buffer
import space.kscience.kmath.linear.invoke
//import space.kscience.kmath.linear.matrix
import space.kscience.kmath.structures.MutableBuffer
import kotlin.run

object Y2026C06P1 : Y2026C06() {

    override val part = PART_1

    private val TARGET_1 = Float64Buffer(47.0, 30.0)
    private val TARGET_2 = Float64Buffer(29.0, 59.0)
    private val TARGET_3 = Float64Buffer(56.0, 35.0)

    override fun getSolution(input: Map<Int, Collection<Int>>) : String {
//        val connections = getConnections(input)
//        val grid = getMatrix(connections)
//
//        val original1 = MutableBuffer.double(2) { 0.0 }
//        val original2 = MutableBuffer.double(2) { 0.0 }
//        val original3 = MutableBuffer.double(2) { 0.0 }
//
//        for((index, value) in grid.elements()) {
//            val x = index.first()
//            val y = index.last()
//
//            if(value.toInt() == 1) {
//                original1[0] = x.toDouble()
//                original1[1] = y.toDouble()
//            }
//
//            if(value.toInt() == 2) {
//                original2[0] = x.toDouble()
//                original2[1] = y.toDouble()
//            }
//
//            if(value.toInt() == 3) {
//                original3[0] = x.toDouble()
//                original3[1] = y.toDouble()
//            }
//        }
//
//        Float64LinearSpace.run {
//            val u1 = original2 - original1
//            val u2 = original3 - original1
//            val v1 = TARGET_2 - TARGET_1
//            val v2 = TARGET_3 - TARGET_1
//
//            val a = matrix(2, 2)(
//                u1[0], u2[0],
//                u1[1], u2[1]
//            )
//            val b = matrix
//
//            val aInverse = mk.linalg.inv(a)
//            val bInverse = mk.linalg.inv(b)
//
//            val detA = a[0, 0] * a[1, 1] - a[1, 0] * a[0, 1]
//
//        }
//



        return ""
    }

}
