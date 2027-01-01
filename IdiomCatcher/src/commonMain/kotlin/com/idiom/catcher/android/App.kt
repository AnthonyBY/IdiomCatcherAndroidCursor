package com.idiom.catcher.android

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.idiom.catcher.android.catalog.IdiomCatalog
import com.idiom.catcher.android.catalog.IdiomEntry
import com.idiom.catcher.android.catalog.entries
import com.idiom.catcher.android.settings.AppActions
import com.idiom.catcher.android.settings.AppPreferences
import com.idiom.catcher.android.translation.WordTranslator
import com.idiom.catcher.android.ui.screens.DashboardScreen
import com.idiom.catcher.android.ui.screens.FavoritesScreen
import com.idiom.catcher.android.ui.screens.IdiomSlideScreen
import com.idiom.catcher.android.ui.screens.SettingsScreen
import com.idiom.catcher.android.ui.theme.IdiomCatcherTheme
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.favorites_title
import org.jetbrains.compose.resources.stringResource

private enum class Section { DASHBOARD, FAVORITES, SETTINGS }

@Composable
fun App(
    analytics: Analytics,
    translator: WordTranslator,
    preferences: AppPreferences,
    actions: AppActions,
    onDarkThemeChange: (Boolean) -> Unit,
) {
    var themeMode by remember { mutableStateOf(preferences.themeMode) }
    val isDark = themeMode.isDark(isSystemDark = isSystemInDarkTheme())
    LaunchedEffect(isDark) {
        onDarkThemeChange(isDark)
    }

    IdiomCatcherTheme(isDark = isDark) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            var favoriteKeys by remember { mutableStateOf(preferences.favoriteKeys) }
            var isSwipeHintVisible by remember { mutableStateOf(!preferences.isSwipeHintSeen) }

            var section by rememberSaveable { mutableStateOf(Section.DASHBOARD) }
            // The slides keep the keys they were opened with. Otherwise a card would disappear
            // from under the user's finger when they remove it from the favorites.
            var slideKeys by rememberSaveable { mutableStateOf<List<String>?>(null) }
            var firstSlide by rememberSaveable { mutableIntStateOf(0) }

            fun openSlides(entries: List<IdiomEntry>, first: IdiomEntry? = null) {
                slideKeys = entries.map { it.key }
                firstSlide = entries.indexOf(first).coerceAtLeast(0)
            }

            val slides = remember(slideKeys) { IdiomCatalog.find(slideKeys.orEmpty()) }

            val screenName = when {
                slides.isNotEmpty() && section == Section.FAVORITES -> "favorite_idioms"
                slides.isNotEmpty() -> "idiom_set"
                else -> section.name.lowercase()
            }
            LaunchedEffect(screenName) {
                analytics.screenView(screenName)
            }

            // Keeps the scroll position and the search text while another screen is open.
            val stateHolder = rememberSaveableStateHolder()

            if (slides.isNotEmpty()) {
                IdiomSlideScreen(
                    title = if (section == Section.FAVORITES) {
                        stringResource(Res.string.favorites_title)
                    } else {
                        slides.first().idiomSet.name
                    },
                    slides = slides,
                    firstSlide = firstSlide,
                    favoriteKeys = favoriteKeys,
                    onFavoriteToggle = { entry ->
                        favoriteKeys = if (entry.key in favoriteKeys) {
                            favoriteKeys - entry.key
                        } else {
                            listOf(entry.key) + favoriteKeys
                        }
                        preferences.favoriteKeys = favoriteKeys
                    },
                    isSwipeHintVisible = isSwipeHintVisible,
                    onSwipeHintDismiss = {
                        isSwipeHintVisible = false
                        preferences.isSwipeHintSeen = true
                    },
                    translator = translator,
                    onBackClick = { slideKeys = null },
                    modifier = Modifier.fillMaxSize(),
                )
            } else {
                stateHolder.SaveableStateProvider(section.name) {
                    when (section) {
                        Section.DASHBOARD -> DashboardScreen(
                            onIdiomSetClick = {
                                analytics.idiomSetOpened(it)
                                openSlides(it.entries())
                            },
                            onSearchResultClick = { openSlides(it.idiomSet.entries(), first = it) },
                            onFavoritesClick = { section = Section.FAVORITES },
                            onSettingsClick = { section = Section.SETTINGS },
                            modifier = Modifier.fillMaxSize(),
                        )

                        Section.FAVORITES -> {
                            val favorites = remember(favoriteKeys) { IdiomCatalog.find(favoriteKeys) }
                            FavoritesScreen(
                                favorites = favorites,
                                onFavoriteClick = { openSlides(favorites, first = it) },
                                onBackClick = { section = Section.DASHBOARD },
                                modifier = Modifier.fillMaxSize(),
                            )
                        }

                        Section.SETTINGS -> SettingsScreen(
                            themeMode = themeMode,
                            onThemeModeChange = {
                                themeMode = it
                                preferences.themeMode = it
                            },
                            actions = actions,
                            onBackClick = { section = Section.DASHBOARD },
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                }
            }
        }
    }
}
