package com.idiom.catcher.android.settings

/** Choices of the user that are saved on the phone. */
interface AppPreferences {
    var themeMode: ThemeMode

    /** Keys of [com.idiom.catcher.android.catalog.IdiomEntry], the newest first. */
    var favoriteKeys: List<String>

    var isSwipeHintSeen: Boolean
}

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK;

    fun isDark(isSystemDark: Boolean): Boolean = when (this) {
        SYSTEM -> isSystemDark
        LIGHT -> false
        DARK -> true
    }
}
