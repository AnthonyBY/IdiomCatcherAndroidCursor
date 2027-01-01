package com.idiom.catcher.android.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.idiom.catcher.android.translation.TranslationLanguage
import com.idiom.catcher.android.translation.WordTranslator
import com.idiom.catcher.android.ui.theme.textStyleBold28
import com.idiom.catcher.android.ui.theme.textStyleRegular15
import com.idiom.catcher.android.ui.theme.textStyleSemibold17
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.google_translate_attribution
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_attribution
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_change_language
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_choose_language
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_download
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_download_needed
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_downloading
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_failed
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_retry
import kotlin.coroutines.cancellation.CancellationException
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

private sealed interface TranslationState {
    data object Loading : TranslationState
    data object DownloadNeeded : TranslationState
    data object Downloading : TranslationState
    data class Translated(val text: String) : TranslationState
    data object Failed : TranslationState
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TranslationSheet(
    word: String,
    translator: WordTranslator,
    onDismiss: () -> Unit,
) {
    var language by remember { mutableStateOf(translator.targetLanguage) }
    var isChoosingLanguage by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        val target = language
        if (target == null || isChoosingLanguage) {
            LanguagePicker(
                languages = translator.languages,
                onSelect = {
                    translator.targetLanguage = it
                    language = it
                    isChoosingLanguage = false
                },
            )
        } else {
            Translation(
                word = word,
                language = target,
                translator = translator,
                onChangeLanguage = { isChoosingLanguage = true },
            )
        }
    }
}

@Composable
private fun Translation(
    word: String,
    language: TranslationLanguage,
    translator: WordTranslator,
    onChangeLanguage: () -> Unit,
) {
    // Downloading uses about 30 MB of the user's data, so it starts only from the button.
    var isDownloadAllowed by remember(language) { mutableStateOf(false) }
    var attempt by remember { mutableIntStateOf(0) }

    val state by produceState<TranslationState>(
        TranslationState.Loading,
        word,
        language,
        isDownloadAllowed,
        attempt,
    ) {
        value = TranslationState.Loading
        try {
            if (!translator.isDownloaded(language)) {
                if (!isDownloadAllowed) {
                    value = TranslationState.DownloadNeeded
                    return@produceState
                }
                value = TranslationState.Downloading
                translator.download(language)
            }
            value = TranslationState.Translated(translator.translate(word, language))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            value = TranslationState.Failed
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = word, style = textStyleSemibold17(color = MaterialTheme.colorScheme.onSurfaceVariant))

        when (val current = state) {
            TranslationState.Loading -> CircularProgressIndicator(Modifier.size(28.dp))

            TranslationState.DownloadNeeded -> {
                Text(
                    text = stringResource(Res.string.translation_download_needed, language.name),
                    style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurface),
                )
                Button(onClick = { isDownloadAllowed = true }) {
                    Text(stringResource(Res.string.translation_download))
                }
            }

            TranslationState.Downloading -> Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CircularProgressIndicator(Modifier.size(28.dp))
                Text(
                    text = stringResource(Res.string.translation_downloading, language.name),
                    style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurface),
                )
            }

            is TranslationState.Translated -> {
                Text(text = current.text, style = textStyleBold28(color = MaterialTheme.colorScheme.onSurface))
                // Google requires this unaltered badge next to every translation:
                // https://docs.cloud.google.com/translate/attribution
                Image(
                    painter = painterResource(Res.drawable.google_translate_attribution),
                    contentDescription = stringResource(Res.string.translation_attribution),
                    // The badge has dark letters, so the dark theme needs a white background too.
                    modifier = Modifier
                        .background(Color.White, RoundedCornerShape(4.dp))
                        .padding(4.dp)
                        .size(width = 176.dp, height = 16.dp),
                )
            }

            TranslationState.Failed -> {
                Text(
                    text = stringResource(Res.string.translation_failed),
                    style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurface),
                )
                Button(onClick = { attempt++ }) {
                    Text(stringResource(Res.string.translation_retry))
                }
            }
        }

        TextButton(onClick = onChangeLanguage) {
            Text(stringResource(Res.string.translation_change_language, language.name))
        }
    }
}

@Composable
private fun LanguagePicker(
    languages: List<TranslationLanguage>,
    onSelect: (TranslationLanguage) -> Unit,
) {
    Column {
        Text(
            text = stringResource(Res.string.translation_choose_language),
            style = textStyleSemibold17(color = MaterialTheme.colorScheme.onSurface),
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
        )
        LazyColumn(modifier = Modifier.heightIn(max = 420.dp)) {
            items(languages, key = { it.code }) { language ->
                Text(
                    text = language.name,
                    style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(language) }
                        .padding(horizontal = 24.dp, vertical = 14.dp),
                )
            }
        }
    }
}
