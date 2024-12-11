fun main() {
    val input = listOf<Long>(0, 7, 198844, 5687836, 58, 2478, 25475, 894)

    val stoneCount: MutableMap<Long, Long> = input.associateWith { 1L }.toMutableMap()
    var result = 0L

    repeat(75) {
        val currentStoneCount = mutableMapOf<Long, Long>()
        var iterationAnswer = 0L

        stoneCount.forEach { (stone, count) ->
            stoneTransform(stone).forEach { newStone ->
                currentStoneCount[newStone] = currentStoneCount.getOrDefault(newStone, 0) + count
                iterationAnswer += count
            }
        }

        stoneCount.clear()
        stoneCount.putAll(currentStoneCount)
        result = iterationAnswer
    }

    println(result)
}

fun stoneTransform(stone: Long): List<Long> = when {
    stone == 0L -> listOf(1)
    stone.toString().length % 2 == 0 -> {
        val str = stone.toString()
        val mid = str.length / 2
        val r = str.substring(0, mid).toLong()
        val l = str.substring(mid).toLong()
        listOf(r, l)
    }

    else -> listOf(stone * 2024)
}
