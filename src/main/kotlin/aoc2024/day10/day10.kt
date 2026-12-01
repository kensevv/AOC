package aoc2024.day10

import common.*
import java.util.LinkedList

fun main() {
    val gridInput = readInputLines(2024, 10).map { line ->
        line.map { char -> char.digitToInt() }
    }

    val directions = listOf(
        Direction.UP,
        Direction.DOWN,
        Direction.LEFT,
        Direction.RIGHT,
    )

    println(sumOfTrailheadScores(gridInput, directions))
}

fun sumOfTrailheadScores(map: List<List<Int>>, directions: List<Direction>): Int {
    val (rows, cols) = map.size to map.first().size

    var totalScore = 0

    for (x in 0 until rows) {
        for (y in 0 until cols) {
            if (map[x][y] == 0) {
                totalScore += map.bfsTrailPathCount(x, y, directions)
            }
        }
    }

    return totalScore
}

fun List<List<Int>>.bfsTrailPathCount(startRow: Int, startCol: Int, directions: List<Direction>): Int {
    val (rows, cols) = this.size to this.first().size

    val visited = Array(rows) { BooleanArray(cols) }
    val queue = LinkedList<Pair<Int, Int>>()
    queue.add(Pair(startRow, startCol))
    visited[startRow][startCol] = true
    var score = 0

    while (queue.isNotEmpty()) {
        val (row, col) = queue.poll()

        for (dir in directions) {
            val newRow = row + dir.xChange
            val newCol = col + dir.yChange
            if (newRow in 0 until rows && newCol in 0 until cols && !visited[newRow][newCol] && this[newRow][newCol] == this[row][col] + 1) {
                visited[newRow][newCol] = true
                queue.add(Pair(newRow, newCol))
            }
        }
    }

    for (r in 0 until rows) {
        for (c in 0 until cols) {
            if (visited[r][c] && this[r][c] == 9) {
                score++
            }
        }
    }
    return score
}
