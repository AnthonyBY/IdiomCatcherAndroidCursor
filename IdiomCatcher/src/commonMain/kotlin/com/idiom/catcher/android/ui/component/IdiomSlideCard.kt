package com.idiom.catcher.android.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.idiom.cathcer.data.model.Idiom
import com.idiom.catcher.android.ui.theme.Neutral400
import com.idiom.catcher.android.ui.theme.Neutral500
import com.idiom.catcher.android.ui.theme.Neutral900
import com.idiom.catcher.android.ui.theme.ShadesWhite
import com.idiom.catcher.android.ui.theme.textStyleBold28
import com.idiom.catcher.android.ui.theme.textStyleRegular13
import com.idiom.catcher.android.ui.theme.textStyleRegular15
import com.idiom.catcher.android.ui.theme.textStyleSemibold13
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.animal0
import idiomcatcherandroid.idiomcatcher.generated.resources.idiom_no_examples
import idiomcatcherandroid.idiomcatcher.generated.resources.idiom_section_example
import idiomcatcherandroid.idiomcatcher.generated.resources.idiom_section_meaning
import idiomcatcherandroid.idiomcatcher.generated.resources.idiom_section_origin
import idiomcatcherandroid.idiomcatcher.generated.resources.translation_hint
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun IdiomSlideCard(
    idiom: Idiom,
    tappedWord: TappedWord?,
    onWordTap: (TappedWord) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = ShadesWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
        ) {
            Image(
                painter = painterResource(getIdiomImageResource(idiom.imageName)),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.42f)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop,
            )

            Column(
                modifier = Modifier
                    .weight(0.58f)
                    .padding(horizontal = 4.dp, vertical = 8.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                TappableText(
                    text = idiom.title,
                    style = textStyleBold28(color = Neutral900),
                    tappedWord = tappedWord,
                    onWordTap = onWordTap,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(Res.string.translation_hint),
                    style = textStyleRegular13(color = Neutral500),
                )
                Spacer(Modifier.height(16.dp))
                IdiomSection(
                    title = stringResource(Res.string.idiom_section_meaning),
                    content = idiom.meaning,
                    tappedWord = tappedWord,
                    onWordTap = onWordTap,
                )
                if (idiom.origin.isNotBlank()) {
                    Spacer(Modifier.height(16.dp))
                    IdiomSection(
                        title = stringResource(Res.string.idiom_section_origin),
                        content = idiom.origin,
                        tappedWord = tappedWord,
                        onWordTap = onWordTap,
                    )
                }
                Spacer(Modifier.height(16.dp))
                IdiomSection(
                    title = stringResource(Res.string.idiom_section_example),
                    content = idiom.examples.ifBlank {
                        stringResource(Res.string.idiom_no_examples)
                    },
                    tappedWord = tappedWord,
                    onWordTap = onWordTap,
                )
            }
        }
    }
}

@Composable
private fun IdiomSection(
    title: String,
    content: String,
    tappedWord: TappedWord?,
    onWordTap: (TappedWord) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title.uppercase(),
            style = textStyleSemibold13(color = Neutral400),
        )
        TappableText(
            text = content,
            style = textStyleRegular15(color = Neutral900),
            tappedWord = tappedWord,
            onWordTap = onWordTap,
        )
    }
}

private fun getIdiomImageResource(imageName: String) =
    idiomImageMap[imageName] ?: Res.drawable.animal0
