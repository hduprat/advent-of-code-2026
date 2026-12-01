package aoc2026

class TestDay1 : DayTest {
    override fun test() {
        val input = FileReader.readLines(1, useExample = true)
        val day = Day1()
        val numbers = input.map { it.toInt(10) }

        println("${Colors.CYAN}===== Find most common numbers =====${Colors.NC}")
        val mostCommons = day.findThreeCommonNumbers(numbers, Day1.SortCriterion.MOST)
        this.assert(
                mostCommons.size == 3,
                "We should have 3 common numbers instead of ${mostCommons.size}"
        )
        this.assert(76 in mostCommons, "76 is not in $mostCommons")
        this.assert(57 in mostCommons, "57 is not in $mostCommons")
        this.assert(43 in mostCommons, "43 is not in $mostCommons")

        println("${Colors.GREEN}✓ Find most common numbers: DONE${Colors.NC}")

        this.testPart1(1, "186276")

        println("${Colors.CYAN}===== Find least common numbers =====${Colors.NC}")

        val leastCommons = day.findThreeCommonNumbers(numbers, Day1.SortCriterion.LEAST)
        this.assert(
                leastCommons.size == 3,
                "We should have 3 common numbers instead of ${leastCommons.size}"
        )
        this.assert(45 in leastCommons, "45 is not in $leastCommons")
        this.assert(78 in leastCommons, "78 is not in $leastCommons")
        this.assert(55 in leastCommons, "55 is not in $leastCommons")

        println("${Colors.GREEN}✓ Find least common numbers: DONE${Colors.NC}")

        this.testPart2(1, "193050")
    }
}
