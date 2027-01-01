package com.idiom.catcher.android.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.unit.dp
import com.idiom.catcher.android.catalog.IdiomEntry
import com.idiom.catcher.android.translation.WordTranslator
import com.idiom.catcher.android.ui.component.BackTopBar
import com.idiom.catcher.android.ui.component.IdiomSlideCard
import com.idiom.catcher.android.ui.component.TappedWord
import com.idiom.catcher.android.ui.component.TranslationSheet
import com.idiom.catcher.android.ui.theme.textStyleRegular13
import com.idiom.catcher.android.ui.theme.textStyleRegular15
import com.idiom.catcher.android.ui.theme.textStyleSemibold17
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.favorite_description
import idiomcatcherandroid.idiomcatcher.generated.resources.swipe_hint
import idiomcatcherandroid.idiomcatcher.generated.resources.swipe_hint_dismiss
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun IdiomSlideScreen(
    title: String,
    slides: List<IdiomEntry>,
    firstSlide: Int,
    favoriteKeys: List<String>,
    onFavoriteToggle: (IdiomEntry) -> Unit,
    isSwipeHintVisible: Boolean,
    onSwipeHintDismiss: () -> Unit,
    translator: WordTranslator,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    val pagerState = rememberPagerState(initialPage = firstSlide, pageCount = { slides.size })
    var tappedWord by remember { mutableStateOf<TappedWord?>(null) }

    if (isSwipeHintVisible) {
        // Someone who has swiped does not need the hint.
        LaunchedEffect(pagerState.settledPage) {
            if (pagerState.settledPage != firstSlide) onSwipeHintDismiss()
        }
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            BackTopBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = title,
                            style = textStyleSemibold17(color = MaterialTheme.colorScheme.onSurface),
                        )
                        Text(
                            text = "${pagerState.currentPage + 1}/${slides.size}",
                            style = textStyleRegular13(color = MaterialTheme.colorScheme.onSurfaceVariant),
                        )
                    }
                },
                onBackClick = onBackClick,
                actions = {
                    val entry = slides[pagerState.currentPage]
                    val isFavorite = entry.key in favoriteKeys
                    IconToggleButton(
                        checked = isFavorite,
                        onCheckedChange = { onFavoriteToggle(entry) },
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(Res.string.favorite_description),
                            tint = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                },
            )
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 12.dp, vertical = 8.dp),
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize(),
            ) { page ->
                IdiomSlideCard(
                    idiom = slides[page].idiom,
                    tappedWord = tappedWord,
                    onWordTap = { tappedWord = it },
                    modifier = Modifier.fillMaxSize(),
                )
            }
            if (isSwipeHintVisible) {
                SwipeHint(
                    onDismiss = onSwipeHintDismiss,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(12.dp),
                )
            }
        }
    }

    tappedWord?.let {
        TranslationSheet(
            word = it.word,
            translator = translator,
            onDismiss = { tappedWord = null },
        )
    }
}

@Composable
private fun SwipeHint(onDismiss: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.inverseSurface,
        shadowElevation = 6.dp,
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, end = 4.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.swipe_hint),
                style = textStyleRegular15(color = MaterialTheme.colorScheme.inverseOnSurface),
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = onDismiss) {
                Text(
                    text = stringResource(Res.string.swipe_hint_dismiss),
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                )
            }
        }
    }
}
