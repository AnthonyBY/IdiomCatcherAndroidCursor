package com.idiom.catcher.android

import android.content.Context
import android.net.ConnectivityManager
import android.os.LocaleList
import com.google.android.gms.tasks.Task
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.TranslateRemoteModel
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import com.idiom.catcher.android.translation.TranslationLanguage
import com.idiom.catcher.android.translation.WordTranslator
import java.io.IOException
import java.util.Locale
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.suspendCancellableCoroutine

/** Translates on the device with ML Kit. Call [close] when done. */
class MlKitWordTranslator(context: Context) : WordTranslator, AutoCloseable {
    private val appContext = context.applicationContext
    private val preferences = appContext.getSharedPreferences("translation", Context.MODE_PRIVATE)
    private val modelManager = RemoteModelManager.getInstance()

    private var client: Translator? = null
    private var clientLanguage: TranslationLanguage? = null

    override val languages: List<TranslationLanguage> by lazy {
        TranslateLanguage.getAllLanguages()
            .filter { it != TranslateLanguage.ENGLISH }
            // The rest of the interface is in English, so the names are too.
            .map { TranslationLanguage(it, Locale.forLanguageTag(it).getDisplayLanguage(Locale.ENGLISH)) }
            .sortedBy { it.name }
    }

    override var targetLanguage: TranslationLanguage?
        get() = findLanguage(preferences.getString(KEY_LANGUAGE, null)) ?: phoneLanguage()
        set(value) {
            preferences.edit().putString(KEY_LANGUAGE, value?.code).apply()
        }

    override suspend fun isDownloaded(language: TranslationLanguage): Boolean =
        modelManager.isModelDownloaded(TranslateRemoteModel.Builder(language.code).build()).await()

    override suspend fun download(language: TranslationLanguage) {
        // Without a network ML Kit waits for one instead of failing.
        val connectivity = appContext.getSystemService(ConnectivityManager::class.java)
        if (connectivity.activeNetwork == null) throw IOException("No network")
        clientFor(language).downloadModelIfNeeded(DownloadConditions.Builder().build()).await()
    }

    override suspend fun translate(word: String, language: TranslationLanguage): String =
        clientFor(language).translate(word).await()

    override fun close() {
        client?.close()
        client = null
        clientLanguage = null
    }

    private fun clientFor(language: TranslationLanguage): Translator {
        client?.let { if (clientLanguage == language) return it }
        close()
        val options = TranslatorOptions.Builder()
            .setSourceLanguage(TranslateLanguage.ENGLISH)
            .setTargetLanguage(language.code)
            .build()
        return Translation.getClient(options).also {
            client = it
            clientLanguage = language
        }
    }

    private fun phoneLanguage(): TranslationLanguage? {
        val locales = LocaleList.getDefault()
        return (0 until locales.size()).firstNotNullOfOrNull { index ->
            // The tag, unlike Locale.language, has the current codes for Hebrew and Indonesian.
            when (val code = locales[index].toLanguageTag().substringBefore('-')) {
                "nb", "nn" -> findLanguage(TranslateLanguage.NORWEGIAN)
                "fil" -> findLanguage(TranslateLanguage.TAGALOG)
                else -> findLanguage(code)
            }
        }
    }

    private fun findLanguage(code: String?) = languages.find { it.code == code }

    private companion object {
        const val KEY_LANGUAGE = "target_language"
    }
}

private suspend fun <T> Task<T>.await(): T = suspendCancellableCoroutine { continuation ->
    addOnCompleteListener { task ->
        val exception = task.exception
        when {
            exception != null -> continuation.resumeWithException(exception)
            task.isCanceled -> continuation.cancel()
            else -> continuation.resume(task.result)
        }
    }
}
