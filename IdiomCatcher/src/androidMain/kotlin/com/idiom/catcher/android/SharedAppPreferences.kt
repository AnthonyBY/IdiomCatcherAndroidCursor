package com.idiom.catcher.android

import android.content.Context
import com.idiom.catcher.android.settings.AppPreferences
import com.idiom.catcher.android.settings.ThemeMode

class SharedAppPreferences(context: Context) : AppPreferences {
    private val preferences =
        context.applicationContext.getSharedPreferences("app", Context.MODE_PRIVATE)

    override var themeMode: ThemeMode
        get() {
            val name = preferences.getString(KEY_THEME, null)
            return ThemeMode.entries.find { it.name == name } ?: ThemeMode.SYSTEM
        }
        set(value) {
            preferences.edit().putString(KEY_THEME, value.name).apply()
        }

    // A string set would lose the order.
    override var favoriteKeys: List<String>
        get() = preferences.getString(KEY_FAVORITES, null).orEmpty()
            .split('\n')
            .filter { it.isNotEmpty() }
        set(value) {
            preferences.edit().putString(KEY_FAVORITES, value.joinToString("\n")).apply()
        }

    override var isSwipeHintSeen: Boolean
        get() = preferences.getBoolean(KEY_SWIPE_HINT_SEEN, false)
        set(value) {
            preferences.edit().putBoolean(KEY_SWIPE_HINT_SEEN, value).apply()
        }

    private companion object {
        const val KEY_THEME = "theme"
        const val KEY_FAVORITES = "favorites"
        const val KEY_SWIPE_HINT_SEEN = "swipe_hint_seen"
    }
}
