data class Forest(
    val value: List<String>
) {
    val forestHeight: Int = value.size
    val forestWidth: Int = value.maxOf { it.length }

    companion object {
        private const val TREE = '#'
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

    fun hasTreeCorners(x: Int, y: Int, size: Int): Boolean {
        check(size >1) { "Square size must at least 2"}
        val squareIncrement = size - 1
        return isTree(x, y) &&
                isTree(x + squareIncrement, y) &&
                isTree(x, y + squareIncrement) &&
                isTree(x + squareIncrement, y + squareIncrement)
    }
    private fun isTree(x: Int, y: Int): Boolean = getValue(x, y) == TREE
    fun isTree(point: Point): Boolean = isTree(point.x, point.y)

}