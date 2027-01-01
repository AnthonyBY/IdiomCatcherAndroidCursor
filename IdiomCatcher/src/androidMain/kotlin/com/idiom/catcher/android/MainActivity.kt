package com.idiom.catcher.android

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    private lateinit var translator: MlKitWordTranslator

    override fun onCreate(savedInstanceState: Bundle?) {
        val preferences = SharedAppPreferences(this)
        val nightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        applySystemBars(
            isDark = preferences.themeMode.isDark(
                isSystemDark = nightMode == Configuration.UI_MODE_NIGHT_YES,
            ),
        )
        super.onCreate(savedInstanceState)
        val analytics = FirebaseAppAnalytics(this)
        val actions = AndroidAppActions(this)
        translator = MlKitWordTranslator(this)
        setContent {
            App(
                analytics = analytics,
                translator = translator,
                preferences = preferences,
                actions = actions,
                onDarkThemeChange = ::applySystemBars,
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        translator.close()
    }

    /** The user can choose a theme other than the system one, so the bar icons follow the app. */
    private fun applySystemBars(isDark: Boolean) {
        if (isDark) {
            enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            )
        } else {
            // The dark scrim applies to Android 7, which cannot draw dark navigation bar icons.
            enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.argb(0x80, 0x1B, 0x1B, 0x1B)),
            )
        }
    }
}
