import kotlin.math.min


fun interface SquareCounter {
    fun count(forest: Forest): Int
}

object BruteForceSquareCounter: SquareCounter {
    override fun count(forest: Forest): Int {
        var count = 0
        for (y in 0..forest.forestHeight) {
            for (x in 0..forest.forestWidth) {
                val maxSquareSize = min(forest.forestWidth - x, forest.forestHeight - y)
                if (maxSquareSize >= 2) {
                    count += forest.matchSubSquares(x, y, maxSize = maxSquareSize)
                }
            }
        }
        return count
    }


    private fun Forest.matchSubSquares(topLeftX: Int, topLeftY: Int, maxSize: Int): Int {
        var count = 0
        for (size in 2..maxSize) {
            if (this.hasTreeCorners(topLeftX, topLeftY, size)) {
                count++
            }
        }
        return count
    }
}

/**
 * Finds all axis-aligned and rotated squares with trees at all 4 corners
 * Geometric principle: 90° 2D rotation of displacement vector (dx, dy) -> (-dy, dx)
 * Ref.: https://en.wikipedia.org/wiki/Rotation_matrix (2D rotation)
 */
object RotatedSquareCounter: SquareCounter {
    override fun count(forest: Forest): Int {
        val trees: Set<Point> = buildSet {
            for (y in 0 until forest.forestHeight) {
                for (x in 0 until forest.forestWidth) {
                    Point(x, y).takeIf(forest::isTree)?.let(::add)
                }
            }
        }
        val uniqueSquares = mutableSetOf<Set<Point>>()
        for (p1 in trees) {
            for (p2 in trees) {
                if (p1 == p2) continue
                val dx = p1.x - p2.x
                val dy = p1.y - p2.y

                val p3 = Point(p2.x - dy, p2.y + dx)
                val p4 = Point(p1.x - dy, p1.y + dx)
                if (forest.isTree(p3) && forest.isTree(p4)) {
                    uniqueSquares += setOf(p1, p2, p3, p4)
                }
            }
        }
        return uniqueSquares.size
    }
}

// Day 3: Foggy Forest
fun main() {

    /**
     * Count the number of times that four trees occur exactly at the four corners of a grid-aligned square
     */
    fun part1(input: List<String>): Int {
        val forest = Forest(input)

        val result = BruteForceSquareCounter.count(forest).also { println("part1: $it") }
        return result
    }

    /**
     * Rotated squares also count
     */
    fun part2(input: List<String>): Int {
        val forest = Forest(input)

        val result = RotatedSquareCounter.count(forest).also { println("part1: $it") }
        return result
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


    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()

}


private fun mapLines(string: String) = string.trimIndent().lines().map(String::trim)