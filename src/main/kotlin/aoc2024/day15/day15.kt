package aoc2024.day15

import common.*
import java.util.*

fun main() {
    val (inputWarehouse, moves) = parseInputPart2(15)
    val finalMap = simulateRobot(inputWarehouse, moves)
    val gpsSum = calculateGpsSumPartTwo(finalMap)
    println(gpsSum)
}

private fun simulateRobot(warehouse: Array<String>, moves: String): Array<CharArray> {
    val grid = warehouse.map { it.toCharArray() }.toTypedArray()

    val robotPos = findRobot(grid)

    moves.forEach { move ->
        when (move) {
            // pri <. > ne moje da se zaseche s druga kutiq
            '<' -> attemptMoveNormalFromPart1(robotPos, grid, Direction.LEFT)
            '>' -> attemptMoveNormalFromPart1(robotPos, grid, Direction.RIGHT)
            '^' -> attemptMovePart2(robotPos, grid, Direction.UP)
            'v' -> attemptMovePart2(robotPos, grid, Direction.DOWN)
//            else -> // skip
        }
    }

    return grid
}

private fun findRobot(grid: Array<CharArray>): GridPosition {
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == '@') return GridPosition(row, col)
        }
    }
    throw Error("asdsa")
}


private fun attemptMovePart2(robot: GridPosition, grid: Array<CharArray>, direction: Direction) {
    require(direction == Direction.UP || direction == Direction.DOWN) {
        "taq funkciq ne e za tva"
    }

    val newRow = robot.x + direction.xChange
    val newCol = robot.y + direction.yChange

    if (grid[newRow][newCol] == '#') return
    if (grid[newRow][newCol] == '.') {
        grid[newRow][newCol] = '@'
        grid[robot.x][robot.y] = '.'
        robot.x = newRow
        robot.y = newCol

        return
    }
    // grid[newRow][newCol] -> [ or ]
    // BFS - check if its possible to move; save boxes to move as : x,y, char ( [ or ] ) ; null if not possible.
    val boxesToMove = bfsIntersectingBoxes(grid, newRow, newCol, direction)
        ?: return
    moveAllIntersectingBoxesUpOrDown(grid, boxesToMove, direction)
    // move robot up / down
    grid[newRow][newCol] = '@'
    grid[robot.x][robot.y] = '.'
    robot.x = newRow
    robot.y = newCol
    // replace first moved box position next to robot with . also
    val leftOrRight = boxesToMove.find { (pos, _) ->
        pos.x == newRow && pos.y == newCol
    }?.second
    if (leftOrRight == '[') {
        grid[newRow + Direction.RIGHT.xChange][newCol + Direction.RIGHT.yChange] = '.'
    } else {
        grid[newRow + Direction.LEFT.xChange][newCol + Direction.LEFT.yChange] = '.'
    }
}

private fun bfsIntersectingBoxes(
    grid: Array<CharArray>,
    startRow: Int,
    startCol: Int,
    upOrDownDir: Direction
): List<Pair<GridPosition, Char>>? { // X,Y, [ or ]
    val (rows, cols) = grid.size to grid.first().size
    fun isInBounds(x: Int, y: Int): Boolean = x in 0..<rows && y in 0..<cols

    val visited = Array(rows) { BooleanArray(cols) }
    val queue = LinkedList<Pair<Int, Int>>()
    queue.add(Pair(startRow, startCol))
    visited[startRow][startCol] = true

    val resultBoxes: MutableList<Pair<GridPosition, Char>> = mutableListOf() // TODO ???

    while (queue.isNotEmpty()) {
        val (row, col) = queue.poll()
        resultBoxes.add(GridPosition(row, col) to grid[row][col]) // add box part, [ or ] with x,y

        val searchDirections = when (grid[row][col]) {
            '[' -> listOf(Direction.RIGHT, upOrDownDir)
            ']' -> listOf(Direction.LEFT, upOrDownDir)
            else -> listOf(upOrDownDir)
        }

        for (dir in searchDirections) {
            val newRow = row + dir.xChange
            val newCol = col + dir.yChange
            if (isInBounds(newRow, newCol)
                && !visited[newRow][newCol]
                && (grid[newRow][newCol] == '[' || grid[newRow][newCol] == ']')
            ) {
                visited[newRow][newCol] = true
                queue.add(Pair(newRow, newCol))
            } else if (isInBounds(newRow, newCol)
                && !visited[newRow][newCol]
                && grid[newRow][newCol] == '#'
            ) {
                return null
            }
        }
    }
    return resultBoxes
}

private fun moveAllIntersectingBoxesUpOrDown(
    grid: Array<CharArray>,
    boxesToMove: List<Pair<GridPosition, Char>>,
    direction: Direction
) {
    val sortedByRowBoxes = if (direction == Direction.UP) {
        boxesToMove.sortedBy { it.first.x }
    } else boxesToMove.sortedByDescending { it.first.x }

    sortedByRowBoxes.forEach { (position, symbol) ->
        val newBoxPositionX = position.x + direction.xChange
        val newBoxPositionY = position.y + direction.yChange

        grid[newBoxPositionX][newBoxPositionY] = symbol
        grid[position.x][position.y] = '.'
    }
}

private fun attemptMoveNormalFromPart1(robot: GridPosition, grid: Array<CharArray>, direction: Direction) {
    require(direction == Direction.LEFT || direction == Direction.RIGHT) {
        "taq funkciq ne e za tva"
    }

    val newRow = robot.x + direction.xChange
    val newCol = robot.y + direction.yChange

    if (grid[newRow][newCol] == '#') return

    if (grid[newRow][newCol] == '[' || grid[newRow][newCol] == ']') {
        var nextNotBoxX = newRow
        var nextNotBoxY = newCol
        while (grid[nextNotBoxX][nextNotBoxY] == '[' || grid[nextNotBoxX][nextNotBoxY] == ']') {
            nextNotBoxX += direction.xChange
            nextNotBoxY += direction.yChange
        }

        if (grid[nextNotBoxX][nextNotBoxY] == '#') {
            return
        } else if (grid[nextNotBoxX][nextNotBoxY] == '.') {
            nextNotBoxX = newRow
            nextNotBoxY = newCol
            var replacingSymbol = '@'
            while (grid[nextNotBoxX][nextNotBoxY] == '[' || grid[nextNotBoxX][nextNotBoxY] == ']') {
                val newSymbol = grid[nextNotBoxX][nextNotBoxY]
                grid[nextNotBoxX][nextNotBoxY] = replacingSymbol
                replacingSymbol = newSymbol
                nextNotBoxX += direction.xChange
                nextNotBoxY += direction.yChange
            }
            grid[nextNotBoxX][nextNotBoxY] = replacingSymbol
            grid[newRow][newCol] = '@'
            grid[robot.x][robot.y] = '.'
            robot.x = newRow
            robot.y = newCol
        }

    } else if (grid[newRow][newCol] == '.') {
        grid[newRow][newCol] = '@'
        grid[robot.x][robot.y] = '.'
        robot.x = newRow
        robot.y = newCol
    }
}


private fun calculateGpsSumPartTwo(grid: Array<CharArray>): Int {
    var sum = 0
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == '[') {
                sum += 100 * row + col
            }
        }
    }
    return sum
}


private fun parseInputPart2(day: Int): Pair<Array<String>, String> {
    val inputLines = readInputLines(2024, day)

    val warehouse = inputLines.filter {
        it.startsWith('#')
    }.map {
        it.replace("#", "##")
            .replace("O", "[]")
            .replace(".", "..")
            .replace("@", "@.")
    }.toTypedArray()

    val moves = inputLines.filter { !it.startsWith('#') }.drop(1).joinToString {
        it
    }

    return warehouse to moves
}

