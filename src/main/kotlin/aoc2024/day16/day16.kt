package aoc2024.day16

import common.*
import java.util.*

fun main() {
    val maze1 = ("###############\n" +
            "#.......#....E#\n" +
            "#.#.###.#.###.#\n" +
            "#.....#.#...#.#\n" +
            "#.###.#####.#.#\n" +
            "#.#.#.......#.#\n" +
            "#.#.#####.###.#\n" +
            "#...........#.#\n" +
            "###.#.#####.#.#\n" +
            "#...#.....#.#.#\n" +
            "#.#.#.###.#.#.#\n" +
            "#.....#...#.#.#\n" +
            "#.###.#.#.#.#.#\n" +
            "#S..#.....#...#\n" +
            "###############").lines()

    val maze2 = ("#################\n" +
            "#...#...#...#..E#\n" +
            "#.#.#.#.#.#.#.#.#\n" +
            "#.#.#.#...#...#.#\n" +
            "#.#.#.#.###.#.#.#\n" +
            "#...#.#.#.....#.#\n" +
            "#.#.#.#.#.#####.#\n" +
            "#.#...#.#.#.....#\n" +
            "#.#.#####.#.###.#\n" +
            "#.#.#.......#...#\n" +
            "#.#.###.#####.###\n" +
            "#.#.#...#.....#.#\n" +
            "#.#.#.#####.###.#\n" +
            "#.#.#.........#.#\n" +
            "#.#.#.#########.#\n" +
            "#S#.............#\n" +
            "#################").lines()

    val actualInput = readInputLines(2024, 16)

    val input = maze1


    val start = findElem(input, 'S')
    val end = findElem(input, 'E')


    val result = findLowestScore(input, start, end)

    var tiles = mutableSetOf(start, end)

    result.forEach { res ->
        tiles.add(res.position)

        var node = res.parent

        while (node != null) {
            tiles.add(node.position)
            node = node.parent
        }
    }
    println(tiles.size)
}

private data class State(val position: GridPosition, val direction: Direction, val score: Int, val parent: State?)

private fun findLowestScore(maze: List<String>, start: GridPosition, end: GridPosition): MutableSet<State> {
    val visited = mutableSetOf<Triple<Int, Int, Direction>>()
    val queue: PriorityQueue<State> = PriorityQueue(compareBy { it.score })

    queue.add(State(GridPosition(start.x, start.y), Direction.RIGHT, 0, null))

    val paths = mutableSetOf<State>()

    while (queue.isNotEmpty()) {
        val current = queue.poll()

        if (!visited.add(Triple(current.position.x, current.position.y, current.direction))) {
            continue
        }

        if (current.position.x == end.x && current.position.y == end.y) {
            paths.add(current)
            continue
        }

        val nextX = current.position.x + current.direction.xChange
        val nextY = current.position.y + current.direction.yChange
        if (maze[nextX][nextY] != '#') {
            queue.add(State(GridPosition(nextX, nextY), current.direction, current.score + 1, current))
        }

        when (current.direction) {
            Direction.RIGHT, Direction.LEFT -> listOf(Direction.DOWN, Direction.UP)
            Direction.DOWN, Direction.UP -> listOf(Direction.LEFT, Direction.RIGHT)
            else -> throw Error("sadas")
        }.forEach { clockAntiClockDir ->
            queue.add(State(current.position, clockAntiClockDir, current.score + 1000, current))
        }
    }

    return paths
}

private fun findElem(grid: List<String>, char: Char): GridPosition {
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == char) return GridPosition(row, col)
        }
    }
    throw Error("asdsa")
}
