package com.alessiomanai.xmasparty

import org.junit.Assert.assertEquals
import org.junit.Test

class WordDeckTest {
    @Test
    fun pictionaryParsesWordAndDifficulty() {
        val result = WordDeck.pictionary(listOf(" Albero di Natale | 2 ", "", "   "))

        assertEquals(listOf(WordEntry("Albero di Natale", difficulty = 2)), result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun pictionaryRejectsInvalidDifficulty() {
        WordDeck.pictionary(listOf("Gatto|4"))
    }

    @Test
    fun tabooParsesWordAndForbiddenWords() {
        val result = WordDeck.taboo(
            listOf(" RENNA | Babbo Natale | slitta | volare | corna | nord ")
        )

        assertEquals(
            listOf(
                WordEntry(
                    "RENNA",
                    listOf("Babbo Natale", "slitta", "volare", "corna", "nord")
                )
            ),
            result
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun tabooRejectsInvalidRows() {
        WordDeck.taboo(listOf("RENNA|Babbo Natale|slitta|volare"))
    }

    @Test
    fun chiSonoIgnoresEmptyLines() {
        val result = WordDeck.chiSono(listOf(" Harry Potter ", "", "Yoda"))

        assertEquals(listOf(WordEntry("Harry Potter"), WordEntry("Yoda")), result)
    }
}
