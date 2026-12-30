package com.idiom.catcher.android

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.idiom.cathcer.data.IdiomsDataSource
import com.idiom.catcher.android.translation.WordTranslator
import com.idiom.catcher.android.ui.screens.DashboardScreen
import com.idiom.catcher.android.ui.screens.IdiomSlideScreen
import com.idiom.catcher.android.ui.theme.IdiomCatcherTheme

@Composable
fun App(analytics: Analytics, translator: WordTranslator) {
    IdiomCatcherTheme {
        var selectedSetId by rememberSaveable { mutableStateOf<String?>(null) }
        val selectedSet = selectedSetId?.let { id ->
            IdiomsDataSource.getAllIdiomSets().find { it.id == id }
        }

        val screenName = if (selectedSet == null) "dashboard" else "idiom_set"
        LaunchedEffect(screenName) {
            analytics.screenView(screenName)
        }

        if (selectedSet == null) {
            DashboardScreen(
                onIdiomSetClick = {
                    analytics.idiomSetOpened(it)
                    selectedSetId = it.id
                },
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            IdiomSlideScreen(
                idiomSet = selectedSet,
                translator = translator,
                onBackClick = { selectedSetId = null },
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
