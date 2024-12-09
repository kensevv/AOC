fun main() {
    val input = readInput("09")

    val diskMap = "2333133121414131402" // Input your disk map here
    val task1 = calculateCheckSumTask1(input)

    val task2 = calculateCheckSumTask2(input)
    println(task1)
    println(task2)
}

fun calculateCheckSumTask1(diskMap: String): Long {
    val blocks = mutableListOf<Long>()
    var fileId = 0.toLong()

    diskMap.map { it.digitToInt() }.forEachIndexed { index, value ->
        if (index % 2 == 0) {
            repeat(value) { blocks.add(fileId) }
            fileId++
        } else {
            repeat(value) { blocks.add(-1) }
        }
    }

    return sortDiskBlocksTask1(blocks).mapIndexed { index, id ->
        if (id == (-1).toLong()) 0
        else index * id
    }.sum()
}

fun sortDiskBlocksTask1(disk: List<Long>): List<Long> {
    val result = mutableListOf<Long>()

    var backwardsId = disk.size - 1
    disk.indices.forEach { index ->

        if (disk[index] != (-1).toLong()) {
            result.add(disk[index])
        } else {
            while (disk[backwardsId] == (-1).toLong()) {
                backwardsId--
            }
            result.add(disk[backwardsId])
            backwardsId--
        }
        if (index == backwardsId) {
            return result
        }
    }
    return result
}

fun calculateCheckSumTask2(diskMap: String): Long {
    val blocks = mutableListOf<Pair<Long, Long>>()
    var fileId = 0.toLong()

    diskMap.map { it.digitToInt() }.forEachIndexed { index, value ->
        if (index % 2 == 0) {
            blocks.add(fileId to value.toLong())
            fileId++
        } else {
            blocks.add((-1).toLong() to value.toLong())
        }
    }


    return sortDiskBlocksTask2(blocks).map { pair ->
        var res = mutableListOf<Long>()
        repeat(pair.second.toInt()) {
            res.add(
                pair.first
            )
        }
        res
    }.flatten().mapIndexed { index, id ->
        if (id == (-1).toLong()) 0
        else index * id
    }.sum()

}

fun sortDiskBlocksTask2(disk: List<Pair<Long, Long>>): MutableList<Pair<Long, Long>> {
    var result = disk

    var backwardsId = disk.size - 1

    while (backwardsId > 0) {
        result = getSorted(result, backwardsId).toMutableList()
        backwardsId--
    }


    return result.toMutableList()
}

fun getSorted(disk: List<Pair<Long, Long>>, currentBackwardsIndex: Int): List<Pair<Long, Long>> {
    val result = disk.toMutableList()
    val currentBackwardsElement = disk[currentBackwardsIndex]

    if (currentBackwardsElement.first == -1L) return disk
    val enoughSpaceElemIndex = disk.indexOfFirst {
        it.first == -1L && it.second >= currentBackwardsElement.second
    }

    if (enoughSpaceElemIndex == -1 || enoughSpaceElemIndex >= currentBackwardsIndex) return disk

    val spaceElem = result[enoughSpaceElemIndex]
    result[enoughSpaceElemIndex] = currentBackwardsElement
    result[currentBackwardsIndex] = -1L to currentBackwardsElement.second

    if (spaceElem.second > currentBackwardsElement.second) {
        val difference = spaceElem.second - currentBackwardsElement.second
        result.add(enoughSpaceElemIndex + 1, -1L to difference)
    }

    return result
}