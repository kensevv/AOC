
private fun List<List<Char>>.isInLoop(
    step: Triple<Int, Int, Direction>,
    alreadyVisitedPairs: MutableList<Triple<Int, Int, Direction>>
): Boolean {
    val visitedPairs: MutableList<Triple<Int, Int, Direction>> = mutableListOf()
    visitedPairs.addAll(alreadyVisitedPairs)

    val obstacle = step.first + step.third.xChange to step.second + step.third.yChange
    var nextStep = step
    while (true) {
        val result = this.nextStep(nextStep, obstacle)
        if (result == null) break
        if (visitedPairs.contains(result)) {
            return true
        }
        nextStep = result
        visitedPairs.add(nextStep)
    }
    return false
}

fun main() {
    val testGsrid: List<List<Char>> = readInputLines("06").map { line ->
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

    val (startX, startY) = testGrid.findPositionOf('^')

    var nextStep = Triple(startX, startY, Direction.UP)
    val pairs = mutableListOf(nextStep)
    while (true) {
        val result = testGrid.nextStep(nextStep, null) ?: break
        nextStep = result
        pairs.add(nextStep)
    }
    var loopCount = 0
    nextStep = Triple(startX, startY, Direction.UP)
    pairs.toSet().drop(1).forEach { pair ->
        val newGrid = testGrid.replaceAt(pair.first, pair.second, '#')
        var breaker = 0
        while (true) {
            val result = newGrid.nextStep(nextStep, null) ?: break
            nextStep = result
            breaker++
            if(breaker > 10000) {
                loopCount++
                break;
            }
        }
    }

    println(loopCount)
    println(pairs.map { it.first to it.second }.toSet().sumOf { it -> 1.toLong() })
}

private fun List<List<Char>>.nextStep(
    nextStep: Triple<Int, Int, Direction>,
    nextObstacle: Pair<Int, Int>?
): Triple<Int, Int, Direction>? {
    val (startX,startY, direction) = nextStep
    val newX = startX + direction.xChange
    val newY = startY + direction.yChange
    val nextStepChar = this.getOrNull(newX)?.getOrNull(newY)
    return if (nextStepChar != '#' && nextStepChar != null && (nextObstacle == null || nextObstacle.first != newX && nextObstacle.second != newY)) {
        Triple(newX, newY, direction)
    } else if (nextStepChar == '#'|| nextObstacle?.first == newX && nextObstacle.second == newY) {
        Triple(
            startX, startY, when (direction) {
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

private fun List<List<Char>>.findPositionOf(char: Char): Pair<Int, Int> {
    val (rows, cols) = this.size to this.first().size
    var startX = -1;
    var startY = -1;
    for (x in 0..<rows) {
        for (y in 0..<cols) {
            if (this[x][y] == char) {
                startX = x
                startY = y
            }
        }
    }

    return startX to startY
}

fun List<List<Char>>.replaceAt(x: Int, y: Int, newChar: Char): List<List<Char>> {
    return this.mapIndexed { rowIndex, row ->
        row.mapIndexed { colIndex, currentChar ->
            if (rowIndex == x && colIndex == y) newChar else currentChar
        }
    }
}
