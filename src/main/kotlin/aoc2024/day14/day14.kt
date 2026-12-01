package aoc2024.day14

import common.*

private data class Robot(
    val xPos: Int,
    val yPos: Int,
    val xVel: Int,
    val yVel: Int
)

private const val GRID_WIDTH = 101
private const val GRID_HEIGHT = 103

private val quadrantConditions = listOf(
    { position: GridPosition -> position.x > GRID_WIDTH / 2 && position.y > GRID_HEIGHT / 2 },
    { position: GridPosition -> position.x > GRID_WIDTH / 2 && position.y < GRID_HEIGHT / 2 },
    { position: GridPosition -> position.x < GRID_WIDTH / 2 && position.y > GRID_HEIGHT / 2 },
    { position: GridPosition -> position.x < GRID_WIDTH / 2 && position.y < GRID_HEIGHT / 2 }
)

fun main() {
    val robots: List<Robot> = parseInput(readInputLines(2024, 14))

    val task1Result = allRobotPositionsAfter(seconds = 100, robots).let { finalRobotPositions ->
        quadrantConditions.map { inQuadrantCondition ->
            finalRobotPositions.count { pos -> inQuadrantCondition(pos) }
        }.reduce { acc, count -> acc * count }
    }

    println(task1Result)

    var seconds = 0
    var matchedCount = 0
    while (true) {
        val currentPositions = allRobotPositionsAfter(seconds, robots)
        if (hasAdjacentRobotsOnOneLine(currentPositions, numberRobotsThreshold = 8)) {
            printPositions(currentPositions)
            println("SEARCH THIS: $seconds")
            matchedCount++
        }
        seconds++
        if (matchedCount == 3) break
    }
}

private fun hasAdjacentRobotsOnOneLine(robotPositions: List<GridPosition>, numberRobotsThreshold: Int): Boolean {
    robotPositions.groupBy { it.x }.forEach { (_, positions) ->
        positions.sortedBy { it.y }.forEach { currentRowPosition ->
            if ((0..numberRobotsThreshold).all { rep ->
                    positions.contains(GridPosition(currentRowPosition.x, currentRowPosition.y + rep))
                }
            ) return true
        }
    }

    return false
}

private fun allRobotPositionsAfter(seconds: Int, robots: List<Robot>): List<GridPosition> =
    robots.map { robot ->
        var x = robot.xPos + seconds * robot.xVel
        var y = robot.yPos + seconds * robot.yVel

        while (x < 0) x += GRID_WIDTH
        while (x >= GRID_WIDTH) x -= GRID_WIDTH

        while (y < 0) y += GRID_HEIGHT
        while (y >= GRID_HEIGHT) y -= GRID_HEIGHT

        GridPosition(x, y)
    }


private fun parseInput(input: List<String>): List<Robot> {
    // p=63,14 v=-55,-32
    val regex = Regex("p=(\\d+),(\\d+) v=(-?\\d+),(-?\\d+)")
    return input.map { line ->
        val (xPos, yPos, xVel, yVel) = regex.find(line)!!.destructured
        Robot(xPos.toInt(), yPos.toInt(), xVel.toInt(), yVel.toInt())
    }
}

private fun printPositions(positions: List<GridPosition>) {
    for (x in 0..<GRID_HEIGHT) {
        for (y in 0..<GRID_WIDTH) {
            val robot = positions.find { it.x == x && it.y == y }
            if (robot != null) {
                print("*")
            } else print(" ")
        }
        println()
    }
}