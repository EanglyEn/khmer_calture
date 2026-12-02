package com.eangly.khmer_calture.ui.about

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.BuildConfig
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.components.AppLogo
import com.eangly.khmer_calture.ui.components.ScreenTopBar
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import com.eangly.khmer_calture.ui.language.localTitle

/** Where the full privacy policy is published (PRIVACY.md in the project's GitHub repository). */
const val PRIVACY_POLICY_URL = "https://github.com/EanglyEn/khmer_calture/blob/main/PRIVACY.md"
private const val PROJECT_URL = "https://github.com/EanglyEn/khmer_calture"

/** Open-source libraries the app is built with, all under the Apache License 2.0. */
private val Libraries = listOf(
    "Jetpack Compose & Material 3",
    "Navigation 3",
    "Hilt",
    "Coil",
    "DataStore",
    "WorkManager",
    "Haze",
    "osmdroid",
    "Firebase Authentication and Cloud Firestore",
    "AndroidX Credential Manager",
    "android-youtube-player (YouTube IFrame player)",
    "YouTube Data API (song search)",
    "Kotlin Coroutines & Serialization",
)

/**
 * About the app: version and author, the privacy summary with a link to the full policy, credits
 * for every photo (their licences require it), and the open-source libraries used.
 */
@Composable
fun AboutScreen(items: List<CulturalItem>, onBack: () -> Unit, modifier: Modifier = Modifier) {
    val uriHandler = LocalUriHandler.current
    Column(modifier.fillMaxSize()) {
        ScreenTopBar(
            title = stringResource(R.string.about_title),
            subtitle = stringResource(R.string.about_subtitle),
            onBack = onBack,
        )
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = bottomListPadding()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                AboutCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AppLogo(size = 56.dp)
                        Spacer(Modifier.width(14.dp))
                        Column {
                            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge)
                            Text(
                                stringResource(R.string.about_version, BuildConfig.VERSION_NAME),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(stringResource(R.string.about_text, items.size), style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(8.dp))
                    LinkRow(stringResource(R.string.about_made_by)) { uriHandler.openUri(PROJECT_URL) }
                }
            }

            item {
                AboutCard {
                    Text(stringResource(R.string.privacy_title), style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(6.dp))
                    Text(stringResource(R.string.privacy_summary), style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
                    LinkRow(stringResource(R.string.privacy_read_full)) { uriHandler.openUri(PRIVACY_POLICY_URL) }
                }
            }

            item {
                Text(
                    stringResource(R.string.photo_credits_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 4.dp, top = 4.dp),
                )
                Text(
                    stringResource(R.string.photo_credits_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
            item {
                AboutCard(padding = 0) {
                    val credited = items.filter { it.imageCredit != null }
                    credited.forEachIndexed { index, item ->
                        val credit = item.imageCredit ?: return@forEachIndexed
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .clickable(onClickLabel = stringResource(R.string.open_photo_source)) {
                                    uriHandler.openUri(credit.sourceUrl)
                                }
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                        ) {
                            Text(item.localTitle(), style = MaterialTheme.typography.titleSmall)
                            Text(
                                "${credit.author} · ${credit.license}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (index < credited.lastIndex) HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                    }
                }
            }

            item {
                AboutCard {
                    Text(stringResource(R.string.libraries_title), style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(6.dp))
                    Libraries.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        stringResource(R.string.libraries_license),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        stringResource(R.string.map_data_credit),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutCard(padding: Int = 16, content: @Composable () -> Unit) {
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(Modifier.padding(padding.dp)) { Column { content() } }
    }
}

@Composable
private fun LinkRow(text: String, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp),
    ) {
        Text(text, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.width(6.dp))
        Icon(
            Icons.AutoMirrored.Rounded.OpenInNew,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.height(16.dp),
        )
    }
}
