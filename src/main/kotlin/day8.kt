fun main() {
    val exampleGrid = readInputLines("08").map { line ->
        line.toCharArray().toList()
    }

    val groupedAntennaToPositions = exampleGrid.getAntennaToPositionsMap()

    val task1 = determinePossibleAntidotePositions(
        groupedAntennaToPositions,
        exampleGrid,
        requireExactDistance = true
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
    groupedAntennaToPositions: Map<Char, List<GridPosition>>,
    exampleGrid: List<List<Char>>,
    requireExactDistance: Boolean = true
) = groupedAntennaToPositions.map { (_, positions) ->
    positions.mapIndexed { index, currAntennaPoss ->
        val possibleAntiNodePositions = positions.drop(index + 1).map { nextAntennaPos ->
            val antiNodePositions = mutableListOf<GridPosition>()

            val difference = nextAntennaPos.x - currAntennaPoss.x to nextAntennaPos.y - currAntennaPoss.y
            var positiveCheckPosition =
                GridPosition(nextAntennaPos.x + difference.first, nextAntennaPos.y + difference.second)
            var negativeCheckPosition =
                GridPosition(currAntennaPoss.x - difference.first, currAntennaPoss.y - difference.second)

            while (exampleGrid.getOrNull(negativeCheckPosition.x)?.getOrNull(negativeCheckPosition.y) != null) {
                antiNodePositions.add(negativeCheckPosition)
                if (requireExactDistance) break
                negativeCheckPosition = GridPosition(
                    negativeCheckPosition.x - difference.first,
                    negativeCheckPosition.y - difference.second
                )
            }
            while (exampleGrid.getOrNull(positiveCheckPosition.x)?.getOrNull(positiveCheckPosition.y) != null) {
                antiNodePositions.add(positiveCheckPosition)
                if (requireExactDistance) break
                positiveCheckPosition = GridPosition(
                    positiveCheckPosition.x + difference.first,
                    positiveCheckPosition.y + difference.second
                )
            }
            antiNodePositions
        }.flatten()
        possibleAntiNodePositions.let {
            if (requireExactDistance) possibleAntiNodePositions else possibleAntiNodePositions.plus(currAntennaPoss)
        }
    }.flatten()
}.flatten().toSet()

fun List<List<Char>>.getAntennaToPositionsMap(): Map<Char, List<GridPosition>> {
    val antennaPositions = mutableListOf<Pair<Char, GridPosition>>()
    val (rows, cols) = this.size to this.first().size
    for (x in 0..<rows) {
        for (y in 0..<cols) {
            if (this[x][y] != '.') {
                antennaPositions.add(Pair(this[x][y], GridPosition(x, y)))
            }
        }
    }
    return antennaPositions.groupBy { it.first }
        .mapValues { (_, values) -> values.map { it.second } }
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
