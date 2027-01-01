package com.idiom.catcher.android.settings

/** Actions of the settings screen that open other apps. */
interface AppActions {
    val appVersion: String

    fun sendFeedback()
    fun shareApp()
    fun rateApp()
    fun openPrivacyPolicy()
    fun openTerms()
}
