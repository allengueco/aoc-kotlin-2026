fun main() {
    fun part1(input: List<String>): Int {
        return input.map { Integer.parseInt(it) }.groupingBy { it }.eachCount() // Frequency map
            .entries.sortedByDescending { it.value }
            .associate { it.toPair() } // back to map
            .asIterable().take(3)
            .foldRight(1) { result, acc -> acc * result.key }
    }

    fun part2(input: List<String>): Int {
        return input.map { Integer.parseInt(it) }.groupingBy { it }.eachCount() // Frequency map
            .entries.sortedBy { it.value }
            .associate { it.toPair() } // back to map
            .asIterable().take(3)
            .foldRight(1) { result, acc -> acc * result.key }
    }

    // Test if implementation meets criteria from the description, like:
//    check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
//    val testInput = readInput("Day01_test")
//    check(part1(testInput) == 1)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
