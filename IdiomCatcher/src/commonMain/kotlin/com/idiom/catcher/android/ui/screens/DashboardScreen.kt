package com.idiom.catcher.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.idiom.cathcer.data.IdiomsDataSource
import com.idiom.cathcer.data.model.IdiomSet
import com.idiom.catcher.android.catalog.IdiomCatalog
import com.idiom.catcher.android.catalog.IdiomEntry
import com.idiom.catcher.android.catalog.searchIdioms
import com.idiom.catcher.android.ui.component.CategoryCard
import com.idiom.catcher.android.ui.component.IdiomRow
import com.idiom.catcher.android.ui.theme.textStyleBold17
import com.idiom.catcher.android.ui.theme.textStyleRegular15
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.dashboard_title
import idiomcatcherandroid.idiomcatcher.generated.resources.favorites_title
import idiomcatcherandroid.idiomcatcher.generated.resources.search_clear
import idiomcatcherandroid.idiomcatcher.generated.resources.search_nothing_found
import idiomcatcherandroid.idiomcatcher.generated.resources.search_placeholder
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_title
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun DashboardScreen(
    onIdiomSetClick: (IdiomSet) -> Unit,
    onSearchResultClick: (IdiomEntry) -> Unit,
    onFavoritesClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var query by rememberSaveable { mutableStateOf("") }
    // Outside the condition below, so that closing the search returns to the same place.
    val gridState = rememberLazyGridState()

    BackHandler(enabled = query.isNotEmpty()) { query = "" }

    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding(),
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 12.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.dashboard_title),
                style = textStyleBold17(color = MaterialTheme.colorScheme.onSurface),
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = onFavoritesClick) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = stringResource(Res.string.favorites_title),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
            IconButton(onClick = onSettingsClick) {
                Icon(
                    imageVector = Icons.Outlined.Settings,
                    contentDescription = stringResource(Res.string.settings_title),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        SearchField(
            query = query,
            onQueryChange = { query = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 4.dp, end = 16.dp, bottom = 12.dp),
        )

        if (query.isBlank()) {
            LazyVerticalGrid(
                state = gridState,
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(IdiomsDataSource.getAllIdiomSets(), key = { it.id }) { idiomSet ->
                    CategoryCard(
                        idiomSet = idiomSet,
                        onClick = { onIdiomSetClick(idiomSet) },
                    )
                }
            }
        } else {
            SearchResults(query = query, onResultClick = onSearchResultClick)
        }
    }
}

@Composable
private fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        textStyle = textStyleRegular15(color = MaterialTheme.colorScheme.onSurface),
        placeholder = {
            Text(
                text = stringResource(Res.string.search_placeholder),
                style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurfaceVariant),
            )
        },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = if (query.isEmpty()) {
            null
        } else {
            {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(Res.string.search_clear),
                    )
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        // The results update while typing, so the button only hides the keyboard.
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
    )
}

@Composable
private fun SearchResults(query: String, onResultClick: (IdiomEntry) -> Unit) {
    val results = remember(query) { searchIdioms(query, IdiomCatalog.entries) }

    if (results.isEmpty()) {
        Text(
            text = stringResource(Res.string.search_nothing_found),
            style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurfaceVariant),
            modifier = Modifier.padding(16.dp),
        )
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(results, key = { it.key }) { entry ->
                IdiomRow(entry = entry, onClick = { onResultClick(entry) })
            }
        }
    }
}
