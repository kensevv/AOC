package aoc2024.day22

import common.*

fun main() {
//    val buyers = listOf<Long>(1, 2, 3, 2024)
//    val buyers = listOf<Long>(1, 10, 100, 2024)
    val input = readInputLines(2024, 22).map { it.toLong() }

//    val resultMaps = buyers.map {
//        findBestSequence(it, 2001, mutableMapOf())
//    }

    val numberOfSecrets = 2000
    val task1 = input.sumOf { initialSecret ->
        generateNthSecret(initialSecret, numberOfSecrets)
    }
    println(task1)
    val task2 = task2(input, numberOfSecrets)
    println(task2)
}


private fun generateNthSecret(initial: Long, n: Int): Long {
    if (n == 0) return initial
    return generateNthSecret(
        nextSecret(initial), n - 1
    )
}

private fun nextSecret(secret: Long): Long {
    val moduloBy = 16777216
    var current = secret
    current = (current xor (current * 64)) % moduloBy
    current = (current xor (current / 32)) % moduloBy
    current = (current xor (current * 2048)) % moduloBy
    return current
}


private fun task2(input: List<Long>, numberOfSecrets: Int): Long {
    val totalBananasPerSequence = mutableMapOf<List<Int>, Long>()

    input.forEach { secret ->
        val prices = getLastDigitsFromAllIterations(secret, numberOfSecrets)

        val changes = prices.windowed(2, 1)
            .map { (a, b) -> b - a }

        val seenSequences = mutableSetOf<List<Int>>()

        changes.windowed(4, 1).forEachIndexed { index, sequence ->
            if (sequence !in seenSequences) {
                seenSequences.add(sequence)
                val priceAfterSequence = prices[index + 4]
                totalBananasPerSequence[sequence] =
                    totalBananasPerSequence.getOrDefault(sequence, 0) + priceAfterSequence
            }

        }
    }

    return totalBananasPerSequence.maxBy { it.value }.value
}

private fun getLastDigitsFromAllIterations(secret: Long, iterations: Int) = generateSequence(secret) { nextSecret(it) }
    .map { (it % 10).toInt() }
    .take(iterations)
    .toList()


// toq approuch ne stana shoto namiram samo za konkretni cifri ==4 sequenci
//fun findBestSequence(
//    initial: Long,
//    n: Int,
//    map: Map<Pair<Long, Boolean>, List<Long>>
//): Map<Long, List<Long>> {
//    if (n == 0) return map.filter { (key, value) ->
//        key.second && value.size == 4
//    }.mapKeys {
//        it.key.first
//    }
//
//    val currentSecretDigit = initial % 10
//
//    val nextSecret = nextSecret(initial)
//    val nextSecretDigit = nextSecret % 10
//
//    val key = currentSecretDigit to false
//
//    val currentDigitSequence = map[key] ?: emptyList()
//
//    val foundSequenceForDigit = map[key] != null
//    val digitFinalized = map[currentSecretDigit to true] != null
//
//
//    var newMap = map.toMutableMap()
//    if (foundSequenceForDigit && !digitFinalized) {
//        newMap.getOrPut(currentSecretDigit to true) { newMap[key]!!.plus(nextSecretDigit - currentSecretDigit) }
//        newMap.remove(key)
//    } else if (!digitFinalized) {
//        if (newMap[key] == null) newMap[key] = currentDigitSequence
//        newMap = newMap.mapValues { (mapKey, value) ->
//            if (mapKey.second) {
//                value
//            } else
//                value.plus(nextSecretDigit - currentSecretDigit)
//        }.toMutableMap()
//    }
//    return findBestSequence(nextSecret, n - 1, newMap)
//}