package aoc2024.day09

import common.*

fun main() {
    val input = readInput(2024, 9)

    val task1 = calculateCheckSum(input, moveWholeFiles = false)
    val task2 = calculateCheckSum(input, moveWholeFiles = true)

    println(task1)
    println(task2)
}


fun calculateCheckSum(diskMap: String, moveWholeFiles: Boolean): Long {
    val blocks = mutableListOf<Pair<Int, Int>>()

    var fileId = 0
    diskMap.map { it.digitToInt() }.forEachIndexed { index, value ->
        if (index % 2 == 0) {
            if (moveWholeFiles) {
                blocks.add(fileId to value)
            } else {
                repeat(value) { blocks.add(fileId to 1) }
            }
            fileId++
        } else {
            if (moveWholeFiles) {
                blocks.add(-1 to value)
            } else {
                repeat(value) { blocks.add(-1 to 1) }
            }
        }
    }

    return sortDiskBlocks(blocks).mapIndexed { index, id ->
        if (id == -1) 0L
        else index.toLong() * id.toLong()
    }.sum()

}

fun sortDiskBlocks(
    disk: List<Pair<Int, Int>>,
): List<Int> {
    return (disk.size - 1 downTo 0).fold(disk) { currentDisk, backwardsLastItemId ->
        moveLastItemInPlace(currentDisk, backwardsLastItemId)
    }.flatMap { fileKeyToRepeatTimes ->
        List(fileKeyToRepeatTimes.second) { fileKeyToRepeatTimes.first }
    }
}

fun moveLastItemInPlace(
    disk: List<Pair<Int, Int>>,
    currentBackwardsIndex: Int
): List<Pair<Int, Int>> {
    val result = disk.toMutableList()
    val currentBackwardsElement = disk[currentBackwardsIndex]

    if (currentBackwardsElement.first == -1)
        return disk

    val firstEnoughSpaceBlockIndex = disk.indexOfFirst {
        it.first == -1 && it.second >= currentBackwardsElement.second
    }

    if (firstEnoughSpaceBlockIndex == -1 || firstEnoughSpaceBlockIndex >= currentBackwardsIndex)
        return disk

    val fittingSpaceBlock = result[firstEnoughSpaceBlockIndex]
    result[firstEnoughSpaceBlockIndex] = currentBackwardsElement
    result[currentBackwardsIndex] = -1 to currentBackwardsElement.second

    if (fittingSpaceBlock.second > currentBackwardsElement.second) {
        val difference = fittingSpaceBlock.second - currentBackwardsElement.second
        result.add(firstEnoughSpaceBlockIndex + 1, -1 to difference)
    }

    return result
}