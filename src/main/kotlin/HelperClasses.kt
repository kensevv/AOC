data class GridPosition(val x: Int, val y: Int)

enum class Direction(val xChange: Int, val yChange: Int) {
    RIGHT(0, 1),
    DOWN(1, 0),
    DIAGONAL_DOWN_RIGHT(1, 1),
    DIAGONAL_DOWN_LEFT(1, -1),
    LEFT(0, -1),
    UP(-1, 0),
    DIAGONAL_UP_LEFT(-1, -1),
    DIAGONAL_UP_RIGHT(-1, 1);
}
