package aoc2024.day21

import common.*

fun main() {
    val actualInput = ("129A\n" +
            "176A\n" +
            "985A\n" +
            "170A\n" +
            "528A").lines()

    val exampleInput = ("029A\n" +
            "980A\n" +
            "179A\n" +
            "456A\n" +
            "379A").lines()

//    var input = exampleInput
//
//    val numericKeypadGrid = listOf(
//        "789",
//        "456",
//        "123",
//        "#0A"
//    )
//    val directionalKeypadGrid = listOf(
//        "#^A",
//        "<v>",
//    )


//    val test = getFinalMovementsForNumber("379A", numericKeypadGrid, directionalKeypadGrid)
//    println(test)
//    println(test.length)
//    val finalForNumbers = exampleInput.map {
//        val fM = getFinalMovementsForNumber(it, numericKeypadGrid, directionalKeypadGrid)
//        println(fM)
//        println("$it   ${fM.length}")
//    }

    val exampleResult = exampleInput.sumOf {
        parseNumbersForDay21(it) * getFinalMovementsForNumber(it, 3).length
    }
    val finalForNumbers = actualInput.sumOf {
        parseNumbersForDay21(it) * getFinalMovementsForNumber(it, 3).length
    }
    println(exampleResult)
    println(finalForNumbers)
//    val finalForNumbers1 = exampleInput.sumOf {
//        parseNumbers(it) * getFinalMovementsForNumber(it, 2).length
//    }

//    println(finalForNumbers1)


}

private fun getFinalMovementsForNumber(
    line: String,
    numberRobots: Int
): String {
    val stepsFirstRobotOnDirectional = executeRobotMovements(line, false)
    var result = stepsFirstRobotOnDirectional
    repeat(numberRobots - 1) {
        result = executeRobotMovements(result, true)
    }
    return result
}
//fun getFinalMovementsForNumber(
//    line: String,
//    numericKeypadGrid: List<String>,
//    directionalKeypadGrid: List<String>
//): String {
//    val stepsFirstRobotOnDirectional = executeRobotMovements(line, numericKeypadGrid, false)
////    println(stepsFirstRobotOnDirectional)
//    val stepsSecondRobotDirectional = executeRobotMovements(stepsFirstRobotOnDirectional, directionalKeypadGrid)
////    println(stepsSecondRobotDirectional)
//    return executeRobotMovements(stepsSecondRobotDirectional, directionalKeypadGrid)
//}

//private fun executeRobotMovements(line: String, grid: List<String>): String {
//    var stepsRobot = mutableListOf<Char>()
//    var start = findElem(grid, 'A')
//    line.forEach { currentNumber ->
//        val end = findElem(grid, currentNumber)
////        println("$start -> $end")
//        val (resultingArrows, endPosition) = getActualPath(grid.fastestPathSteps(start, end))
//        start = endPosition
//        stepsRobot.addAll(resultingArrows)
//        stepsRobot.add('A')
//    }
//    return stepsRobot.joinToString("")
//}

fun executeRobotMovements(line: String, directional: Boolean = true): String {
    var stepsRobot = ""
    var start = 'A'
    line.forEach { currentNumber ->
        val end = currentNumber
        val resultingArrows = if (directional) {
            directionalPadPaths[start]?.get(end)!!
        } else {
            numpadPaths[start]?.get(end)!!
        }
        start = end
        stepsRobot = stepsRobot.plus(resultingArrows).plus('A')
    }
    return stepsRobot
}

//private fun getActualPath(lastStep: BfaKeyPad): Pair<List<Char>, GridPosition> {
//    val resultingSteps = mutableListOf<Pair<Direction?, Int>>()
//    var check = lastStep
//    while (check.parent != null) {
//        resultingSteps.add(check.direction to check.step)
//        check = check.parent!!
//    }
//    return resultingSteps.sortedBy { st -> st.second }.map { it.first!!.arrow!! } to lastStep.position
//}

//private data class BfaKeyPad(
//    val position: GridPosition,
//    val step: Int,
//    val direction: Direction?,
//    val directionChangeScore: Int,
//    val parent: BfaKeyPad?
//)

//private fun List<String>.fastestPathSteps(
//    start: GridPosition,
//    end: GridPosition,
//): BfaKeyPad {
//    val directions = getDirections(start, end)
//    val initialDirection = getInitialDirection(start, end)
//    val (rows, cols) = this.size to this.first().length
//
//    val queue: PriorityQueue<BfaKeyPad> = PriorityQueue(compareBy { it.directionChangeScore })
//
//    val visited = mutableSetOf<GridPosition>()
//
//    queue.add(BfaKeyPad(start, 0, initialDirection, 0, null))
//    visited.add(start)
//
//    fun isInBounds(next: GridPosition): Boolean = next.x in 0..<rows && next.y in 0..<cols
//
//    while (queue.isNotEmpty()) {
//        val state = queue.poll()
//        val (currPos) = state
//
//        if (currPos == end) {
//            return state
//        }
//
//        for (dir in directions) {
//            val next = GridPosition(currPos.x + dir.xChange, currPos.y + dir.yChange)
//
//            if (isInBounds(next)
//                && next !in visited
//                && (this[next.x][next.y] != '#')
//            ) {
//                val changeScore = if (state.direction != null && dir != state.direction) {
//                    state.directionChangeScore + 2
//                } else {
//                    state.directionChangeScore + 1
//                }
//                queue.add(BfaKeyPad(next, state.step + 1, dir, changeScore, state))
//                visited.add(next)
//            }
//        }
//    }
//
//    throw Error("sad")
//}

//fun getDirections(start: GridPosition, end: GridPosition): List<Direction> {
//    var list = mutableListOf<Direction>()
//    if (start.x != end.x && start.y > end.y) list.add(Direction.LEFT)
//    else if (start.x != end.x && start.y < end.y) list.add(Direction.RIGHT)
//    list.add(Direction.DOWN)
//    list.add(Direction.RIGHT)
//    list.add(Direction.UP)
//    list.add(Direction.LEFT)
////    return listOf(
////        Direction.LEFT to (if (start.y > end.y) 0 else 1),    // LEFT if moving left is needed
////        Direction.DOWN to (if (start.x < end.x) 0 else 1),     // DOWN if moving down is needed
////        Direction.UP to (if (start.x > end.x) 0 else 1),      // UP if moving up is needed
////        Direction.RIGHT to (if (start.y < end.y) 0 else 1),   // RIGHT if moving right is needed
////    )
////        .sortedBy { it.second } // Sort by priority (0 means closer to target)
////        .map { it.first }       // Extract the Direction values
//    return list.distinct()
//}

//fun getInitialDirection(start: GridPosition, end: GridPosition): Direction {
//    return if (start.x == end.x && start.y > end.y) Direction.LEFT
//    else if (start.x == end.x && start.y < end.y) Direction.RIGHT
//    else if (start.y == end.y && start.x > end.x) Direction.UP
//    else if (start.y == end.y && start.x < end.x) Direction.DOWN
//    else if (start.x > end.x && start.y > end.y) Direction.LEFT
//    else Direction.DOWN
//}

//private fun findElem(grid: List<String>, char: Char): GridPosition {
//    for (row in grid.indices) {
//        for (col in grid[row].indices) {
//            if (grid[row][col] == char) return GridPosition(row, col)
//        }
//    }
//    throw Error("asdsa")
//}

fun parseNumbersForDay21(code: String): Int {
    val numericPart = code.takeWhile { it.isDigit() }
    return numericPart.toInt()
}

val numpadPaths = mapOf(
    'A' to mapOf(
        'A' to "",
        '0' to "<",
        '1' to "^<<",
        '2' to "<^",
        '3' to "^",
        '4' to "^^<<",
        '5' to "<^^",
        '6' to "^^",
        '7' to "^^^<<",
        '8' to "<^^^",
        '9' to "^^^"
    ),
    '0' to mapOf(
        'A' to ">",
        '0' to "",
        '1' to "^<",
        '2' to "^",
        '3' to "^>",
        '4' to "^^<",
        '5' to "^^",
        '6' to "^^>",
        '7' to "^^^<",
        '8' to "^^^",
        '9' to "^^^>"
    ),
    '1' to mapOf(
        'A' to ">>v",
        '0' to ">v",
        '1' to "",
        '2' to ">",
        '3' to ">>",
        '4' to "^",
        '5' to "^>",
        '6' to "^>>",
        '7' to "^^",
        '8' to "^^>",
        '9' to "^^>>"
    ),
    '2' to mapOf(
        'A' to "v>",
        '0' to "v",
        '1' to "<",
        '2' to "",
        '3' to ">",
        '4' to "<^",
        '5' to "^",
        '6' to "^>",
        '7' to "<^^",
        '8' to "^^",
        '9' to "^^>"
    ),
    '3' to mapOf(
        'A' to "v",
        '0' to "<v",
        '1' to "<<",
        '2' to "<",
        '3' to "",
        '4' to "<<^",
        '5' to "<^",
        '6' to "^",
        '7' to "<<^^",
        '8' to "<^^",
        '9' to "^^"
    ),
    '4' to mapOf(
        'A' to ">>vv",
        '0' to ">vv",
        '1' to "v",
        '2' to "v>",
        '3' to "v>>",
        '4' to "",
        '5' to ">",
        '6' to ">>",
        '7' to "^",
        '8' to "^>",
        '9' to "^>>"
    ),
    '5' to mapOf(
        'A' to "vv>",
        '0' to "vv",
        '1' to "<v",
        '2' to "v",
        '3' to "v>",
        '4' to "<",
        '5' to "",
        '6' to ">",
        '7' to "<^",
        '8' to "^",
        '9' to "^>"
    ),
    '6' to mapOf(
        'A' to "vv",
        '0' to "<vv",
        '1' to "<<v",
        '2' to "<v",
        '3' to "v",
        '4' to "<<",
        '5' to "<",
        '6' to "",
        '7' to "<<^",
        '8' to "<^",
        '9' to "^"
    ),
    '7' to mapOf(
        'A' to ">>vvv",
        '0' to ">vvv",
        '1' to "vv",
        '2' to "vv>",
        '3' to "vv>>",
        '4' to "v",
        '5' to "v>",
        '6' to "v>>",
        '7' to "",
        '8' to ">",
        '9' to ">>"
    ),
    '8' to mapOf(
        'A' to "vvv>",
        '0' to "vvv",
        '1' to "<vv",
        '2' to "vv",
        '3' to "vv>",
        '4' to "<v",
        '5' to "v",
        '6' to "v>",
        '7' to "<",
        '8' to "",
        '9' to ">"
    ),
    '9' to mapOf(
        'A' to "vvv",
        '0' to "<vvv",
        '1' to "<<vv",
        '2' to "<vv",
        '3' to "vv",
        '4' to "<<v",
        '5' to "<v",
        '6' to "v",
        '7' to "<<",
        '8' to "<",
        '9' to ""
    )
)
val directionalPadPaths = mapOf(
    '^' to mapOf(
        '^' to "",
        'A' to ">",
        '<' to "v<",
        'v' to "v",
        '>' to "v>"
    ),
    'A' to mapOf(
        '^' to "<",
        'A' to "",
        '<' to "v<<",
        'v' to "<v",
        '>' to "v"
    ),
    '<' to mapOf(
        '^' to ">^",
        'A' to ">>^",
        '<' to "",
        'v' to ">",
        '>' to ">>"
    ),
    'v' to mapOf(
        '^' to "^",
        'A' to "^>",
        '<' to "<",
        'v' to "",
        '>' to ">"
    ),
    '>' to mapOf(
        '^' to "<^",
        'A' to "^",
        '<' to "<<",
        'v' to "<",
        '>' to ""
    )
)

//<v<A>>^AvA^A<vA<AA>>^AAvA<^A>AAvA^A<vA>^AA<A>A<v<A>A>^AAAvA<^A>A
//v<<A>>^AvA^Av<<A>>^AAv<A<A>>^AAvAA^<A>Av<A^>AA<A>Av<A<A>>^AAA<Av>A^A