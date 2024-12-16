import java.util.*

// Data class to represent the state of the Reindeer in the maze
private data class State(val position: GridPosition, val direction: Direction, val score: Int)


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

    val actualInput = readInputLines("16")

    val start = findElem(actualInput, 'S')
    val end = findElem(actualInput, 'E')

    val result = findLowestScore(actualInput, start, end)
    println(result)
}

private fun findLowestScore(maze: List<String>, start: GridPosition, end: GridPosition): Int {
    val visited = mutableSetOf<Triple<Int, Int, Direction>>()
    val queue: PriorityQueue<State> = PriorityQueue(compareBy { it.score })

    queue.add(State(GridPosition(start.x, start.y), Direction.DOWN, 0))

    while (queue.isNotEmpty()) {
        val current = queue.poll()

        if (!visited.add(Triple(current.position.x, current.position.y, current.direction))) {
            continue
        }

        if (current.position.x == end.x && current.position.y == end.y) {
            return current.score
        }

        val nextX = current.position.x + current.direction.xChange
        val nextY = current.position.y + current.direction.yChange
        if (maze[nextY][nextX] != '#') {
            queue.add(State(GridPosition(nextX, nextY), current.direction, current.score + 1))
        }

        when (current.direction) {
            Direction.RIGHT, Direction.LEFT -> listOf(Direction.DOWN, Direction.UP)
            Direction.DOWN, Direction.UP -> listOf(Direction.LEFT, Direction.RIGHT)
            else -> throw Error("sadas")
        }.forEach { clockAntiClockDir ->
            queue.add(State(current.position, clockAntiClockDir, current.score + 1000))
        }
    }

    throw IllegalStateException("saddasda")
}

private fun findElem(maze: List<String>, char: Char): GridPosition {
    for (y in maze.indices) {
        for (x in maze[y].indices) {
            if (maze[y][x] == char) {
                return GridPosition(x, y)
            }
        }
    }
    throw IllegalArgumentException("Nema kak")
}
