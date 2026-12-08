// Day 4: Perilous Pier
fun main() {

    fun part1(input: List<String>): Int = input.sumOf(::minInstructions)

    fun part2(input: List<String>): Int =
        input.joinToString("").trim().let(::minInstructions)


    check(part1(listOf("o??v???y")) == 5)
    check(part1(listOf("??bg?v??")) == 4)
    check(part1(listOf("??b?????")) == 1)

    check(part2(listOf("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r")) == 16)

    val input = readInput("Day04")

    part1(input).println()
    part2(input).println()

}

private fun fitsLength(barcode: String, length: Int): Boolean {
    val slots = CharArray(length) { '?' }

    for (i in barcode.indices) {
        val ch = barcode[i]
        if (ch == '?') continue

        val slot = i % length
        if (slots[slot] == '?') {
            slots[slot] = ch
        } else if (slots[slot] != ch) {
            return false
        }
    }

    return true
}

private fun minInstructions(barcode: String): Int {
    if (barcode.isEmpty()) return 0

    for (length in 1..barcode.length) {
        if (fitsLength(barcode, length)) {
            return length
        }
    }

    return barcode.length
}