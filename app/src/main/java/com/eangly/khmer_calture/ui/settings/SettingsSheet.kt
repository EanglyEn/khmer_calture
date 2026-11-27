package com.eangly.khmer_calture.ui.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.ui.language.AppLanguage
import com.eangly.khmer_calture.ui.theme.swatchColor

/** Gear button that opens the Settings sheet. */
@Composable
fun SettingsButton(modifier: Modifier = Modifier) {
    var open by remember { mutableStateOf(false) }
    IconButton(onClick = { open = true }, modifier = modifier) {
        Icon(Icons.Rounded.Settings, contentDescription = stringResource(R.string.settings))
    }
    if (open) SettingsSheet(onDismiss = { open = false })
}

/** Bottom sheet with the colour theme and language. Changes apply right away. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(onDismiss: () -> Unit, viewModel: SettingsViewModel = hiltViewModel()) {
    val colorTheme by viewModel.colorTheme.collectAsStateWithLifecycle()
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(Modifier.padding(start = 24.dp, end = 24.dp, bottom = 32.dp)) {
            Text(stringResource(R.string.settings), style = MaterialTheme.typography.headlineSmall)

            Spacer(Modifier.height(24.dp))
            Text(stringResource(R.string.color_theme), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth().selectableGroup(),
            ) {
                ColorTheme.entries.forEach { theme ->
                    ThemeSwatch(
                        theme = theme,
                        selected = theme == colorTheme,
                        onClick = { viewModel.setColorTheme(theme) },
                    )
                }
            }

            Spacer(Modifier.height(28.dp))
            Text(stringResource(R.string.language), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            val currentLanguage = remember { AppLanguage.current() }
            Column(Modifier.selectableGroup()) {
                AppLanguage.entries.forEach { language ->
                    val selected = language == currentLanguage
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .selectable(
                                selected = selected,
                                role = Role.RadioButton,
                                onClick = {
                                    if (!selected) {
                                        onDismiss()
                                        // Recreates the screen in the new language.
                                        AppLanguage.apply(language)
                                    }
                                },
                            )
                            .padding(vertical = 4.dp),
                    ) {
                        RadioButton(selected = selected, onClick = null)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            // Each language is written in its own script so anyone can find theirs.
                            language.nativeName ?: stringResource(R.string.language_system),
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ThemeSwatch(theme: ColorTheme, selected: Boolean, onClick: () -> Unit) {
    val color = swatchColor(theme)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(76.dp)
            .clip(RoundedCornerShape(16.dp))
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(vertical = 8.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(52.dp)
                .border(
                    BorderStroke(if (selected) 3.dp else 0.dp, MaterialTheme.colorScheme.onSurface),
                    CircleShape,
                )
                .padding(if (selected) 5.dp else 0.dp)
                .clip(CircleShape)
                .background(color),
        ) {
            if (selected) Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White)
        }
        Spacer(Modifier.height(6.dp))
        Text(
            stringResource(theme.labelRes),
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}

private val ColorTheme.labelRes: Int
    get() = when (this) {
        ColorTheme.KHMER_GOLD -> R.string.theme_khmer_gold
        ColorTheme.SILK_RED -> R.string.theme_silk_red
        ColorTheme.MEKONG_BLUE -> R.string.theme_mekong_blue
        ColorTheme.EMERALD_GREEN -> R.string.theme_emerald_green
    }
