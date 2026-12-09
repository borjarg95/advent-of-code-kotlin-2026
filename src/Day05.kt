
/* Day 5: Rhythmic Factory
[A] A=[0-9]
[*A] = multiplies the displayed number by A
[/A] = divides the displayed number by A (rounded down
[A->B] = replaces all instances of A in the displayed value with B
[oct] = replaces the value to octal numbers
[bksp] = removes righmost digit of the displayed value (if only 1 digit -> 0)
The Elves would like to know every number that they can reach with at most three button presses (starting from the screen displaying 0)
 */

private sealed interface Button {
    fun apply(current: Int): Int

    @JvmInline
    value class Append(val value: Int) : Button {
        override fun apply(current: Int): Int = if (current == 0) value else "$current$value".toInt()
    }

    @JvmInline
    value class Divide(val value: Int) : Button {
        override fun apply(current: Int): Int = current / value
    }

    @JvmInline
    value class Multiply(val times: Int) : Button {
        override fun apply(current: Int): Int = times * current
    }

    data class Replace(val from: Int, val to: Int) : Button {
        override fun apply(current: Int): Int = "$current".replace(from.toString(), to.toString()).toInt()
    }

    object Octal : Button {
        override fun apply(current: Int): Int = current.toString(8).toInt()
    }

    object Remove : Button {
        override fun apply(current: Int): Int = current / 10
    }
}
fun main() {

    fun part1(input: List<String>): Int = input.first().decodeButtons().let { sumReachable(it, maxPresses = 3)}

    fun part2(input: List<String>): Int = input.first().decodeButtons().let { sumReachable(it, upperLimit = 9999)}

    check(part1(listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")) == 4268)
    check(part2(listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")) == 35332647)

    val input = readInput("Day05")

    part1(input).println()
    part2(input).println()

}

private fun sumReachable(
    buttons: List<Button>,
    maxPresses: Int = Int.MAX_VALUE,
    upperLimit: Int = Int.MAX_VALUE
): Int {
    val visited = mutableSetOf(0)
    var currentScreens: Set<Int> = setOf(0)
    var presses = 0

    while (currentScreens.isNotEmpty() && presses < maxPresses) {
        val nextScreens = mutableSetOf<Int>()
        for (screen in currentScreens) {
            for (button in buttons) {
                val nextResult = button.apply(screen)
                if (nextResult in 0..upperLimit && visited.add(nextResult)) {
                    nextScreens.add(nextResult)
                }
            }
        }
        currentScreens = nextScreens
        presses++
    }

    return visited.sum()
}

private fun String.decodeButtons() : List<Button> {
    return this.trim().splitToSequence("[")
        .filter { "]" in it }
        .map {
            val rawButton = it.substringBefore("]").trim()
            when {
                rawButton.startsWith("*") -> Button.Multiply(rawButton.removePrefix("*").toInt())
                rawButton.startsWith("/") -> Button.Divide(rawButton.removePrefix("/").toInt())
                rawButton == "oct" -> Button.Octal
                rawButton == "bksp" -> Button.Remove
                rawButton.length == 1 -> Button.Append(rawButton.toInt())
                "->" in rawButton -> {
                    val (from, to) = rawButton.split("->", limit = 2)
                    Button.Replace(from.toInt(), to.toInt())
                }
                else -> error("Unknown button format: '$rawButton'")
            }
        }.toList()
}