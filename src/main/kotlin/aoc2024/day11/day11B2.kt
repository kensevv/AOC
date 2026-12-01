package aoc2024.day11

import common.*

fun main() {
    //    val initialStones = listOf<Long>(125, 17)
    val initialStones = listOf<Long>(0, 7, 198844, 5687836, 58, 2478, 25475, 894)
    val result = initialStones.sumOf {
        countStonesAfterBlinks(it, 75L)
    }
    println(result)
}

val stoneResultCache = mutableMapOf<Pair<Long, Long>, Long>()

fun countStonesAfterBlinks(stone: Long, blinks: Long): Long {
    val key = Pair(stone, blinks)
    if (stoneResultCache.contains(key)) return stoneResultCache[key]!!

    if (blinks == 0L) {
        return 1
    }

    val result = when {
        stone == 0L -> countStonesAfterBlinks(1L, blinks - 1)

        stone.toString().length % 2 == 0 -> splitStone(stone).let { (leftStone, rightStone) ->
            countStonesAfterBlinks(leftStone, blinks - 1) + countStonesAfterBlinks(rightStone, blinks - 1)
        }


        else -> countStonesAfterBlinks(stone * 2024, blinks - 1)
    }

    stoneResultCache[key] = result
    return result
}

fun splitStone(stone: Long): Pair<Long, Long> {
    val digits = stone.toString()
    val mid = digits.length / 2
    return digits.substring(0, mid).toLong() to digits.substring(mid).toLong()
}
