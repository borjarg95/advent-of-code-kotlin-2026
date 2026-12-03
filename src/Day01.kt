
fun main() {
    /**
     * Identify the tree most common IDs in the list and multiply between them
     */
    fun part1(input: List<String>): Int {
        return input.groupCountingEqual()
            .entries.sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduce { x, y -> x * y }
    }
    fun part2(input: List<String>): Int {
        return input.groupCountingEqual()
            .entries.sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce { x, y -> x * y }
    }

    // Test if implementation meets criteria from the description, like:

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
