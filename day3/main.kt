package aoc2026

typealias Point<T> = Pair<T, T>

typealias Sparse<T> = List<Point<T>>

class Day3 : Day {
  override val dayNumber: Int = 3

  fun toSparse(input: List<String>): Sparse<Int> {
    val result = mutableListOf<Pair<Int, Int>>()

    input.forEachIndexed { y, line ->
      line.forEachIndexed { x, c -> if (c == '#') result.add(Pair(x, y)) }
    }

    return result
  }

  fun findSquaresAt(sparse: Sparse<Int>, p: Point<Int>, alignToGrid: Boolean = false): Int {
    val (xp, yp) = p
    var count = 0

    sparse.forEach {
      val (x, y) = it

      if (y < yp) return@forEach
      if (x <= xp) return@forEach

      val dx = x - xp
      val dy = y - yp

      if (alignToGrid && dy != 0) return@forEach

      if (xp + dx to yp + dy !in sparse) return@forEach
      if (xp + dx - dy to yp + dy + dx !in sparse) return@forEach
      if (xp - dy to yp + dx !in sparse) return@forEach

      count++
    }
    return count
  }

  override fun part1(input: List<String>): String {
    val sparse = toSparse(input)
    return sparse.map { findSquaresAt(sparse, it, true) }.sum().toString()
  }

  override fun part2(input: List<String>): String {
    val sparse = toSparse(input)
    return sparse.map { findSquaresAt(sparse, it) }.sum().toString()
  }
}
