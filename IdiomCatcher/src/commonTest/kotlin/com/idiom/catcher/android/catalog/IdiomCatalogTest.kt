package com.idiom.catcher.android.catalog

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class IdiomCatalogTest {
    private fun titles(query: String) = searchIdioms(query, IdiomCatalog.entries).map { it.idiom.title }

    @Test
    fun keysAreUnique() {
        val keys = IdiomCatalog.entries.map { it.key }
        assertEquals(keys.size, keys.toSet().size)
    }

    @Test
    fun findsByKeyInOrderAndSkipsUnknown() {
        val (first, second) = IdiomCatalog.entries
        assertEquals(
            listOf(second, first),
            IdiomCatalog.find(listOf(second.key, "0/no_such_idiom", first.key)),
        )
    }

    @Test
    fun searchIgnoresCaseWordOrderAndUnfinishedWords() {
        assertTrue("Let the cat out of the bag" in titles("BAG cat"))
        assertTrue("Let the cat out of the bag" in titles("let the c"))
    }

    @Test
    fun searchMatchesWordStartsOnly() {
        assertTrue("Let the cat out of the bag" !in titles("ag"))
    }

    @Test
    fun searchPutsTitleMatchesFirst() {
        val results = searchIdioms("money", IdiomCatalog.entries)
        val isInTitle = results.map { it.idiom.title.contains("money", ignoreCase = true) }
        assertTrue(true in isInTitle && false in isInTitle)
        assertEquals(isInTitle.sortedDescending(), isInTitle)
    }

    @Test
    fun searchFindsNothingForBlankOrPunctuation() {
        assertEquals(emptyList(), titles("  "))
        assertEquals(emptyList(), titles("?!"))
    }
}
