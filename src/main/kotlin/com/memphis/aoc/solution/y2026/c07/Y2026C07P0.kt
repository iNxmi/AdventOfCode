package com.memphis.aoc.solution.y2026.c07

import com.memphis.aoc.challenge.Part.PART_0
import org.joml.Vector2i

object Y2026C07P0 : Y2026C07() {

    override val part = PART_0

    override fun getSolution(input: Collection<Instruction>): String {
        val instructions = input.associateBy{ it.name }

        val dependencies = mutableMapOf<String, Set<String>>()
        input.forEach { instruction ->
            dependencies[instruction.name] = when(instruction) {
                is Instruction.Define -> emptySet()
                is Instruction.Offset -> setOf(instruction.origin)
                is Instruction.Between -> setOf(instruction.first, instruction.second)
            }
        }

        log.debug {dependencies}

        val queue = ArrayDeque<String>()
        val queue2 = ArrayDeque<String>()
        queue.add("SHOVEL")

        while(queue.isNotEmpty()) {
            val item = queue.removeFirst()
            if(!queue2.contains(item))
                queue2.add(item)

            val deps = dependencies[item]!!
            deps.forEach { dep ->
                queue.add(dep)
                if(!queue2.contains(dep))
                    queue2.add(dep)
            }
        }

        val values = mutableMapOf<String, Vector2i>()
        while(queue2.isNotEmpty()) {
            val name = queue2.removeLast()
            val instruction = instructions[name]!!
            values[name] = instruction.convert(values)
        }

        val vector = values["SHOVEL"]!!
        return "${vector.x},${vector.y}"
    }

}
