package aoc2024.day18

import common.*
import java.util.*

private const val GRID_SIZE = 71
fun main() {
    val bytePositions = parseInput(18)

    val corrupted = mutableSetOf<GridPosition>()
    val start = GridPosition(0, 0)
    val end = GridPosition(GRID_SIZE - 1, GRID_SIZE - 1)

    for (position in bytePositions) {
        corrupted.add(position)

        if (!isPathAvailable(start, end, corrupted)) {
            println(position)
            return
        }
    }

}

private fun isPathAvailable(
    start: GridPosition,
    end: GridPosition,
    corrupted: Set<GridPosition>
): Boolean {
    val directions = listOf(
        Direction.UP,
        Direction.DOWN,
        Direction.LEFT,
        Direction.RIGHT,
    )

    val queue: Queue<GridPosition> = LinkedList()
    val visited = mutableSetOf<GridPosition>()

    queue.add(start)
    visited.add(start)

    fun isInBounds(next: GridPosition): Boolean = next.x in 0..<GRID_SIZE && next.y in 0..<GRID_SIZE

    while (queue.isNotEmpty()) {
        val currPos = queue.poll()

        if (currPos == end) {
            return true
        }

        for (dir in directions) {
            val next = GridPosition(currPos.x + dir.xChange, currPos.y + dir.yChange)

            if (isInBounds(next)
                && next !in corrupted
                && next !in visited
            ) {
                queue.add(next)
                visited.add(next)
            }
        }
    }

    return false
}

private fun parseInput(day: Int): List<GridPosition> {
    val regex = Regex("(\\d+),(\\d+)")
    return readInputLines(2024, day).map { line ->
        val (xPos, yPos) = regex.find(line)!!.destructured
        GridPosition(xPos.toInt(), yPos.toInt())
    }
}
