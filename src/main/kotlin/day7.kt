fun main() {
    val input = readInputLines("07").map { line ->
        val result = line.substringBefore(":").toLong()
        val numbers = line.substringAfter(":").split(" ").drop(1).map { it.toLong() }
        result to numbers
    }

    val tasks1 = calculateSumOfPossibleLines(input, listOf("*", "+"))
    val tasks2 = calculateSumOfPossibleLines(input, listOf("*", "+", "||"))

    println(tasks1)
    println(tasks2)
}

private fun calculateSumOfPossibleLines(
    input: List<Pair<Long, List<Long>>>,
    symbols: List<String>
) = input.sumOf { line ->
    val allSymbolPlacementCombinations = generateSymbolCombinations(line.second.size, symbols)
    val attemptCalc = allSymbolPlacementCombinations.map { combination ->
        val attempt = line.second.reduceIndexed { index, acc, i ->
            when (combination.getOrNull(index - 1)) {
                "*" -> acc * i
                "+" -> acc + i
                "||" -> "${acc}$i".toLong()
                else -> acc
            }
        }
        attempt == line.first
    }.filter { it }

    if (attemptCalc.isNotEmpty()) line.first else 0
}

fun generateSymbolCombinations(numCount: Int, symbols: List<String>): List<List<String>> {
    val spaces = numCount - 1
    val combinations = mutableListOf<List<String>>()
    val maxCombination = Math.pow(symbols.size.toDouble(), spaces.toDouble()).toInt()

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