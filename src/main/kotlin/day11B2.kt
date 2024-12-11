fun main() {
    val blinks = 25L  // Number of blinks
    val initialStones = listOf<Long>(125, 17) // Example input stones
//    val initialStones = listOf<Long>(0, 7, 198844, 5687836, 58, 2478, 26475, 894)
    val result = initialStones.sumOf { oneStone(it, blinks) }
    println(result)
}

val memo = mutableMapOf<Pair<Long, Long>, Long>()

fun oneStone(stone: Long, blinks: Long): Long {
    return countStoneAfterBlinks(stone, blinks)
}

fun countStoneAfterBlinks(stone: Long, blinks: Long): Long {
    val key = Pair(stone, blinks)
    if (memo.contains(key)) return memo[key]!!

    if (blinks == 0L) {
        return 1
    }

    val result = when {
        stone == 0L -> countStoneAfterBlinks(1L, blinks - 1)
        stone.toString().length % 2 == 0 -> {
            val digits = stone.toString()
            val mid = digits.length / 2
            val left = digits.substring(0, mid).toLong()
            val right = digits.substring(mid).toLong()
            // Recursively count the number of stones for the left and right subtrees (blinks - 1)
            countStoneAfterBlinks(left, blinks - 1) + countStoneAfterBlinks(right, blinks - 1)
        }

        else -> {
            val newStone = stone * 2024
            countStoneAfterBlinks(newStone, blinks - 1)
        }
    }

    memo[key] = result
    return result
}