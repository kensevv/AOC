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
    val exampleInput1 = ("029A").lines()

    val exampleResult = actualInput.sumOf {
        parseNumbersForDay21(it) * getFinalMovementsForNumber(it, 25)
    }

    println(exampleResult)
}


private fun getFinalMovementsForNumber(
    line: String,
    numberRobots: Long
): Long {
    val stepsFirstRobotOnDirectional = executeFirstRobotMovementsOnKeyPad(line)
    var result = 0L
    stepsFirstRobotOnDirectional.split("A").map { it.plus("A") }.dropLast(1).forEach { singleKeyPress ->
        result += executeRecursivelySplitByA(singleKeyPress, numberRobots)
    }
    return result
}


private fun executeFirstRobotMovementsOnKeyPad(line: String): String {
    var stepsRobot = ""
    var start = 'A'
    line.forEach { currentNumber ->
        val resultingArrows = numpadPaths[start]?.get(currentNumber)!!
        start = currentNumber
        stepsRobot = stepsRobot.plus(resultingArrows).plus('A')
    }
    return stepsRobot
}

private val cacheRobotInput = mutableMapOf<Pair<String, Long>, Long>()
private fun executeRecursivelySplitByA(startingLine: String, level: Long): Long {
    val key = Pair(startingLine, level)
    if (cacheRobotInput.contains(key)) {
        return cacheRobotInput[key]!!
    }

    if (level == 0L) return startingLine.length.toLong()

    var stepsRobot = ""
    var start = 'A'
    startingLine.forEach { currentNumber ->
        val end = currentNumber
        val resultingArrows =
            directionalPadPaths[start]?.get(end)!!
        start = end
        stepsRobot = stepsRobot.plus(resultingArrows).plus('A')
    }
    var result = 0L
    stepsRobot.split("A").map { it.plus("A") }.dropLast(1).forEach { newSplit ->
        result += executeRecursivelySplitByA(newSplit, level - 1)
    }

    cacheRobotInput[key] = result
    return result
}

