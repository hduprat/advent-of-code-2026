package aoc2026

class Day4 : Day {
  override val dayNumber: Int = 4

  private fun enhanceMotif(originalMotif: String, chunk: String): String {
    val paddedChunk = chunk.padEnd(originalMotif.length, '?')

    return originalMotif
            .mapIndexed { index, motifC ->
              val chunkC = paddedChunk[index]

              when {
                motifC == '?' -> chunkC
                chunkC == '?' -> motifC
                motifC == chunkC -> motifC
                else -> throw Error("Chunk is incompatible with motif")
              }
            }
            .joinToString("")
  }

  private fun findMotif(line: String, size: Int): String =
          line.chunked(size).reduce { motif, chunk -> enhanceMotif(motif, chunk) }

  private fun findMinimalMotifSize(line: String): Int {
    (1 until line.length).forEach { size ->
      try {
        findMotif(line, size).also {
          println("${Colors.GREEN}Final motif: $it (size: $size)${Colors.NC}")
        }

        return size
      } catch (e: Error) {
        // increase size by one to find a correct motif
      }
    }

    return line.length
  }

  override fun part1(input: List<String>): String {
    val instructionsPerLine = input.map(::findMinimalMotifSize)
    return instructionsPerLine.sum().toString()
  }

  override fun part2(input: List<String>): String {
    return input.joinToString("").let(::findMinimalMotifSize).toString()
  }
}
