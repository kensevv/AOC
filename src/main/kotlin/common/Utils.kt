package common

import java.nio.file.Paths
import kotlin.io.path.readText

/**
 * Reads `src/main/resources/aoc<year>/day<DD>/<name>.txt`.
 * Use [name] for alternative files next to the real input, e.g. `readInput(2026, 1, "example")`.
 */
fun readInput(year: Int, day: Int, name: String = "input"): String {
    val path = "aoc$year/day%02d/$name.txt".format(day)
    return Paths.get(
        object {}.javaClass.classLoader.getResource(path)?.toURI()
            ?: throw IllegalArgumentException("File not found: $path")
    ).readText().trim()
}

fun readInputLines(year: Int, day: Int, name: String = "input") = readInput(year, day, name).lines()
