package aoc2026

import kotlin.repeat

abstract class Button {
  abstract fun press(value: Int): Int
}

class AppendButton(val argument: Int) : Button() {
  val argMultiplier = ("1" + "0".repeat(argument.toString().length)).toInt()

  override fun press(value: Int): Int = value * argMultiplier + argument
}

class MultiplyButton(val argument: Int) : Button() {
  override fun press(value: Int): Int = value * argument
}

class DivideButton(val argument: Int) : Button() {
  override fun press(value: Int): Int = value / argument
}

class ReplaceButton(val from: Int, val to: Int) : Button() {
  override fun press(value: Int): Int =
          value.toString().replace(from.toString(), to.toString()).toInt()
}

class OctalButton() : Button() {
  override fun press(value: Int): Int {
    var n = value
    var octalString = (n % 8).toString()

    while (n >= 8) {
      n /= 8
      octalString = (n % 8).toString() + octalString
    }

    return octalString.toInt()
  }
}

class BackspaceButton() : Button() {
  override fun press(value: Int): Int = value / 10
}

class NoEffectButton(): Button() {
  override fun press(value: Int): Int = value
}

val regexToButton: List<Pair<Regex, (MatchResult.Destructured) -> Button>> =
        listOf(
                """\[(\d+)\]""".toRegex() to {(value): MatchResult.Destructured -> AppendButton(value.toInt())},
                """\[\*(\d+)\]""".toRegex() to {(value): MatchResult.Destructured -> MultiplyButton(value.toInt())},
                """\[/(\d+)\]""".toRegex() to {(value): MatchResult.Destructured -> DivideButton(value.toInt())},
                """\[(\d+)->(\d+)\]""".toRegex() to {(from, to): MatchResult.Destructured -> ReplaceButton(from.toInt(), to.toInt())},
                """\[oct\]""".toRegex() to {OctalButton()},
                """\[bksp\]""".toRegex() to {BackspaceButton()},
        )

fun toButton(str: String): Button {
  regexToButton.forEach { (regex, generateButton) -> 
    val match = regex.find(str)
    if (match != null) return generateButton(match.destructured)
  }
  return NoEffectButton()
}