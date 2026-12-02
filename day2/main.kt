package aoc2026

class Day2 : Day {
    override val dayNumber: Int = 2

    enum class Waypoint(val value: Int) {
        r(0),
        o(1),
        y(2),
        g(3),
        b(4),
        v(5)
    }

    private fun cycleMod(m: Int, n: Int): Int {
        if (m % n == 0) return n
        if (m % n < 0) return m % n + n
        return m % n
    }

    fun getDistanceTraveled(instruction: String): Int {
        return ("r" + instruction).windowed(2).fold(0) { acc, step: String ->
            val current = step[0].toString()
            val next = step[1].toString()

            val distance =
                    cycleMod(Waypoint.valueOf(next).value - Waypoint.valueOf(current).value, 6)

            acc + distance
        }
    }

    fun rearrangeInstructionForMaxDistance(instruction: String): String {
        val instructionChars = instruction.toCharArray()
        return instructionChars
                .sortedBy {
                    val char = it.toString()
                    if (char == "r") 0 else 6 - Waypoint.valueOf(char).value
                }
                .joinToString("")
    }

    override fun part1(input: List<String>): String {
        return getDistanceTraveled(input[0]).toString()
    }

    override fun part2(input: List<String>): String {
        val maxDistanceInstruction = rearrangeInstructionForMaxDistance(input[0])
        return getDistanceTraveled(maxDistanceInstruction).toString()
    }
}
