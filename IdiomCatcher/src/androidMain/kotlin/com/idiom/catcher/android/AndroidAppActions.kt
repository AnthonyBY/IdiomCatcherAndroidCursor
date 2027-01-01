package com.idiom.catcher.android

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.widget.Toast
import com.idiom.catcher.android.settings.AppActions

class AndroidAppActions(private val activity: Activity) : AppActions {
    private val storeUrl = "https://play.google.com/store/apps/details?id=${activity.packageName}"

    override val appVersion: String by lazy {
        activity.packageManager.getPackageInfo(activity.packageName, 0).versionName.orEmpty()
    }

    override fun sendFeedback() {
        val body = "\n\n\n" +
            "App version: $appVersion\n" +
            "Device: ${Build.MANUFACTURER} ${Build.MODEL}\n" +
            "Android: ${Build.VERSION.RELEASE}"
        val uri = "mailto:$FEEDBACK_EMAIL" +
            "?subject=${Uri.encode("Idiom Catcher Android feedback")}" +
            "&body=${Uri.encode(body)}"
        // SENDTO with mailto opens email apps only.
        if (!open(Intent(Intent.ACTION_SENDTO, Uri.parse(uri)))) {
            copy(FEEDBACK_EMAIL, "No email app found. Address copied: $FEEDBACK_EMAIL")
        }
    }

    override fun shareApp() {
        val intent = Intent(Intent.ACTION_SEND)
            .setType("text/plain")
            .putExtra(
                Intent.EXTRA_TEXT,
                "I'm learning English idioms with Idiom Catcher: pictures, origins and examples. $storeUrl",
            )
        open(Intent.createChooser(intent, null))
    }

    override fun rateApp() {
        val playStore = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("market://details?id=${activity.packageName}"),
        ).setPackage("com.android.vending")
        if (!open(playStore)) openUrl(storeUrl)
    }

    override fun openPrivacyPolicy() = openUrl("https://idiomcatcher.com/privacyPolicy.html")

    override fun openTerms() = openUrl("https://idiomcatcher.com/termsAndCondition.html")

    private fun openUrl(url: String) {
        if (!open(Intent(Intent.ACTION_VIEW, Uri.parse(url)))) {
            copy(url, "No browser found. Link copied.")
        }
    }

    private fun open(intent: Intent): Boolean = try {
        activity.startActivity(intent)
        true
    } catch (e: ActivityNotFoundException) {
        false
    }

    private fun copy(text: String, message: String) {
        activity.getSystemService(ClipboardManager::class.java)
            .setPrimaryClip(ClipData.newPlainText("Idiom Catcher", text))
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show()
    }

    private companion object {
        const val FEEDBACK_EMAIL = "idiomcatcher@gmail.com"
    }
}
