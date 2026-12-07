package aoc2026

class TestDay5 : DayTest {

  override fun test() {
    // Test the buttons
    val testCases =
            listOf<Triple<String, Int, Int>>(
                    Triple("appending 3 to 0", AppendButton(3).press(0), 3),
                    Triple("appending 3 to 3", AppendButton(3).press(3), 33),
                    Triple("multiplying 11 with 0", MultiplyButton(11).press(0), 0),
                    Triple("multiplying 11 with 123", MultiplyButton(11).press(123), 1353),
                    Triple("dividing 118 with 7", DivideButton(7).press(118), 16),
                    Triple("dividing 16 with 7", DivideButton(7).press(16), 2),
                    Triple("replacing instances of 8 in 0", ReplaceButton(0, 8).press(0), 8),
                    Triple("replacing instances of 8 in 101", ReplaceButton(1, 8).press(101), 808),
                    Triple("converting 123 to octal", OctalButton().press(123), 173),
                    Triple("converting 173 to octal", OctalButton().press(173), 255),
                    Triple("removeing the rightmost digit of 26", BackspaceButton().press(26), 2),
                    Triple("removeing the rightmost digit of 2", BackspaceButton().press(2), 0),
                    Triple("removeing the rightmost digit of 0", BackspaceButton().press(0), 0),
            )

    testCases.forEach { (scenario, result, expected) ->
      this.assert(result == expected, "Expected $scenario to be $expected, got $result")
    }

    // Test part 1
    this.testPart1(5, "4268")

    // Test part 2
    this.testPart2(5, "35332647")
  }
}
