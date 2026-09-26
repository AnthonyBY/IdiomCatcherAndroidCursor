package com.idiom.catcher.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.idiom.cathcer.data.IdiomsDataSource
import com.idiom.cathcer.data.model.IdiomSet
import com.idiom.catcher.android.ui.component.CategoryCard
import com.idiom.catcher.android.ui.theme.Neutral900
import com.idiom.catcher.android.ui.theme.textStyleBold17
import idiomcatcherandroid.composeapp.generated.resources.Res
import idiomcatcherandroid.composeapp.generated.resources.dashboard_title
import org.jetbrains.compose.resources.stringResource

@Composable
fun DashboardScreen(
    onIdiomSetClick: (IdiomSet) -> Unit,
    modifier: Modifier = Modifier,
) {
    val idiomSets = IdiomsDataSource.getAllIdiomSets()
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        Text(
            text = stringResource(Res.string.dashboard_title),
            style = textStyleBold17(color = Neutral900),
            modifier = Modifier.padding(start = 16.dp, top = 24.dp, end = 16.dp, bottom = 16.dp),
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp + navigationBarPadding),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(idiomSets, key = { it.id }) { idiomSet ->
                CategoryCard(
                    idiomSet = idiomSet,
                    onClick = { onIdiomSetClick(idiomSet) },
                )
            }
        }
    }
}
