private data class ClawMachine(
    val aX: Int,
    val aY: Int,
    val bX: Int,
    val bY: Int,
    val prizeX: Int,
    val prizeY: Int
)

private data class Result(val aPresses: Int, val bPresses: Int, val tokens: Int)

fun main() {
    val example = listOf(
        ClawMachine(94, 34, 22, 67, 8400, 5400),
        ClawMachine(26, 66, 67, 21, 12748, 12176),
        ClawMachine(17, 86, 84, 37, 7870, 6450),
        ClawMachine(69, 23, 27, 71, 18641, 10279)
    )

    val machines = readInputLines("13").windowed(3, 4).map { line ->
        val aX = line[0].substringAfter("A: X+").substringBefore(", ")
        val aY = line[0].substringAfter(", Y+")
        val bX = line[1].substringAfter("B: X+").substringBefore(", ")
        val bY = line[1].substringAfter(", Y+")

        val prizeX = line[2].substringAfter("Prize: X=").substringBefore(", ")
        val prizeY = line[2].substringAfter(", Y=")
        ClawMachine(
            aX.toInt(),
            aY.toInt(),
            bX.toInt(),
            bY.toInt(),
            prizeX.toInt(),
            prizeY.toInt()
        )
    }

    var totalTokens = 0
    var prizesWon = 0

    for (machine in machines) {
        val result = calculateMinimumTokens(machine)
        if (result != null) {
            totalTokens += result.tokens
            prizesWon++
        }
    }

    println("Total prizes won: $prizesWon")
    println("Total tokens spent: $totalTokens")
}

private fun calculateMinimumTokens(machine: ClawMachine): Result? {
    val (aX, aY, bX, bY, prizeX, prizeY) = machine
    var minTokens: Int? = null
    var bestResult: Result? = null

    for (aPresses in 100 downTo 0) {
        for (bPresses in 100 downTo 0) {
            val currentX = prizeX - (aPresses * aX + bPresses * bX)
            val currentY = prizeY - (aPresses * aY + bPresses * bY)

            if (currentX == 0 && currentY == 0) {
                val tokens = aPresses * 3 + bPresses * 1
                if (minTokens == null || tokens < minTokens) {
                    minTokens = tokens
                    bestResult = Result(aPresses, bPresses, tokens)
                }
            }
        }
    }

    return bestResult
}

