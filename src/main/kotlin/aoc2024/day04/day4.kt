package aoc2024.day04

import common.*
import common.Direction.DIAGONAL_DOWN_LEFT
import common.Direction.DIAGONAL_DOWN_RIGHT

private fun List<List<Char>>.findWord(startX: Int, startY: Int, direction: Direction, targetWord: String): Boolean {
    targetWord.forEachIndexed { index, currChar ->
        val newX = startX + index * direction.xChange
        val newY = startY + index * direction.yChange
        if (this.getOrNull(newX)?.getOrNull(newY) != currChar) {
            return false
        }
    }
    return true
}

private fun countXmasOccurrences(grid: List<List<Char>>): Int {
    val targetWord = "XMAS"
    val (rows, cols) = grid.size to grid.first().size

    var count = 0

    for (x in 0..<rows) {
        for (y in 0..<cols) {
            for (direction in Direction.values()) {
                if (grid.findWord(x, y, direction, targetWord)) {
                    count++
                }
            }
        }
    }

    return count
}

private fun countMasOccurrences(grid: List<List<Char>>): Int {
    val xShapePatterns = listOf(
        "MAS" to "MAS",
        "MAS" to "SAM",
        "SAM" to "SAM",
        "SAM" to "MAS"
    )

    val (rows, cols) = grid.size to grid.first().size
    var count = 0

    for (x in 0..<rows) {
        for (y in 0..<cols) {
            xShapePatterns.forEach { (firstTarget, secondTarget) ->
                if (grid.findWord(x, y, DIAGONAL_DOWN_RIGHT, firstTarget)
                    && grid.findWord(x, y + 2, DIAGONAL_DOWN_LEFT, secondTarget)
                ) {
                    count++
                }
            }
        }
    }

    return count
}


fun main() {
    val grid: List<List<Char>> = readInputLines(2024, 4).map { line ->
        line.toCharArray().toList()
    }
    println(countXmasOccurrences(grid))
    println(countMasOccurrences(grid))
}
