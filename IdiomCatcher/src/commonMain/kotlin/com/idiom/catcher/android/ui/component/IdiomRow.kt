package com.idiom.catcher.android.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.idiom.catcher.android.catalog.IdiomEntry
import com.idiom.catcher.android.ui.theme.textStyleRegular13
import com.idiom.catcher.android.ui.theme.textStyleRegular14
import com.idiom.catcher.android.ui.theme.textStyleSemibold17

/** An idiom in a list of search results or favorites. */
@Composable
fun IdiomRow(
    entry: IdiomEntry,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(12.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = entry.idiom.title,
            style = textStyleSemibold17(color = MaterialTheme.colorScheme.onSurface),
        )
        Text(
            text = entry.idiom.meaning,
            style = textStyleRegular14(color = MaterialTheme.colorScheme.onSurface),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = entry.idiomSet.name,
            style = textStyleRegular13(color = MaterialTheme.colorScheme.onSurfaceVariant),
        )
    }
}
