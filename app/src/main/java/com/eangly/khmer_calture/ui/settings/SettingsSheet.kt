package com.eangly.khmer_calture.ui.settings

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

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
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Info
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
import com.eangly.khmer_calture.ui.account.AccountSection
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.draw.shadow
import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode
import com.eangly.khmer_calture.ui.components.KhmerBackground
import com.eangly.khmer_calture.ui.components.glassHighlight
import com.eangly.khmer_calture.ui.language.AppLanguage
import com.eangly.khmer_calture.ui.theme.CardLook
import com.eangly.khmer_calture.ui.theme.styleSpecFor
import com.eangly.khmer_calture.ui.theme.swatchColor

/** Gear button that opens the Settings sheet. */
@Composable
fun SettingsButton(modifier: Modifier = Modifier, onOpenAbout: () -> Unit = {}) {
    var open by remember { mutableStateOf(false) }
    IconButton(onClick = { open = true }, modifier = modifier) {
        Icon(Icons.Rounded.Settings, contentDescription = stringResource(R.string.settings))
    }
    if (open) SettingsSheet(onDismiss = { open = false }, onOpenAbout = onOpenAbout)
}

/** Bottom sheet with style, colour theme, light/dark, text size, festival reminders and language. Changes apply right away. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(
    onDismiss: () -> Unit,
    onOpenAbout: () -> Unit = {},
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val colorTheme by viewModel.colorTheme.collectAsStateWithLifecycle()
    val appStyle by viewModel.appStyle.collectAsStateWithLifecycle()
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            Modifier
                .verticalScroll(rememberScrollState())
                .padding(start = 24.dp, end = 24.dp, bottom = 32.dp)
        ) {
            Text(stringResource(R.string.settings), style = MaterialTheme.typography.headlineSmall)

            Spacer(Modifier.height(20.dp))
            AccountSection()

            Spacer(Modifier.height(24.dp))
            Text(stringResource(R.string.app_style), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            Row(
                // The styles share the width equally, so all of them are always in view.
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth().selectableGroup(),
            ) {
                AppStyle.entries.forEach { style ->
                    StyleOption(
                        style = style,
                        selected = style == appStyle,
                        onClick = { viewModel.setAppStyle(style) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            Spacer(Modifier.height(28.dp))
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
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
            Text(stringResource(R.string.appearance), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            ChoiceRow(
                options = ThemeMode.entries,
                selected = themeMode,
                label = { stringResource(it.labelRes) },
                onSelect = viewModel::setThemeMode,
            )

            Spacer(Modifier.height(24.dp))
            val textSize by viewModel.textSize.collectAsStateWithLifecycle()
            Text(stringResource(R.string.text_size), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            ChoiceRow(
                options = TextSize.entries,
                selected = textSize,
                label = { stringResource(it.labelRes) },
                onSelect = viewModel::setTextSize,
            )

            Spacer(Modifier.height(20.dp))
            val remindersOn by viewModel.festivalRemindersOn.collectAsStateWithLifecycle()
            FestivalRemindersRow(
                checked = remindersOn,
                onCheckedChange = viewModel::setFestivalReminders,
            )

            Spacer(Modifier.height(20.dp))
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

            Spacer(Modifier.height(20.dp))
            // Version, privacy policy and credits for every photo.
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        onDismiss()
                        onOpenAbout()
                    }
                    .padding(vertical = 12.dp),
            ) {
                Icon(Icons.Rounded.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(12.dp))
                Text(stringResource(R.string.about_title), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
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

/** A row of joined buttons where exactly one option is picked (Material segmented buttons). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T> ChoiceRow(
    options: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelect: (T) -> Unit,
) {
    SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
        options.forEachIndexed { index, option ->
            SegmentedButton(
                selected = option == selected,
                onClick = { onSelect(option) },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
                label = { Text(label(option), maxLines = 1) },
            )
        }
    }
}

private val ThemeMode.labelRes: Int
    get() = when (this) {
        ThemeMode.SYSTEM -> R.string.theme_mode_system
        ThemeMode.LIGHT -> R.string.theme_mode_light
        ThemeMode.DARK -> R.string.theme_mode_dark
    }

private val TextSize.labelRes: Int
    get() = when (this) {
        TextSize.NORMAL -> R.string.text_size_normal
        TextSize.LARGE -> R.string.text_size_large
        TextSize.LARGEST -> R.string.text_size_largest
    }

/**
 * Festival reminders on/off. On Android 13+ turning them on first asks for permission to show
 * notifications; if the person says no, the switch stays off.
 */
@Composable
private fun FestivalRemindersRow(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) onCheckedChange(true)
    }
    val turnOn = {
        val needsPermission = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        if (needsPermission) permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) else onCheckedChange(true)
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .toggleable(
                value = checked,
                role = Role.Switch,
                onValueChange = { on -> if (on) turnOn() else onCheckedChange(false) },
            )
            .padding(vertical = 8.dp),
    ) {
        Column(Modifier.weight(1f)) {
            Text(stringResource(R.string.festival_reminders), style = MaterialTheme.typography.titleMedium)
            Text(
                stringResource(R.string.festival_reminders_description),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        Switch(checked = checked, onCheckedChange = null)
    }
}

/**
 * A small preview of a style: its background art and corner shape, with a mini card drawn the
 * style's way (glass, raised, outlined or flat), and the name in the style's title font.
 */
@Composable
private fun StyleOption(style: AppStyle, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val spec = remember(style) { styleSpecFor(style) }
    val scheme = MaterialTheme.colorScheme
    val previewShape = RoundedCornerShape(spec.cornerMedium / 2)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(vertical = 6.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.74f)
                .border(
                    BorderStroke(if (selected) 3.dp else 1.dp, if (selected) scheme.primary else scheme.outlineVariant),
                    previewShape,
                )
                .clip(previewShape),
        ) {
            KhmerBackground(art = spec.background)
            // A mini card in the style's look.
            val cardShape = RoundedCornerShape(spec.cornerSmall / 2)
            val miniCard = Modifier
                .fillMaxWidth(0.7f)
                .aspectRatio(1.45f)
                .then(if (spec.cardLook == CardLook.RAISED) Modifier.shadow(3.dp, cardShape) else Modifier)
                .clip(cardShape)
                .background(
                    when (spec.cardLook) {
                        CardLook.GLASS -> scheme.surfaceContainerLow.copy(alpha = 0.86f)
                        CardLook.RAISED -> scheme.surfaceContainerLowest
                        CardLook.OUTLINED -> scheme.surface
                        CardLook.FLAT -> scheme.surfaceContainerHigh
                        CardLook.LIQUID -> scheme.surfaceContainerLowest.copy(alpha = 0.55f)
                    }
                )
                .then(
                    when (spec.cardLook) {
                        CardLook.OUTLINED -> Modifier.border(1.5.dp, scheme.outline.copy(alpha = 0.6f), cardShape)
                        CardLook.GLASS -> Modifier.border(1.dp, scheme.outlineVariant.copy(alpha = 0.6f), cardShape)
                        CardLook.LIQUID -> Modifier.border(glassHighlight(), cardShape)
                        else -> Modifier
                    }
                )
            Box(miniCard)
            if (selected) {
                Icon(
                    Icons.Rounded.Check,
                    contentDescription = null,
                    tint = scheme.onPrimary,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(scheme.primary)
                        .padding(2.dp),
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            stringResource(style.labelRes),
            style = MaterialTheme.typography.labelMedium.copy(fontFamily = spec.titleFont),
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}

private val AppStyle.labelRes: Int
    get() = when (this) {
        AppStyle.ANGKOR_CLASSIC -> R.string.style_angkor_classic
        AppStyle.ROYAL_SILK -> R.string.style_royal_silk
        AppStyle.TEMPLE_STONE -> R.string.style_temple_stone
        AppStyle.MODERN_MINIMAL -> R.string.style_modern_minimal
        AppStyle.LIQUID_GLASS -> R.string.style_liquid_glass
    }

private val ColorTheme.labelRes: Int
    get() = when (this) {
        ColorTheme.KHMER_GOLD -> R.string.theme_khmer_gold
        ColorTheme.SILK_RED -> R.string.theme_silk_red
        ColorTheme.MEKONG_BLUE -> R.string.theme_mekong_blue
        ColorTheme.EMERALD_GREEN -> R.string.theme_emerald_green
    }
