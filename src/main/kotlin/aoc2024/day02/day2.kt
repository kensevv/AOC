package aoc2024.day02

import common.*

private fun findFailingAdjacentDifferenceIndex(line: List<Int>): Int? {
    val adjacentDifferences = line.drop(1).mapIndexed { index, secondNum -> secondNum - line[index] }
    val firstFailureIndex = adjacentDifferences.indexOfFirst { num ->
        num < -3 || num > 3 || num == 0 || (adjacentDifferences.first() < 0 != num < 0)
    }
    return if (firstFailureIndex == -1) {
        null
    } else {
        firstFailureIndex
    }
}


fun main(args: Array<String>) {
    val lines = readInputLines(2024, 2)
        .map { line -> line.split(" ").map { it.toInt() } }

    val task1 = lines.count { line -> findFailingAdjacentDifferenceIndex(line) == null }

    val task2 = lines.count { line ->
        val firstFailureIndex = findFailingAdjacentDifferenceIndex(line)
            ?: return@count true

        (firstFailureIndex - 1..firstFailureIndex + 1).any { indexToRemove ->
            if (indexToRemove in line.indices) {
                val fixedLineAttempt = line.filterIndexed { index, _ -> index != indexToRemove }
                findFailingAdjacentDifferenceIndex(fixedLineAttempt) == null
            } else false
        }
    }

    println(task1)
    println(task2)
}