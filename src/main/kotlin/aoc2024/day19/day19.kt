package aoc2024.day19

import common.*

class Trie {
    data class TrieNode(
        val children: MutableMap<Char, TrieNode> = mutableMapOf(),
        var isEndOfPattern: Boolean = false
    )

    private val root = TrieNode()
    fun insert(pattern: String) {
        var current = root
        for (char in pattern) {
            current = current.children.computeIfAbsent(char) { TrieNode() }
        }
        current.isEndOfPattern = true
    }

    fun matchesPrefix(design: String, startIndex: Int): List<Int> {
        var current = root
        val matchPositions = mutableListOf<Int>()

        for (i in startIndex..<design.length) {
            current = current.children[design[i]] ?: break
            if (current.isEndOfPattern) {
                matchPositions.add(i + 1)
            }
        }
        return matchPositions
    }
}

fun main() {
    val (towelPatterns, desiredDesigns) = parseInput(19)
    val (task1, task2) = solve(towelPatterns, desiredDesigns)
    println(task1)
    println(task2)
}

private fun solve(towelPatterns: List<String>, desiredDesigns: List<String>): Pair<Int, Long> {
    val trie = Trie()
    towelPatterns.forEach { trie.insert(it) }

    fun isDesignPossible(design: String): Boolean {
        val dp = BooleanArray(design.length + 1) { false }
        dp[0] = true

        for (i in design.indices) {
            if (!dp[i]) continue
            val matches = trie.matchesPrefix(design, i)
            for (endIndex in matches) {
                dp[endIndex] = true
            }
        }
        return dp[design.length]
    }

    fun countWaysToMakeDesign(design: String): Long {
        val dp = LongArray(design.length + 1) { 0 }
        dp[0] = 1

        for (i in design.indices) {
            if (dp[i] == 0L) continue
            val matches = trie.matchesPrefix(design, i)
            for (endIndex in matches) {
                dp[endIndex] += dp[i]
            }
        }
        return dp[design.length]
    }


    return desiredDesigns.count { isDesignPossible(it) } to desiredDesigns.sumOf { countWaysToMakeDesign(it) }
}

private fun parseInput(day: Int): Pair<List<String>, List<String>> {
    return readInputLines(2024, day)
        .first().split(",").map { it.trim() } to
            readInputLines(2024, day).drop(2)
}

