fun main() {
    val initialStones = listOf<Long>(125,17)

    fun blink(stones: List<Long>): List<Long> {
        val newStones = mutableListOf<Long>()
        for (stone in stones) {
            when {
                stone == 0L -> newStones.add(1)
                stone.toString().length % 2 == 0 -> {
                    val digits = stone.toString()
                    val middle = digits.length / 2
                    val left = digits.substring(0, middle).toLong()
                    val right = digits.substring(middle).toLong()
                    newStones.add(left)
                    newStones.add(right)
                }
                else -> newStones.add(stone * 2024)
            }
        }
        return newStones
    }

    var stones = initialStones
    repeat(25) {
        stones = blink(stones)
    }

    println("Number of stones after 25 blinks: ${stones.size}")
}

