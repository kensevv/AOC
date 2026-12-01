package aoc2024.day12

import common.*

fun main() {
    val example = listOf(
        "RRRRIICCFF",
        "RRRRIICCCF",
        "VVRRRCCFFF",
        "VVRCCCJFFF",
        "VVVVCJJCFE",
        "VVIVCCJJEE",
        "VVIIICJJEE",
        "MIIIIIJJEE",
        "MIIISIJEEE",
        "MMMISSJEEE"
    )

    val example2 = ("AAAA\n" +
            "BBCD\n" +
            "BBCC\n" +
            "EEEC").lines()

    val actualInput = readInputLines(2024, 12)

    var input = example2

    val result = task1(input)
    println(result)
}


private fun task1(grid: List<String>): Long {
    val (rows, cols) = grid.size to grid.first().length

    val visited = Array(rows) { BooleanArray(cols) }

    var totalCost = 0L

    for (x in 0 until rows) {
        for (y in 0 until cols) {
            if (!visited[x][y]) {
                val (area, perimeter, checkVisited) = grid.dfsForChar(x, y, visited)
                totalCost += area * perimeter
                visited.plus(checkVisited)
            }
        }
    }

    return totalCost
}

private fun List<String>.dfsForChar(
    x: Int,
    y: Int,
    alreadyVisited: Array<BooleanArray>
): Triple<Long, Long, Array<BooleanArray>> {
    val (rows, cols) = this.size to this.first().length
    val currentChar = this[x][y]

    val directions = listOf(
        Direction.UP,
        Direction.DOWN,
        Direction.LEFT,
        Direction.RIGHT,
    )

    val currentCheckVisited = alreadyVisited.copyOf()

    fun isInBounds(x: Int, y: Int): Boolean = x in 0 until rows && y in 0 until cols

    val stack = mutableListOf(Pair(x, y))
    var area = 0L
    var perimeter = 0L

    while (stack.isNotEmpty()) {
        val (currentX, currentY) = stack.removeLast()

        if (!isInBounds(currentX, currentY)
            || currentCheckVisited[currentX][currentY] || this[currentX][currentY] != currentChar
        ) {
            continue
        }

        currentCheckVisited[currentX][currentY] = true
        area++

        for (direction in directions) {
            val newX = currentX + direction.xChange
            val newY = currentY + direction.yChange
            if (isInBounds(newX, newY) && this[newX][newY] == currentChar) {
                stack.add(Pair(newX, newY))
            } else {
                perimeter++
            }
        }
    }

    return Triple(area, perimeter, currentCheckVisited)
}
