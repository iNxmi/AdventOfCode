package com.memphis.aoc.solution.y2026.c06

import com.memphis.aoc.challenge.Part.PART_1
import org.jetbrains.kotlinx.multik.api.mk
import org.jetbrains.kotlinx.multik.api.zeros
import org.jetbrains.kotlinx.multik.ndarray.data.set
import org.jetbrains.kotlinx.multik.ndarray.operations.forEachMultiIndexed
import org.joml.Vector2i

object Y2026C06P1 : Y2026C06() {

    override val part = PART_1

    private val TARGET_1 = Vector2i(47, 30)
    private val TARGET_2 = Vector2i(29, 59)
    private val TARGET_3 = Vector2i(56, 35)

    override fun getSolution(input: Map<Int, Collection<Int>>) : String {
        val connections = getConnections(input)
        val matrix = getGrid(connections)

        val original1 = mk.zeros<Int>(2)
        val original2 = mk.zeros<Int>(2)
        val original3 = mk.zeros<Int>(2)

        matrix.forEachMultiIndexed { (x, y), value ->
            if(value == 1) {
                original1[0] = x
                original1[1] = y
            }

            if(value == 2) {
                original2[0] = x
                original2[1] = y
            }

            if(value == 3) {
                original3[0] = x
                original3[1] = y
            }
        }



//        println(grid)

//        val a = Multik.ndarray(mk[mk[], mk[]])

        return ""
    }

}
