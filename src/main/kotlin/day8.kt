fun main() {
    val exampleGrid = readInputLines("08").map { line ->
        line.toCharArray().toList()
    }

    val groupedAntennaToPositions = exampleGrid.getAntennaToPositionsMap()

    val task1 = determinePossibleAntidotePositions(
        groupedAntennaToPositions,
        exampleGrid
    ).size

    val task2 = determinePossibleAntidotePositions(
        groupedAntennaToPositions,
        exampleGrid,
        requireExactDistance = false
    ).size

    println(task1)
    println(task2)
}

private fun determinePossibleAntidotePositions(
    groupedAntennaToPositions: Map<Char, List<Pair<Int, Int>>>,
    exampleGrid: List<List<Char>>,
    requireExactDistance: Boolean = true
) = groupedAntennaToPositions.map { (antenna, positions) ->
    antenna to positions.mapIndexed { index, currPoss ->
        val possibleAntiNodePositions = positions.drop(index + 1).map { nextPos ->
            val difference = nextPos.first - currPoss.first to nextPos.second - currPoss.second
            val antiDotePositions = mutableListOf<Pair<Int, Int>>()
            var positiveCheckPosition = Pair(nextPos.first + difference.first, nextPos.second + difference.second)
            var negativeCheckPosition = Pair(currPoss.first - difference.first, currPoss.second - difference.second)

            while (exampleGrid.getOrNull(negativeCheckPosition.first)
                    ?.getOrNull(negativeCheckPosition.second) != null
            ) {
                antiDotePositions.add(negativeCheckPosition)
                if (requireExactDistance) break
                negativeCheckPosition = Pair(
                    negativeCheckPosition.first - difference.first,
                    negativeCheckPosition.second - difference.second
                )
            }
            while (exampleGrid.getOrNull(positiveCheckPosition.first)
                    ?.getOrNull(positiveCheckPosition.second) != null
            ) {
                antiDotePositions.add(positiveCheckPosition)
                if (requireExactDistance) break
                positiveCheckPosition = Pair(
                    positiveCheckPosition.first + difference.first,
                    positiveCheckPosition.second + difference.second
                )
            }
            antiDotePositions
        }.flatten()
        possibleAntiNodePositions.let {
            if (requireExactDistance) possibleAntiNodePositions else possibleAntiNodePositions.plus(currPoss)
        }
    }.flatten()
}.map { it.second }.flatten().toSet()

fun List<List<Char>>.getAntennaToPositionsMap(): Map<Char, List<Pair<Int, Int>>> {
    val antennaPositions = mutableListOf<Triple<Char, Int, Int>>()
    val (rows, cols) = this.size to this.first().size
    for (x in 0..<rows) {
        for (y in 0..<cols) {
            if (this[x][y] != '.') {
                antennaPositions.add(Triple(this[x][y], x, y))
            }
        }
    }
    return antennaPositions.groupBy { it.first }
        .mapValues { (_, values) -> values.map { it.second to it.third } }
}
//............     ......X....X
//........0...     ...X....0...
//.....0......     ....X0....X.
//.......0....     ..X....0....
//....0.......     ....0....X..
//......A.....     .X....A.....
//............     ...X........
//............     X......X....
//........A...     ........A...
//.........A..     .........A..
//............     ..........X.
//............     ..........X.
