package com.alessiomanai.xmasparty

import org.junit.Assert.assertEquals
import org.junit.Test

class WordDeckTest {
    @Test
    fun pictionaryTrimsWordsAndIgnoresEmptyLines() {
        val result = WordDeck.pictionary(listOf(" Albero di Natale ", "", "   "))

        assertEquals(listOf(WordEntry("Albero di Natale")), result)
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
        WordDeck.taboo(listOf("RENNA|Babbo Natale"))
    }
}
