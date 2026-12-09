package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Part.PART_1

object Y2026C06P1 : Y2026C06() {

    override val part = PART_1

//    private val TARGET_1 = mk.ndarray(mk[47.0, 30.0])
//    private val TARGET_2 = mk.ndarray(mk[29.0, 59.0])
//    private val TARGET_3 = mk.ndarray(mk[56.0, 35.0])

    override fun getSolution(input: Map<Int, Collection<Int>>) : String {
//        val connections = getConnections(input)
//        val matrix = getGrid(connections)
//
//        val original1 = mk.zeros<Double>(2)
//        val original2 = mk.zeros<Double>(2)
//        val original3 = mk.zeros<Double>(2)
//
//        matrix.forEachMultiIndexed { (x, y), value ->
//            if(value == 1) {
//                original1[0] = x.toDouble()
//                original1[1] = y.toDouble()
//            }
//
//            if(value == 2) {
//                original2[0] = x.toDouble()
//                original2[1] = y.toDouble()
//            }
//
//            if(value == 3) {
//                original3[0] = x.toDouble()
//                original3[1] = y.toDouble()
//            }
//        }
//
//        val u1 = original2 - original1
//        val u2 = original3 - original1
//        val v1 = TARGET_2 - TARGET_1
//        val v2 = TARGET_3 - TARGET_1
//
//        val a = mk.ndarray(mk[u1, u2])
//        val b = mk.ndarray(mk[v2, v1])
//
//        val aInverse = mk.linalg.inv(a)
//        val bInverse = mk.linalg.inv(b)
//
//        val detA = a[0, 0] * a[1, 1] - a[1, 0] * a[0, 1]

        return ""
    }

}
