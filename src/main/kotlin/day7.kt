import kotlin.math.pow

fun main() {
    val input = readInputLines("07").map { line ->
        val result = line.substringBefore(":").toLong()
        val numbers = line.substringAfter(":").split(" ").drop(1).map { it.toLong() }
        result to numbers
    }

    val tasks1 = calculatePossibleLines(input, listOf("*", "+"))
    val tasks2 = calculatePossibleLines(input, listOf("*", "+", "||"))

    println(tasks1)
    println(tasks2)
}

private fun calculatePossibleLines(
    input: List<Pair<Long, List<Long>>>,
    operators: List<String>
) = input.sumOf { line ->
    val allOperatorPlacementCombinations = generateOperatorCombinations(line.second.size, operators)
    val attemptCalc = allOperatorPlacementCombinations.map { combination ->
        val attemptResult = line.second.reduceIndexed { index, acc, i ->
            when (combination.getOrNull(index - 1)) {
                "*" -> acc * i
                "+" -> acc + i
                "||" -> "${acc}$i".toLong()
                else -> acc
            }
        }
        attemptResult == line.first
    }.contains(true)

    if (attemptCalc) line.first else 0
}

fun generateOperatorCombinations(numCount: Int, symbols: List<String>): List<List<String>> {
    val spaces = numCount - 1
    val maxCombination = symbols.size.toDouble().pow(spaces).toInt()

    val combinations = mutableListOf<List<String>>()
    for (i in 0 until maxCombination) {
        val combination = mutableListOf<String>()
        var number = i
        for (j in 0 until spaces) {
            combination.add(symbols[number % symbols.size])
            number /= symbols.size
        }
        combinations.add(combination)
    }
    return combinations
}