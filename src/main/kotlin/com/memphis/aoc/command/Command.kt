package com.memphis.aoc.command

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.types.int
import com.memphis.aoc.challenge.Solution
import io.github.classgraph.ClassGraph
import java.lang.reflect.Modifier

abstract class Command : CliktCommand() {

    val year by option("--year", "-y").int()
    val challenge by option("--challenge", "-c").int()
    val part by option("--part", "-p").int()

    fun getSolutions(): Collection<Solution<*>> {
        val solutions = ClassGraph().enableClassInfo()
            .acceptPackages("com.memphis.aoc.solution")
            .scan().use { scan ->
                scan.getSubclasses(Solution::class.java.name)
                    .filter { !it.isAbstract && !it.isInterface }
                    .mapNotNull { info ->
                        val cls = info.loadClass(Solution::class.java)
                        val instanceField = cls.fields.firstOrNull {
                            it.name == "INSTANCE" && Modifier.isStatic(it.modifiers)
                        } ?: return@mapNotNull null
                        instanceField.get(null) as? Solution<*>
                    }
                    .sortedWith(compareBy({ it.year.value }, { it.challenge.value }, { it.part.value }))
            }

        println(solutions.size)

        return solutions
            .filter { year == null || it.year.value == year }
            .filter { challenge == null || it.challenge.value == challenge }
            .filter { part == null || it.part.value == part }
    }

}