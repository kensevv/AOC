fun main() {
    val gridInput = readInputLines("10").map { line ->
        line.map { char -> char.digitToInt() }
    }
    println(sumOfTrailheadRatings(gridInput))
}

fun sumOfTrailheadRatings(map: List<List<Int>>): Int {
    val numRows = map.size
    val numCols = map[0].size
    val directions = listOf(Pair(0, 1), Pair(1, 0), Pair(0, -1), Pair(-1, 0))
    val memo = Array(numRows) { Array(numCols) { -1 } }
    var totalRating = 0

    fun countTrails(row: Int, col: Int): Int {
        if (map[row][col] == 9) return 1
        if (memo[row][col] != -1) return memo[row][col]

        var totalPaths = 0
        for ((dr, dc) in directions) {
            val newRow = row + dr
            val newCol = col + dc
            if (newRow in 0 until numRows && newCol in 0 until numCols &&
                map[newRow][newCol] == map[row][col] + 1
            ) {
                totalPaths += countTrails(newRow, newCol)
            }
        }

        memo[row][col] = totalPaths
        return totalPaths
    }

    for (r in 0 until numRows) {
        for (c in 0 until numCols) {
            if (map[r][c] == 0) {
                totalRating += countTrails(r, c)
            }
        }
    }

    return totalRating
}
