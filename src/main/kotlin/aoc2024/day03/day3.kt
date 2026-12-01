package aoc2024.day03

import common.*

private val mulRegex = Regex("""mul\((\d+),(\d+)\)""")
private val conditionRegex = Regex("""do\(\)|don't\(\)""")

private fun sumValidMultiplications(input: String) = mulRegex.findAll(input)
    .sumOf { matchResult ->
        matchResult.groupValues.mapNotNull { it.toIntOrNull() }
            .reduce { acc, num -> acc * num }
    }

private fun sumValidMultiplicationsWithConditions(input: String): Int {
    var isEnabled = true
    var sum = 0

    var index = 0
    while (index < input.length) {
        val conditionMatch = conditionRegex.find(input, index)
        val mulMatch = mulRegex.find(input, index)

        if (conditionMatch != null && (mulMatch == null || conditionMatch.range.first < mulMatch.range.first)) {
            isEnabled = conditionMatch.value == "do()"
            index = conditionMatch.range.last + 1
        } else if (mulMatch != null && (conditionMatch == null || mulMatch.range.first < conditionMatch.range.first)) {
            if (isEnabled) {
                val (x, y) = mulMatch.destructured
                sum += x.toInt() * y.toInt()
            }
            index = mulMatch.range.last + 1
        } else {
            break
        }
    }

    return sum
}

fun main(args: Array<String>) {
    val corruptedMemory = readInput(2024, 3)
    val task1 = sumValidMultiplications(corruptedMemory)
    val task2 = sumValidMultiplicationsWithConditions(corruptedMemory)

    println(task1)
    println(task2)
}