package com.idiom.catcher.android

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    private lateinit var translator: MlKitWordTranslator

    override fun onCreate(savedInstanceState: Bundle?) {
        // The app has a light theme only, so keep dark system bar icons even in system dark mode.
        // The dark scrim applies to Android 7, which cannot draw dark navigation bar icons.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.argb(0x80, 0x1B, 0x1B, 0x1B)),
        )
        super.onCreate(savedInstanceState)
        val analytics = FirebaseAppAnalytics(this)
        translator = MlKitWordTranslator(this)
        setContent {
            App(analytics, translator)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        translator.close()
    }
}
