fun main() {
    val tesstGrid: List<List<Char>> = readInputLines("06").map { line ->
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
    var pairs = mutableListOf(startX to startY)
    pairs.add(startX to startY)
    while (true) {
        val result = testGrid.nextStep(startX, startY, nextStep.third) ?: break
        val (newX, newY, nextDirection) = result
        nextStep = Triple(newX, newY, nextDirection)
        startX += nextDirection.xChange
        startY += nextDirection.yChange
        pairs.add(startX to startY)
    }

    println(pairs.toSet().sumOf { 1.toInt() })


}

private fun List<List<Char>>.nextStep(startX: Int, startY: Int, direction: Direction): Triple<Int,Int, Direction>? {
    val newX = startX + direction.xChange
    val newY = startY + direction.yChange
    val nextStepChar = this.getOrNull(newX)?.getOrNull(newY)
    return if (nextStepChar != '#' && nextStepChar != null) {
        Triple(newX,  newY,  direction)
    } else if (nextStepChar == '#') {
        Triple(newX,  newY,  when (direction) {
            Direction.RIGHT -> Direction.DOWN
            Direction.DOWN -> Direction.LEFT
            Direction.LEFT -> Direction.UP
            Direction.UP -> Direction.RIGHT
            else -> direction
        })
    } else {
        null
    }
}
