package com.idiom.catcher.android.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.idiom.catcher.android.settings.AppActions
import com.idiom.catcher.android.settings.ThemeMode
import com.idiom.catcher.android.ui.component.BackTopBar
import com.idiom.catcher.android.ui.theme.textStyleRegular13
import com.idiom.catcher.android.ui.theme.textStyleRegular15
import com.idiom.catcher.android.ui.theme.textStyleSemibold13
import com.idiom.catcher.android.ui.theme.textStyleSemibold17
import idiomcatcherandroid.idiomcatcher.generated.resources.Res
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_feedback
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_privacy
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_rate
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_share
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_terms
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_theme
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_theme_dark
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_theme_light
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_theme_system
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_title
import idiomcatcherandroid.idiomcatcher.generated.resources.settings_version
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    actions: AppActions,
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
                        text = stringResource(Res.string.settings_title),
                        style = textStyleSemibold17(color = MaterialTheme.colorScheme.onSurface),
                    )
                },
                onBackClick = onBackClick,
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
        ) {
            Text(
                text = stringResource(Res.string.settings_theme).uppercase(),
                style = textStyleSemibold13(color = MaterialTheme.colorScheme.onSurfaceVariant),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
            Column(modifier = Modifier.selectableGroup()) {
                ThemeMode.entries.forEach { mode ->
                    ThemeRow(
                        mode = mode,
                        isSelected = mode == themeMode,
                        onClick = { onThemeModeChange(mode) },
                    )
                }
            }

            SettingsDivider()
            ActionRow(Icons.Outlined.Email, stringResource(Res.string.settings_feedback), actions::sendFeedback)
            ActionRow(Icons.Outlined.Share, stringResource(Res.string.settings_share), actions::shareApp)
            ActionRow(Icons.Outlined.StarOutline, stringResource(Res.string.settings_rate), actions::rateApp)

            SettingsDivider()
            ActionRow(Icons.Outlined.Lock, stringResource(Res.string.settings_privacy), actions::openPrivacyPolicy)
            ActionRow(Icons.Outlined.Description, stringResource(Res.string.settings_terms), actions::openTerms)

            Text(
                text = stringResource(Res.string.settings_version, actions.appVersion),
                style = textStyleRegular13(color = MaterialTheme.colorScheme.onSurfaceVariant),
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Composable
private fun ThemeRow(mode: ThemeMode, isSelected: Boolean, onClick: () -> Unit) {
    val name = when (mode) {
        ThemeMode.SYSTEM -> Res.string.settings_theme_system
        ThemeMode.LIGHT -> Res.string.settings_theme_light
        ThemeMode.DARK -> Res.string.settings_theme_dark
    }
    SettingsRow(
        text = stringResource(name),
        modifier = Modifier.selectable(
            selected = isSelected,
            role = Role.RadioButton,
            onClick = onClick,
        ),
    ) {
        RadioButton(selected = isSelected, onClick = null)
    }
}

@Composable
private fun ActionRow(icon: ImageVector, text: String, onClick: () -> Unit) {
    SettingsRow(
        text = text,
        modifier = Modifier.clickable(role = Role.Button, onClick = onClick),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun SettingsRow(
    text: String,
    modifier: Modifier = Modifier,
    leading: @Composable () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        leading()
        Text(
            text = text,
            style = textStyleRegular15(color = MaterialTheme.colorScheme.onSurface),
        )
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        color = MaterialTheme.colorScheme.outline,
    )
}
