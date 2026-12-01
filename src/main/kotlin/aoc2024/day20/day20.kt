package aoc2024.day20

import common.*
import java.util.*
import kotlin.math.abs

private data class BfsPathState(
    val position: GridPosition,
    val steps: Int,
    val parent: BfsPathState?
)

fun main() {

    val example =
        ("###############\n" +
                "#...#...#.....#\n" +
                "#.#.#.#.#.###.#\n" +
                "#S#...#.#.#...#\n" +
                "#######.#.#.###\n" +
                "#######.#.#...#\n" +
                "#######.#.###.#\n" +
                "###..E#...#...#\n" +
                "###.#######.###\n" +
                "#...###...#...#\n" +
                "#.#####.#.###.#\n" +
                "#.#...#.#.#...#\n" +
                "#.#.#.#.#.#.###\n" +
                "#...#...#...###\n" +
                "###############").lines()
    val actualInput = readInputLines(2024, 20)
    val input = actualInput

    val start = findElem(input, 'S')
    val end = findElem(input, 'E')


    val fastestNoCheatPath = input.fastestPathSteps(start, end)
        .let { state ->
            val resultingSteps = mutableListOf<Pair<GridPosition, Int>>()
            var check = state
            while (check.parent != null) {
                resultingSteps.add(check.position to check.steps)
                check = check.parent!!
            }
            resultingSteps.add(check.position to check.steps)
            resultingSteps.sortedBy { st -> st.second }.map { it.first }
        }

    val part1 = getNumberCheatsFor(
        fastestNoCheatPath,
        minStepsSaved = 100,
        maximumCheatSteps = 20
    )
    val part2 = getNumberCheatsFor(
        fastestNoCheatPath,
        minStepsSaved = 100,
        maximumCheatSteps = 2
    )

    println(part1)
    println(part2)
}

fun getNumberCheatsFor(
    path: List<GridPosition>,
    minStepsSaved: Int,
    maximumCheatSteps: Int
): Int {
    return path.mapIndexed { stepIndex, stepPosition ->
        (stepIndex + minStepsSaved..<path.size)
            .count { endIndex ->
                val distance = findDistanceInGridBetween(stepPosition, path[endIndex])
                distance <= maximumCheatSteps
                        && endIndex - stepIndex - distance >= minStepsSaved
            }
    }.sum()
}

private fun findDistanceInGridBetween(fromGridPosition: GridPosition, toGridPosition: GridPosition): Int {
    return abs(fromGridPosition.x - toGridPosition.x) + abs(fromGridPosition.y - toGridPosition.y)
}


private fun findElem(grid: List<String>, char: Char): GridPosition {
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == char) return GridPosition(row, col)
        }
    }
    throw Error("asdsa")
}


private fun List<String>.fastestPathSteps(
    start: GridPosition,
    end: GridPosition,
): BfsPathState {
    val directions = listOf(
        Direction.UP,
        Direction.DOWN,
        Direction.LEFT,
        Direction.RIGHT,
    )

    val (rows, cols) = this.size to this.first().length


    val queue: Queue<BfsPathState> = LinkedList()
    val visited = mutableSetOf<GridPosition>()

    queue.add(BfsPathState(start, 0, null))
    visited.add(start)

    fun isInBounds(next: GridPosition): Boolean = next.x in 0..<rows && next.y in 0..<cols

    while (queue.isNotEmpty()) {
        val state = queue.poll()
        val (currPos, steps, _) = state

        if (currPos == end) {
            return state
        }

        for (dir in directions) {
            val next = GridPosition(currPos.x + dir.xChange, currPos.y + dir.yChange)

            if (isInBounds(next)
                && next !in visited
                && this[next.x][next.y] != '#'
            ) {
                queue.add(BfsPathState(next, steps + 1, state))
                visited.add(next)
            }
        }
    }

    throw Error("sad")
}
