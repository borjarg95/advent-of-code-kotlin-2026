import java.awt.Color.orange
import java.awt.Color.red

private const val RED = 'r'
private const val ORANGE = 'o'
private const val YELLOW = 'y'
private const val GREEN = 'g'
private const val BLUE = 'b'
private const val VIOLET = 'v'
private val ORDERED_WAYPOINTS = arrayOf(RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET)
fun main() {

    /**
     * The waypoints appear in a repeating pattern of six colors: red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
     * The robot starts at a red waypoint. So, the first few waypoints look like this:
     * roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
     * moving form r->o = 1 step, from r->v = 6.
     *
     * Starting at a red waypoint, what distance would the program cause the robot to travel?
     */
    fun part1(input: List<String>): Int {
        val sequence = sequence(input)

        return sequence.zipWithNext { a, b -> distanceFromTo(from = a, to = b) }.sum()
    }
    fun part2(input: List<String>): Int {
        val rearranged = input.first().toList()
            .sortedByDescending { distanceFromTo(from = RED, to = it) }
            .joinToString("")
        return part1(listOf(rearranged))
    }

    check(part1(readInput("Day02_testA")) == 11)
    check(part1(readInput("Day02_testB")) == 30)
    check(part1(readInput("Day02_testC")) == 35)

    check(part2(listOf("rybryb")) == 32)
    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

private fun sequence(input: List<String>): String = (RED + input.first())

private fun distanceFromTo(from: Char, to: Char): Int {
    val origin = ORDERED_WAYPOINTS.indexOf(from)
    val to = ORDERED_WAYPOINTS.indexOf(to)
    val distance = (to - origin).mod(6)
    return if (distance == 0) 6 else distance
}