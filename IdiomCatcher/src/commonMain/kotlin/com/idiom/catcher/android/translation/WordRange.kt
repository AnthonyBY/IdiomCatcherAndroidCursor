package com.idiom.catcher.android.translation

/**
 * Range of the word that contains the character at [index], or null when that character
 * is not part of a word. An apostrophe inside a word belongs to it ("don't"), a hyphen does not.
 */
fun wordRangeAt(text: String, index: Int): IntRange? {
    if (!text.isWordChar(index)) return null
    var start = index
    while (text.isWordChar(start - 1)) start--
    var end = index
    while (text.isWordChar(end + 1)) end++
    return start..end
}

private fun String.isWordChar(index: Int): Boolean {
    val char = getOrNull(index) ?: return false
    if (char.isLetterOrDigit()) return true
    return (char == '\'' || char == '\u2019') &&
        getOrNull(index - 1)?.isLetterOrDigit() == true &&
        getOrNull(index + 1)?.isLetterOrDigit() == true
}
