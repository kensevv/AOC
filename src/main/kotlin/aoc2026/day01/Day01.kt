package aoc2026.day01

import common.*

private fun idCounts(input: List<String>): List<Map.Entry<Long, Int>> =
    input.filter { it.isNotBlank() }
        .groupingBy { it.trim().toLong() }
        .eachCount()
        .entries
        .sortedBy { it.value }

private fun List<Map.Entry<Long, Int>>.productOfIds(): Long = fold(1L) { product, (id, _) -> product * id }

private fun part1(input: List<String>): Long = idCounts(input).takeLast(3).productOfIds()

private fun part2(input: List<String>): Long = idCounts(input).take(3).productOfIds()

fun main() {
    val example = readInputLines(2026, 1, "example")
    check(part1(example) == 186276L)
    check(part2(example) == 193050L)

    val input = readInputLines(2026, 1)
    println(part1(input))
    println(part2(input))
}
