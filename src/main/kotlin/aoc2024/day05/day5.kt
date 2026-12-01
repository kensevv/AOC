package aoc2024.day05

import common.*

private fun isCorrectLint(line: List<Int>, precedingToFollowingOrder: Map<Int, List<Int>>) =
    line.windowed(2, 1).all { pair ->
        precedingToFollowingOrder[pair.first()]?.contains(pair.last()) == true
    }

private fun getMiddleNumberIfCorrect(line: List<Int>, precedingToFollowingOrder: Map<Int, List<Int>>): Int =
    if (isCorrectLint(line, precedingToFollowingOrder)) line[line.size / 2] else 0

private fun getMiddleNumberOfFixedIncorrect(line: List<Int>, precedingToFollowingOrder: Map<Int, List<Int>>): Int =
    if (isCorrectLint(line, precedingToFollowingOrder)) 0 else reorderListAccordingToMap(
        line,
        precedingToFollowingOrder
    )[line.size / 2]


private fun reorderListAccordingToMap(inputList: List<Int>, precedingToFollowingOrder: Map<Int, List<Int>>): List<Int> =
    inputList.sortedWith { a: Int, b: Int ->
        when {
            precedingToFollowingOrder[a]?.contains(b) == true -> 1
            precedingToFollowingOrder[b]?.contains(a) == true -> -1
            else -> 0
        }
    }

fun main() {
    val input = readInputLines(2024, 5)

    val firstPartAsPrecedingToFollowingOrder: Map<Int, List<Int>> = input.filter { it.contains('|') }
        .map { pair ->
            val (preceding, following) = pair.split('|').map { it.toInt() }
            preceding to following
        }.groupBy { it.first }.mapValues { (_, values) -> values.map { it.second } }

    val secondPartIntLines = input.filter { it.contains(',') }.map { line ->
        line.split(',').map { it.toInt() }
    }

    val task1 = secondPartIntLines.sumOf { getMiddleNumberIfCorrect(it, firstPartAsPrecedingToFollowingOrder) }
    val task2 = secondPartIntLines.sumOf { getMiddleNumberOfFixedIncorrect(it, firstPartAsPrecedingToFollowingOrder) }

    println(task1)
    println(task2)
}

