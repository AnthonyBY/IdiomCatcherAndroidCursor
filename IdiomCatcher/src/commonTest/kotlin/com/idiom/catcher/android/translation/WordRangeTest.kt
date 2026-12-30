package com.idiom.catcher.android.translation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WordRangeTest {
    private fun wordAt(text: String, index: Int) = wordRangeAt(text, index)?.let(text::substring)

    @Test
    fun findsWordFromAnyOfItsLetters() {
        val text = "Let the cat out"
        assertEquals("Let", wordAt(text, 0))
        assertEquals("cat", wordAt(text, 8))
        assertEquals("cat", wordAt(text, 10))
        assertEquals("out", wordAt(text, text.lastIndex))
    }

    @Test
    fun ignoresSpacesPunctuationAndOutOfRange() {
        assertNull(wordAt("a cat.", 1))
        assertNull(wordAt("a cat.", 5))
        assertNull(wordAt("cat", 3))
        assertNull(wordAt("cat", -1))
        assertNull(wordAt("", 0))
    }

    @Test
    fun keepsApostropheInsideWordOnly() {
        assertEquals("don't", wordAt("I don't", 5))
        assertEquals("don\u2019t", wordAt("don\u2019t", 4))
        assertEquals("cat", wordAt("a 'cat' here", 4))
        assertNull(wordAt("a 'cat' here", 2))
    }

    @Test
    fun splitsHyphenatedWords() {
        assertEquals("bull", wordAt("Cock-and-bull story", 10))
    }
}
