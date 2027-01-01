package com.idiom.catcher.android.catalog

/**
 * Entries where every word of [query] starts some word of the title or the meaning.
 * Matches in the title alone come first. A blank query finds nothing.
 */
fun searchIdioms(query: String, entries: List<IdiomEntry>): List<IdiomEntry> {
    val queryWords = query.searchWords()
    if (queryWords.isEmpty()) return emptyList()

    val (titleMatches, others) = entries.partition {
        it.idiom.title.searchWords().containsAllPrefixes(queryWords)
    }
    val meaningMatches = others.filter {
        "${it.idiom.title} ${it.idiom.meaning}".searchWords().containsAllPrefixes(queryWords)
    }
    return titleMatches + meaningMatches
}

private fun List<String>.containsAllPrefixes(prefixes: List<String>): Boolean =
    prefixes.all { prefix -> any { it.startsWith(prefix) } }

/** Lowercase words without apostrophes, so that "dont" finds "don't". */
private fun String.searchWords(): List<String> =
    lowercase()
        .filterNot { it == '\'' || it == '\u2019' }
        .map { if (it.isLetterOrDigit()) it else ' ' }
        .joinToString("")
        .split(' ')
        .filter { it.isNotEmpty() }
