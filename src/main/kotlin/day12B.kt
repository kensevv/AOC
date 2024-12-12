fun main() {
    val actualInput = readInputLines("12")

    val result = task2(actualInput)
    println(result)
}


private fun task2(grid: List<String>): Long {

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
    val borderMap: MutableSet<Triple<Int, Int, Direction>> = mutableSetOf()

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
                borderMap.add(Triple(currentX, currentY, direction))
                perimeter++
            }
        }
    }


    var newPerimeter = perimeter
    borderMap.forEach { (x, y, direction) ->

        val checkInDirection = when (direction) {
            Direction.UP, Direction.DOWN -> {
                Direction.RIGHT
            }

            Direction.LEFT, Direction.RIGHT -> {
                Direction.DOWN
            }

            else -> throw Error("Not implemented")
        }

        val newX = x + checkInDirection.xChange
        val newY = y + checkInDirection.yChange
        if (borderMap.contains(Triple(newX, newY, direction))) {
            newPerimeter--
        }

    }

    return Triple(area, newPerimeter, currentCheckVisited)
}
