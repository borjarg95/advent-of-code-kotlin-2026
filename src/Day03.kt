import java.time.Duration
import kotlin.math.min
import kotlin.system.measureNanoTime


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

object BranchAndPruneSquareCounter: SquareCounter {
    override fun count(forest: Forest): Int {
        var count = 0
        val maxTopY = forest.forestHeight - 2
        val maxLeftX = forest.forestWidth - 2

        for (y in 0..maxTopY) {
            val remainingRows = (forest.forestHeight - 1) - y

            for (x1 in 0..maxLeftX) {
                if (!forest.isTree(x1, y)) continue

                val remainingCols = (forest.forestWidth - 1) - x1
                val maxD = min(remainingRows, remainingCols)

                for (d in 1..maxD) {
                    val x2 = x1 + d
                    val y2 = y + d

                    if (
                        forest.isTree(x2, y) &&
                        forest.isTree(x1, y2) &&
                        forest.isTree(x2, y2)
                    ) {
                        count++
                    }
                }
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
    fun part1(input: List<String>, strategy: SquareCounter): Int {
        val forest = Forest(input)
        return strategy.count(forest)
    }

    /**
     * Rotated squares also count
     */
    fun part2(input: List<String>): Int {
        val forest = Forest(input)

        val result = RotatedSquareCounter.count(forest).also { println("part2: $it") }
        return result
    }

    check(part1(mapLines("""
                #...#
                .....
                .....
                .....
                #...#"""), BruteForceSquareCounter) == 1)
    check(part1(mapLines("""
                .#..#
                .....
                .....
                .#..#
                ....."""), BruteForceSquareCounter) == 1)
    check(part1(mapLines("""
                .....
                .....
                .##..
                .##..
                ....."""), BruteForceSquareCounter) == 1)
    check(part1(mapLines("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#"""), BruteForceSquareCounter) == 1)
    check(part1(mapLines("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#"""), BruteForceSquareCounter) == 5)
    check(part1(mapLines("""
                #...#
                .....
                .....
                .....
                #...#"""), BranchAndPruneSquareCounter) == 1)
    check(part1(mapLines("""
                .#..#
                .....
                .....
                .#..#
                ....."""), BranchAndPruneSquareCounter) == 1)
    check(part1(mapLines("""
                .....
                .....
                .##..
                .##..
                ....."""), BranchAndPruneSquareCounter) == 1)
    check(part1(mapLines("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#"""), BranchAndPruneSquareCounter) == 1)
    check(part1(mapLines("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#"""), BranchAndPruneSquareCounter) == 5)


    val input = readInput("Day03")

    measureNanoTime {
        part1(input, BranchAndPruneSquareCounter).also { println("part1: $it") }
    }.let { println("Part1: Executed ${BranchAndPruneSquareCounter.javaClass} in: ${Duration.ofNanos(it).toMillis()}ms") }

    measureNanoTime {
        part1(input, BruteForceSquareCounter).also { println("part1: $it") }
    }.let { println("Part1: executed ${BruteForceSquareCounter.javaClass} in: ${Duration.ofNanos(it).toMillis()}ms") }

    part2(input)

}


private fun mapLines(string: String) = string.trimIndent().lines().map(String::trim)