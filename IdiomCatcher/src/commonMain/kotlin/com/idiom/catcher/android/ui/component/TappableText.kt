package com.idiom.catcher.android.ui.component

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import com.idiom.catcher.android.translation.wordRangeAt

/** A word the user tapped, and where it is, so that the text can highlight it. */
data class TappedWord(val text: String, val range: IntRange) {
    val word: String get() = text.substring(range)
}

/** Text whose words can be tapped. */
@Composable
fun TappableText(
    text: String,
    style: TextStyle,
    tappedWord: TappedWord?,
    onWordTap: (TappedWord) -> Unit,
    modifier: Modifier = Modifier,
) {
    var layout by remember { mutableStateOf<TextLayoutResult?>(null) }
    val currentOnWordTap by rememberUpdatedState(onWordTap)

    val highlight = MaterialTheme.colorScheme.tertiaryContainer
    val styledText = remember(text, tappedWord, highlight) {
        buildAnnotatedString {
            append(text)
            if (tappedWord?.text == text) {
                addStyle(
                    style = SpanStyle(background = highlight),
                    start = tappedWord.range.first,
                    end = tappedWord.range.last + 1,
                )
            }
        }
    }

    Text(
        text = styledText,
        style = style,
        onTextLayout = { layout = it },
        modifier = modifier.pointerInput(text) {
            detectTapGestures { position ->
                val index = layout?.charIndexAt(position) ?: return@detectTapGestures
                val range = wordRangeAt(text, index) ?: return@detectTapGestures
                currentOnWordTap(TappedWord(text, range))
            }
        },
    )
}

/** The character drawn under [position], or null for the empty space around the text. */
private fun TextLayoutResult.charIndexAt(position: Offset): Int? {
    // This is the nearest gap between characters, so the tapped one is on either side of it.
    val offset = getOffsetForPosition(position)
    return listOf(offset, offset - 1).firstOrNull { index ->
        index in layoutInput.text.indices && getBoundingBox(index).contains(position)
    }
}
