package aoc2024.day13

import common.*

data class Button(val x: ULong, val y: ULong)
data class Prize(val x: ULong, val y: ULong)
data class Machine(val aButton: Button, val bButton: Button, var prize: Prize)

fun main(args: Array<String>) {
    val input = parseInput(readInput(2024, 13))

    println(solve(input, withConversionError = false))
    println(solve(input, withConversionError = true))
}

private fun solve(machines: List<Machine>, withConversionError: Boolean = false): Long {
    var tokenSum = 0L

    machines
        .forEach { machine ->
            if (withConversionError)
                machine.prize = Prize(machine.prize.x + 10000000000000uL, machine.prize.y + 10000000000000uL)

            val solution = solve2x2LinearEquation(
                machine.aButton.x.toDouble(),
                machine.bButton.x.toDouble(),
                machine.aButton.y.toDouble(),
                machine.bButton.y.toDouble(),
                machine.prize.x.toDouble(),
                machine.prize.y.toDouble()
            )

            if (solution.first % 1.0 == 0.0 && solution.second % 1.0 == 0.0)
                tokenSum += (solution.first.toULong() * 3uL + solution.second.toULong()).toLong()
        }

    return tokenSum
}

private fun solve2x2LinearEquation(
    a11: Double,
    a12: Double,
    a21: Double,
    a22: Double,
    k1: Double,
    k2: Double
): Pair<Double, Double> {
    val det = (a11 * a22 - a21 * a12)
    if (det == 0.0)
        throw ArithmeticException("Not solvable!")

    val x = (k1 * a22 - k2 * a12) / det
    val y = (k2 * a11 - k1 * a21) / det

    return Pair(x, y)
}

private fun parseInput(str: String): List<Machine> {
    val buttonRegex = "Button (.*): X\\+([0-9]*), Y\\+([0-9]*)".toRegex()
    val prizeRegex = "Prize: X=([0-9]*), Y=([0-9]*)".toRegex()
    return str.trimIndent().split("\n\n")
        .map {
            val lines = it.split("\n")
            val regexA = buttonRegex.find(lines[0])
            val buttonA =
                Button(
                    regexA!!.groups[2]!!.value.toULong(),
                    regexA.groups[3]!!.value.toULong()
                )
            val regexB = buttonRegex.find(lines[1])
            val buttonB =
                Button(
                    regexB!!.groups[2]!!.value.toULong(),
                    regexB.groups[3]!!.value.toULong()
                )
            val regexPrize = prizeRegex.find(lines[2])
            val prize =
                Prize(
                    regexPrize!!.groups[1]!!.value.toULong(),
                    regexPrize.groups[2]!!.value.toULong()
                )
            Machine(buttonA, buttonB, prize)
        }
}
