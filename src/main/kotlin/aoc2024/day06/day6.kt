package aoc2024.day06

import common.*

fun main() {
    val testGrid: List<List<Char>> = readInputLines(2024, 6).map { line ->
        line.toCharArray().toList()
    }
    val (startX, startY) = testGrid.findPositionOf('^')

    var nextStep = Triple(startX, startY, Direction.UP)
    val pairs = mutableListOf(nextStep)
    while (true) {
        val result = testGrid.getNextStep(nextStep) ?: break
        nextStep = result
        pairs.add(nextStep)
    }

    println(pairs.map { it.first to it.second }.toSet().sumOf { it -> 1.toLong() })
}

private fun List<List<Char>>.getNextStep(
    nextStep: Triple<Int, Int, Direction>,
): Triple<Int, Int, Direction>? {
    val (startX, startY, direction) = nextStep
    val newX = startX + direction.xChange
    val newY = startY + direction.yChange
    val nextStepChar = this.getOrNull(newX)?.getOrNull(newY)
    return if (nextStepChar != '#' && nextStepChar != null) {
        Triple(newX, newY, direction)
    } else if (nextStepChar == '#') {
        Triple(
            startX, startY, when (direction) {
                Direction.RIGHT -> Direction.DOWN
                Direction.DOWN -> Direction.LEFT
                Direction.LEFT -> Direction.UP
                Direction.UP -> Direction.RIGHT
                else -> direction
            }
        )
    } else {
        null
    }
}

fun List<List<Char>>.findPositionOf(char: Char): Pair<Int, Int> {
    val (rows, cols) = this.size to this.first().size
    var startX = -1;
    var startY = -1;
    for (x in 0..<rows) {
        for (y in 0..<cols) {
            if (this[x][y] == char) {
                startX = x
                startY = y
            }
        }
    }

    return startX to startY
}