package aoc2026

class Day5 : Day {
  override val dayNumber: Int = 5

  override fun part1(input: List<String>): String {
    val buttons: List<Button> = input[0].split(" ").map { toButton(it) }

    val sequenceCache = mutableMapOf<List<Button>, Int>(listOf<Button>() to 0)

    fun enterSequence(sequence: List<Button>): Int {
      if (sequence.isEmpty()) return 0

      val seqResult = sequenceCache.get(sequence)
      if (seqResult != null) return seqResult

      val newValue = sequence.last().press(enterSequence(sequence.dropLast(1)))
      sequenceCache.set(sequence, newValue)
      return newValue
    }

    buttons.forEach { button1 ->
      buttons.forEach { button2 ->
        buttons.forEach { button3 -> enterSequence(listOf(button1, button2, button3)) }
      }
    }

    return sequenceCache.values.toSortedSet().sum().toString()
  }

  override fun part2(input: List<String>): String {
    val buttons: List<Button> = input[0].split(" ").map { toButton(it) }
    val numberCache = mutableSetOf<Int>()

    fun pressAllButtons(value: Int) {
      if (value in numberCache) return
      if (value > 9999) return

      numberCache.add(value)

      buttons.forEach { pressAllButtons(it.press(value)) }
    }

    pressAllButtons(0)

    return numberCache.sum().toString()
  }
}
