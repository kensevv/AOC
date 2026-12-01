package common

data class GridPosition(var x: Int, var y: Int)

enum class Direction(val xChange: Int, val yChange: Int, val arrow: Char? = null) {
    RIGHT(0, 1, '>'),
    DOWN(1, 0, 'v'),
    DIAGONAL_DOWN_RIGHT(1, 1),
    DIAGONAL_DOWN_LEFT(1, -1),
    LEFT(0, -1, '<'),
    UP(-1, 0, '^'),
    DIAGONAL_UP_LEFT(-1, -1),
    DIAGONAL_UP_RIGHT(-1, 1);
}
