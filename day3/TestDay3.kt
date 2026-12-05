package aoc2026

val testCase1 =
        listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#",
        )

val testCase2 =
        listOf(
                ".#..#",
                ".....",
                ".....",
                ".#..#",
                ".....",
        )

val testCase3 =
        listOf(
                ".....",
                ".....",
                ".##..",
                ".##..",
                ".....",
        )

val testCase4 =
        listOf(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
        )

val testCase5 =
        listOf(
                "#..#",
                ".##.",
                ".##.",
                "#..#",
        )

val testCase6 =
        listOf(
                "#...#",
                ".....",
                "..#.#",
                ".....",
                "#.#.#",
        )

val testCase7 =
        listOf(
                "#...#..",
                ".......",
                "..#...#",
                ".......",
                "#...#..",
                ".......",
                "..#...#",
        )

val testCase8 =
        listOf(
                ".##..",
                ".##.#",
                ".....",
                "#.##.",
                "..##.",
        )

val testCase9 =
        listOf(
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#",
        )

val testCase10 =
        listOf(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####",
        )

val testCase11 = listOf(".#...", "....#", ".....", "#....", "...#.")

val testCase12 = listOf("..#..", ".....", "#...#", ".....", "..#..")

val testCase13 =
        listOf(
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#....",
        )

val testCase14 =
        listOf(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
        )

val testCase15 =
        listOf(
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#..",
        )

val testCase16 =
        listOf(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
        )

val testCasesPart1 =
        listOf(
                testCase1 to 1,
                testCase2 to 1,
                testCase3 to 1,
                testCase4 to 1,
                testCase5 to 2,
                testCase6 to 2,
                testCase7 to 2,
                testCase8 to 2,
                testCase9 to 5,
                testCase10 to 30
        )

val testCasesPart2 =
        listOf(
                testCase1 to 1,
                testCase11 to 1,
                testCase12 to 1,
                testCase13 to 1,
                testCase14 to 6,
                testCase15 to 6,
                testCase4 to 5,
                testCase16 to 196
        )

class TestDay3 : DayTest {
  val day = Day3()

  override fun test() {
    testCasesPart1.forEach { (input, expected) ->
      val result = day.part1(input)
      this.assert(
              result == "$expected",
              "Example input should have $expected square(s), you counted $result"
      )
    }

    testCasesPart2.forEach { (input, expected) ->
      val result = day.part2(input)
      this.assert(
              result == "$expected",
              "Example input should have $expected square(s), you counted $result"
      )
    }
  }
}
