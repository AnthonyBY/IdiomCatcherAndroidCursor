package com.idiom.catcher.android.translation

/** Translates English words. Languages are ML Kit codes such as "ru". */
interface WordTranslator {
    /** Languages the user can translate into, sorted by name. */
    val languages: List<TranslationLanguage>

    /**
     * The saved choice, or else the first supported non-English language of the phone.
     * Null when there is neither, so the user has to pick one.
     */
    var targetLanguage: TranslationLanguage?

    suspend fun isDownloaded(language: TranslationLanguage): Boolean

    /** Downloads the language, about 30 MB. Throws when it cannot. */
    suspend fun download(language: TranslationLanguage)

    /** Works offline, but the language must be downloaded first. */
    suspend fun translate(word: String, language: TranslationLanguage): String
}

data class TranslationLanguage(val code: String, val name: String)
