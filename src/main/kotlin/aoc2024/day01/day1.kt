package aoc2024.day01

import common.*
import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.math.abs


private fun solveTask1(firstList: List<Int>, secondList: List<Int>) =
    firstList.sorted().zip(secondList.sorted()) { a, b -> abs(a - b) }.sum()

private fun solveTask2(firstList: List<Int>, secondList: List<Int>) =
    firstList.sumOf { firstElement -> secondList.count { secElement -> firstElement == secElement } * firstElement }

fun main(args: Array<String>) {
    val firstToSecondList =
        readInputLines(2024, 1).map { line -> line.split("   ") }
            .let { pairs -> pairs.map { it.first().toInt() } to pairs.map { it.last().toInt() } }

    println(solveTask1(firstToSecondList.first, firstToSecondList.second))
    println(solveTask2(firstToSecondList.first, firstToSecondList.second))
}