fun main() {
    val testGarid: List<List<Char>> = readInputLines("06").map { line ->
        line.toCharArray().toList()
    }

    val testGrid = ("....#.....\n" +
            ".........#\n" +
            "..........\n" +
            "..#.......\n" +
            ".......#..\n" +
            "..........\n" +
            ".#..^.....\n" +
            "........#.\n" +
            "#.........\n" +
            "......#...").lines().map { line ->
        line.toCharArray().toList()
    }

    var startX = -1;
    var startY = -1;

    val (rows, cols) = testGrid.size to testGrid.first().size

    for (x in 0..<rows) {
        for (y in 0..<cols) {
            if (testGrid[x][y] == '^') {
                startX = x
                startY = y
            }
        }
    }
    var nextStep = Triple(startX, startY, Direction.UP)
    var visitedPairs = mutableListOf(Triple(startX, startY, Direction.UP))
    while (true) {
        val result = testGrid.nextStep(startX, startY, nextStep.third, null) ?: break
        val (newX, newY, nextDirection) = result
        nextStep = Triple(newX, newY, nextDirection)
        startX += nextDirection.xChange
        startY += nextDirection.yChange
        visitedPairs.add(Triple(startX, startY, nextDirection))
    }
    var loopCount = 0
    visitedPairs.forEach { (x,y,_) ->
        var hasExit = false
        var nextStep1 = Triple(startX, startY, Direction.UP)
        for (i in 1..10) {
            val result = testGrid.nextStep(startX, startY, nextStep1.third, x to y)
            if(result == null) {
                hasExit = true
                break
            }
            val (newX, newY, nextDirection) = result
            nextStep1 = Triple(newX, newY, nextDirection)
            startX += nextDirection.xChange
            startY += nextDirection.yChange

        }

        if (!hasExit) loopCount++
        hasExit = false
    }



    println(loopCount)

    println(visitedPairs.map { it.first to it.second }.toSet().sumOf { it -> 1.toLong() })


}

private fun List<List<Char>>.tryObstacle(
    startX: Int,
    startY: Int,
    third: Direction,
    pairs: MutableList<Triple<Int, Int, Direction>>
): Boolean {
    var newStepWithObstacle = this.nextStep(startX , startY , third, null) ?: return false
    val (newX, newY, nextDirection) = newStepWithObstacle
    var ahX = newX
    var ahY = newY

    var hereItIs = false
    while (this.getOrNull(ahX)?.getOrNull(ahY) != null) {
        val contains = pairs.contains(Triple(ahX, ahY, nextDirection))
        if (contains) hereItIs = true
        ahX += nextDirection.xChange
        ahY += nextDirection.yChange
    }

    return hereItIs
}

private fun List<List<Char>>.nextStep(
    startX: Int,
    startY: Int,
    direction: Direction,
    nextObstacle: Pair<Int, Int>?
): Triple<Int, Int, Direction>? {
    val newX = startX + direction.xChange
    val newY = startY + direction.yChange
    val nextStepChar = this.getOrNull(newX)?.getOrNull(newY)
    return if (nextStepChar != '#' && nextStepChar != null) {
        if (nextObstacle?.first == newX && nextObstacle.second == startY) {
            Triple(newX, newY, direction)
        } else {
            Triple(
                newX, newY, when (direction) {
                    Direction.RIGHT -> Direction.DOWN
                    Direction.DOWN -> Direction.LEFT
                    Direction.LEFT -> Direction.UP
                    Direction.UP -> Direction.RIGHT
                    else -> direction
                }
            )
        }
    } else if (nextStepChar == '#') {
        Triple(
            newX, newY, when (direction) {
                Direction.RIGHT -> Direction.DOWN
                Direction.DOWN -> Direction.LEFT
                Direction.LEFT -> Direction.UP
                Direction.UP -> Direction.RIGHT
                else -> direction
            }
        )
    } else {
        null
    }
}