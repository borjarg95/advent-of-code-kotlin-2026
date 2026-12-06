import kotlin.math.min


data class Forest(
    val value: List<String>
) {
    val forestHeight: Int = value.size
    val forestWidth: Int = value.maxOf { it.length }

    companion object {
        private const val TREE = '#'
    }

    fun countSquares(): Int {
        var count = 0
        for(y in 0..forestHeight) {
            for(x in 0..forestWidth) {
                val maxSquareSize = min(forestWidth - x, forestHeight - y)
                if (maxSquareSize >= 2) {
                    count += matchSubSquares(x, y, maxSize = maxSquareSize)
                }
            }
        }
        return count
    }

    private fun isWithingForest(x: Int, y: Int): Boolean {
        return x in 0 until forestWidth && y in 0 until forestHeight
    }

    private fun getValue(x: Int, y: Int): Char? {
        return if (isWithingForest(x, y)) {
            value[y][x]
        } else {
            null
        }
    }


    fun matchSubSquares(x: Int, y: Int, maxSize: Int): Int {
        var count = 0
        for (size in 2..maxSize) {
            val corners = squareCornerValues(x = x, y = y, size)
            if (corners?.all { it == TREE } == true) {
                count++
            }
        }
        return count
    }

    private fun squareCornerValues(x: Int, y: Int, size: Int): List<Char>? {
        check(size >1) { "Square size must at least 2"}
        val squareIncrement = size - 1
        return buildList {
            getValue(x, y)?.let { add(it) }
            getValue(x + squareIncrement, y)?.let { add(it) }
            getValue(x, y + squareIncrement)?.let { add(it) }
            getValue(x + squareIncrement, y + squareIncrement)?.let { add(it) }
        }.takeIf { it.size == 4 }
    }
}

// Day 3: Foggy Forest
fun main() {

    /**
     * Count the number of times that four trees occur exactly at the four corners of a grid-aligned square
     */
    fun part1(input: List<String>): Int {
        val forest = Forest(input)

        val result = forest.countSquares().also { println("part1: $it") }
        return result
    }
    fun part2(input: List<String>): Int {
        return 0
    }
    check(part1(mapLines("""
                #...#
                .....
                .....
                .....
                #...#""")) == 1)
    check(part1(mapLines("""
                .#..#
                .....
                .....
                .#..#
                .....""")) == 1)
    check(part1(mapLines("""
                .....
                .....
                .##..
                .##..
                .....""")) == 1)
    check(part1(mapLines("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#""")) == 1)

    check(part1(mapLines("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#""")) == 5)


    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()

}


private fun mapLines(string: String) = string.trimIndent().lines().map(String::trim)