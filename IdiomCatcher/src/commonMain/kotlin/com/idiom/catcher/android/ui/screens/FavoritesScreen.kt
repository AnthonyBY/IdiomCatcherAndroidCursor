package com.idiom.catcher.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.idiom.catcher.android.catalog.IdiomEntry
import com.idiom.catcher.android.ui.component.BackTopBar
import com.idiom.catcher.android.ui.component.IdiomRow
import com.idiom.catcher.android.ui.theme.textStyleRegular15
import com.idiom.catcher.android.ui.theme.textStyleSemibold17
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.favorites_empty
import idiomcatcherandroid.idiomcatcher.generated.resources.favorites_title
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun FavoritesScreen(
    favorites: List<IdiomEntry>,
    onFavoriteClick: (IdiomEntry) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            BackTopBar(
                title = {
                    Text(
                        text = stringResource(Res.string.favorites_title),
                        style = textStyleSemibold17(color = MaterialTheme.colorScheme.onSurface),
                    )
                },
                onBackClick = onBackClick,
            )
        },
    ) { padding ->
        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding).padding(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = stringResource(Res.string.favorites_empty),
                    style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurfaceVariant),
                    textAlign = TextAlign.Center,
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(favorites, key = { it.key }) { entry ->
                    IdiomRow(entry = entry, onClick = { onFavoriteClick(entry) })
                }
            }
        }
    }
}
