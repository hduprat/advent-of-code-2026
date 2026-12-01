package aoc2026

class Day1 : Day {
    override val dayNumber: Int = 1

    enum class SortCriterion(val multiplier: Int) {
        MOST(-1),
        LEAST(1)
    }

    fun findThreeCommonNumbers(numbers: List<Int>, criterion: SortCriterion): List<Int> {
        val occurrencesTable = numbers.groupBy { it }.mapValues { (_, v) -> v.size }

        val commonNumbersWithOccurrences =
                occurrencesTable
                        .entries
                        .sortedBy { (_, v) -> criterion.multiplier * v }
                        .subList(0, 3)

        return commonNumbersWithOccurrences.map { (k, _) -> k }
    }

    override fun part1(input: List<String>): String {
        return findThreeCommonNumbers(input.map { it.toInt() }, SortCriterion.MOST)
                .reduce { acc: Int, n: Int -> acc * n }
                .toString()
    }

    override fun part2(input: List<String>): String {
        return findThreeCommonNumbers(input.map { it.toInt() }, SortCriterion.LEAST)
                .reduce { acc: Int, n: Int -> acc * n }
                .toString()
    }
}
