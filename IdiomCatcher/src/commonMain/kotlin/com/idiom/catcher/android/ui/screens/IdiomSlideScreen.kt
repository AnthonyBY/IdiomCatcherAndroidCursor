package com.idiom.catcher.android.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.unit.dp
import com.idiom.cathcer.data.model.IdiomSet
import com.idiom.catcher.android.translation.WordTranslator
import com.idiom.catcher.android.ui.component.IdiomSlideCard
import com.idiom.catcher.android.ui.component.TappedWord
import com.idiom.catcher.android.ui.component.TranslationSheet
import com.idiom.catcher.android.ui.theme.Neutral50
import com.idiom.catcher.android.ui.theme.Neutral500
import com.idiom.catcher.android.ui.theme.Neutral900
import com.idiom.catcher.android.ui.theme.textStyleRegular13
import com.idiom.catcher.android.ui.theme.textStyleSemibold17
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.back_button_description
import org.jetbrains.compose.resources.stringResource

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalFoundationApi::class,
    ExperimentalComposeUiApi::class,
)
@Composable
fun IdiomSlideScreen(
    idiomSet: IdiomSet,
    translator: WordTranslator,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    val pagerState = rememberPagerState(pageCount = { idiomSet.idioms.size })
    var tappedWord by remember { mutableStateOf<TappedWord?>(null) }

    Scaffold(
        modifier = modifier,
        containerColor = Neutral50,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = idiomSet.name,
                            style = textStyleSemibold17(color = Neutral900),
                        )
                        Text(
                            text = "${pagerState.currentPage + 1}/${idiomSet.idioms.size}",
                            style = textStyleRegular13(color = Neutral500),
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(Res.string.back_button_description),
                            tint = Neutral900,
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Neutral50,
                ),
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
                    idiom = idiomSet.idioms[page],
                    tappedWord = tappedWord,
                    onWordTap = { tappedWord = it },
                    modifier = Modifier.fillMaxSize(),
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
