package com.idiom.catcher.android.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.idiom.cathcer.data.model.IdiomSet
import com.idiom.catcher.android.ui.theme.Neutral200
import com.idiom.catcher.android.ui.theme.Neutral50
import com.idiom.catcher.android.ui.theme.Neutral800
import com.idiom.catcher.android.ui.theme.Neutral900
import com.idiom.catcher.android.ui.theme.ShadesWhite
import com.idiom.catcher.android.ui.theme.textStyleBold17
import com.idiom.catcher.android.ui.theme.textStyleRegular14
import idiomcatcherandroid.composeapp.generated.resources.Res
import idiomcatcherandroid.composeapp.generated.resources.animalCover
import idiomcatcherandroid.composeapp.generated.resources.baseballCover
import idiomcatcherandroid.composeapp.generated.resources.bodyPartCover
import idiomcatcherandroid.composeapp.generated.resources.category_idiom_count
import idiomcatcherandroid.composeapp.generated.resources.clothCover
import idiomcatcherandroid.composeapp.generated.resources.ColorCover
import idiomcatcherandroid.composeapp.generated.resources.commCover
import idiomcatcherandroid.composeapp.generated.resources.financeCover
import idiomcatcherandroid.composeapp.generated.resources.foodCover
import idiomcatcherandroid.composeapp.generated.resources.latinCover
import idiomcatcherandroid.composeapp.generated.resources.moneyCover
import idiomcatcherandroid.composeapp.generated.resources.techCover
import idiomcatcherandroid.composeapp.generated.resources.trumpCover
import idiomcatcherandroid.composeapp.generated.resources.ukraineCover
import idiomcatcherandroid.composeapp.generated.resources.weatherCover
import idiomcatcherandroid.composeapp.generated.resources.workCover
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

private val coverImageMap = mapOf(
    "animalCover" to Res.drawable.animalCover,
    "baseballCover" to Res.drawable.baseballCover,
    "bodyPartCover" to Res.drawable.bodyPartCover,
    "clothCover" to Res.drawable.clothCover,
    "colorCover" to Res.drawable.ColorCover,
    "ColorCover" to Res.drawable.ColorCover,
    "commCover" to Res.drawable.commCover,
    "financeCover" to Res.drawable.financeCover,
    "foodCover" to Res.drawable.foodCover,
    "latinCover" to Res.drawable.latinCover,
    "moneyCover" to Res.drawable.moneyCover,
    "techCover" to Res.drawable.techCover,
    "trumpCover" to Res.drawable.trumpCover,
    "ukraineCover" to Res.drawable.ukraineCover,
    "weatherCover" to Res.drawable.weatherCover,
    "workCover" to Res.drawable.workCover,
)

@Composable
fun CategoryCard(
    idiomSet: IdiomSet,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .size(width = 173.dp, height = 220.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(ShadesWhite)
            .border(1.dp, Neutral200, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(start = 3.dp, top = 3.dp, end = 3.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Neutral50),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(getCoverImageResource(idiomSet.coverImage)),
                contentDescription = null,
                modifier = Modifier.size(96.dp),
                contentScale = ContentScale.Fit,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .align(Alignment.TopCenter),
            ) {
                Text(
                    text = stringResource(Res.string.category_idiom_count, idiomSet.idioms.size),
                    style = textStyleRegular14(color = Neutral800),
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
        ) {
            Text(
                text = idiomSet.name,
                style = textStyleBold17(color = Neutral900),
            )
        }
    }
}

private fun getCoverImageResource(coverImage: String): DrawableResource {
    return coverImageMap[coverImage] ?: Res.drawable.animalCover
}
