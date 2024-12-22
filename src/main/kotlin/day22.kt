fun main() {
//    val buyers = listOf<Long>(1, 10, 100, 2024)
    val input = readInputLines("22").map { it.toLong() }

    val result = input.sumOf { generateNthSecret(it, 2000) }
    println(result)
}


fun generateNthSecret(initial: Long, n: Int): Long {
    if (n == 0) return initial
    return generateNthSecret(
        nextSecret(initial), n - 1
    )
}

fun nextSecret(secret: Long): Long {
    var current = secret
    current = (current xor (current * 64)) % 16777216
    current = (current xor (current / 32)) % 16777216
    current = (current xor (current * 2048)) % 16777216
    return current
}
