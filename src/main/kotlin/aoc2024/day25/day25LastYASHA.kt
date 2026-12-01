package aoc2024.day25

import common.*

fun main() {
    val (locks, keys) = parseInputToLocksAndKeys(readInput(2024, 25))

    val validPairs = locks.flatMap { lock ->
        keys.map { key -> keyFitsLock(lock, key) }
    }.count { it }

    println(validPairs)
}

fun keyFitsLock(lock: List<Int>, key: List<Int>): Boolean {
    return lock.zip(key).all { (lockHeight, keyHeight) -> lockHeight + keyHeight <= 5 }
}


fun parseInputToLocksAndKeys(input: String): Pair<List<List<Int>>, List<List<Int>>> {
    val splitted = input.split("\n\n")
    val locks = mutableListOf<List<Int>>()
    val keys = mutableListOf<List<Int>>()
    splitted.forEach {
        val lockOrKey = it.lines()
        if (lockOrKey.first() == "#####") {
            val lockVales = lockOrKey.drop(1)
            locks.add(countHeights(lockVales))
        }
        if (lockOrKey.first() == ".....") {
            val keyValues = lockOrKey.dropLast(1)
            keys.add(countHeights(keyValues))
        }
    }
    return Pair(locks, keys)
}

private fun countHeights(keyValues: List<String>): MutableList<Int> {
    val currentKeyResult = mutableListOf<Int>()
    for (col in keyValues[0].indices) {
        var currentColCount = 0
        for (row in keyValues.indices) {
            if (keyValues[row][col] == '#') currentColCount++
        }
        currentKeyResult.add(currentColCount)
    }
    return currentKeyResult
}
