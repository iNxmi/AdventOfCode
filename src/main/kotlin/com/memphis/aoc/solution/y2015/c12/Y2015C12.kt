package com.memphis.aoc.solution.y2015.c12

import com.memphis.aoc.challenge.Challenge.CHALLENGE_12
import com.memphis.aoc.challenge.Part
import com.memphis.aoc.challenge.Solution
import com.memphis.aoc.challenge.Year.YEAR_2015
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject

abstract class Y2015C12(part: Part) : Solution<Y2015C12.Input>(YEAR_2015, CHALLENGE_12, part) {

    data class Input(val raw: String, val json: JsonObject)

    override fun getProcessedInput(raw: String): Input {
        val json = Json.decodeFromString<JsonObject>(raw)
        return Input(raw, json)
    }

    private val regex = ("(-*(\\d+))").toRegex()
    protected fun sum(string: String): Int = regex.findAll(string).sumOf { it.value.toInt() }

}
