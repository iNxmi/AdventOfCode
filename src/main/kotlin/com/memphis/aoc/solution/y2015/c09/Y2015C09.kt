package com.memphis.aoc.solution.y2015.c09

import com.memphis.aoc.challenge.Challenge.CHALLENGE_09
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import com.memphis.aoc.extension.permutations

abstract class Y2015C09(part: Part) : Solution<Y2015C09.Input>(YEAR_2015, CHALLENGE_09, part) {

    data class Node(val name: String)
    data class Input(val nodes: Set<Node>, val connections: Map<Pair<Node, Node>, Int>)

    override fun getProcessedInput(raw: String): Input {
        val nodes = mutableSetOf<Node>()
        val edges = mutableMapOf<Pair<Node, Node>, Int>()

        val string = raw.lowercase()
            .replace("to", ":")
            .replace(" ", "")
        string.lines().forEach { line ->
            val split = line.split("=")
            val distance = split[1].toInt()

            val splitLocations = split[0].split(":")
            val nodeA = Node(splitLocations[0])
            val nodeB = Node(splitLocations[1])

            nodes.add(nodeA)
            val connectionA = Pair(nodeA, nodeB)
            edges[connectionA] = distance

            nodes.add(nodeB)
            val connectionB = Pair(nodeB, nodeA)
            edges[connectionB] = distance
        }

        return Input(nodes, edges)
    }

    protected fun distances(input: Input): Map<Int, List<Node>> {
        val result = mutableMapOf<Int, List<Node>>()
        val permutations = input.nodes.toList().permutations()
        permutations.forEach { list ->
            var sum = 0
            for (i in 0..<list.size - 1) {
                val start = list[i]
                val stop = list[i + 1]
                val connection = Pair(start, stop)
                sum += input.connections[connection]!!
            }

            result[sum] = list
        }

        return result
    }

}
