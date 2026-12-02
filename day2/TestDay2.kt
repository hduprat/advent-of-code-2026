package aoc2026

class TestDay2 : DayTest {

    val day = Day2()

    val testCasesPart1 =
            listOf(
                    Pair("obbvb", 16),
                    Pair("roygbv", 11),
                    Pair("vbgyor", 30),
                    Pair("vvvvvv", 35),
            )

    val testCasesPart2 =
            listOf(
                    Pair("rybryb", 32),
                    Pair("vrvbvg", 33),
                    Pair("groovyyoyo", 55),
                    Pair("roygbvroygbvroygbv", 103),
            )

    override fun test() {
        testCasesPart1.forEach { (instruction, distance) ->
            val result = day.getDistanceTraveled(instruction)
            this.assert(
                    result == distance,
                    "'$instruction' should travel a distance of $distance, travelled $result instead"
            )
        }

        testCasesPart2.forEach { (instruction, distance) ->
            val result =
                    day.getDistanceTraveled(day.rearrangeInstructionForMaxDistance(instruction))
            this.assert(
                    result == distance,
                    "'$instruction' should travel a max distance of $distance, travelled $result instead"
            )
        }
    }
}
