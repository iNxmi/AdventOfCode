package com.memphis.aoc.extension

import org.joml.Vector2i
import org.joml.minus
import kotlin.math.abs
import kotlin.math.max

fun getManhattanDistance(start: Vector2i, destination: Vector2i) = abs(start.x - destination.x) + abs(start.y - destination.y)
fun getEuclideanDistance(start: Vector2i, destination: Vector2i) = (destination - start).length()
fun getChebyshevDistance(start: Vector2i, destination: Vector2i) = max(abs(start.x - destination.x), abs(start.y - destination.y))