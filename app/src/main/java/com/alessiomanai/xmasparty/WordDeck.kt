package com.alessiomanai.xmasparty

data class WordEntry(
    val word: String,
    val forbiddenWords: List<String> = emptyList(),
    val difficulty: Int = 1
)

object WordDeck {
    fun pictionary(lines: List<String>): List<WordEntry> =
        lines.asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { line ->
                val parts = line.split('|').map { it.trim() }
                require(parts.size == 2 && parts[0].isNotEmpty() && parts[1] in listOf("1", "2", "3")) {
                    "Riga Pictionary non valida: $line"
                }
                WordEntry(parts[0], difficulty = parts[1].toInt())
            }
            .toList()

    fun taboo(lines: List<String>): List<WordEntry> =
        lines.asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { line ->
                val parts = line.split('|').map { it.trim() }
                require(parts.size == 6 && parts.all { it.isNotEmpty() }) {
                    "Riga Taboo non valida: $line"
                }
                WordEntry(parts[0], parts.drop(1))
            }
            .toList()

    fun chiSono(lines: List<String>): List<WordEntry> =
        lines.asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { WordEntry(it) }
            .toList()
}
