import java.nio.file.Paths
import kotlin.io.path.readText


fun readInput(name: String) =
    Paths.get(
        object {}.javaClass.classLoader.getResource("$name.txt")?.toURI()
            ?: throw IllegalArgumentException("File not found: $name.txt")
    ).readText().trim()

fun readInputLines(name: String) = readInput(name).lines()
