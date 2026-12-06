import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/$name.txt").readText().trim().lines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

fun List<String>.groupCountingEqual(): Map<Int, Int> {
    return this.map { it.toInt() }.groupingBy { it }.eachCount()
}

fun Array<Char>.distanceFromTo(from: Char, to: Char): Int {
    val origin = this.indexOf(from)
    val to = this.indexOf(to)
    val distance = (to - origin).mod(6)
    return if (distance == 0) 6 else distance
}

