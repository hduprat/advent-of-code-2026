package aoc2026

typealias WireMap = Map<Int, Set<Int>>

class Day6 : Day {
  override val dayNumber: Int = 6

  fun toWireMap(input: List<String>): WireMap {
    val map = mutableMapOf<Int, MutableSet<Int>>()

    input.forEach { line ->
      val (key, rest) = line.split("-").let { (k, v) -> Pair(k.toInt(), v) }
      val set = rest.split(",").map { it.toInt() }.toSet()

      map.getOrPut(key) { set.toMutableSet() }.addAll(set)
      set.forEach { map.getOrPut(it) { mutableSetOf(key) }.add(key) }
    }

    return map
  }

  fun findMiddle(map: WireMap): Int {
    var tempMap = map

    while (tempMap.size > 1) {
      tempMap = tempMap.filterValues { it.size == 4 }
      tempMap =
              tempMap.mapValues { (_, valueSet) -> valueSet.filter { it in tempMap.keys }.toSet() }
    }

    return tempMap.keys.first()
  }

  override fun part1(input: List<String>): String {
    val map = toWireMap(input)

    return findMiddle(map).toString()
  }

  override fun part2(input: List<String>): String {
    return "Not implemented"
  }
}
