package com.eangly.khmer_calture.ui.phrasebook

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.repository.Phrase
import com.eangly.khmer_calture.data.repository.Phrases
import com.eangly.khmer_calture.ui.components.ScreenTopBar
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import java.util.Locale

/**
 * Everyday Khmer phrases, each in Khmer script, how it sounds, and its meaning. If the phone has
 * a Khmer text-to-speech voice, a speaker button reads the phrase aloud.
 */
@Composable
fun PhrasebookScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    val speaker = rememberKhmerSpeaker()
    Column(modifier.fillMaxSize()) {
        ScreenTopBar(
            title = stringResource(R.string.phrasebook_title),
            subtitle = stringResource(R.string.phrasebook_subtitle),
            onBack = onBack,
        )
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = bottomListPadding()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (!speaker.available) {
                item {
                    Text(
                        stringResource(R.string.phrasebook_no_voice),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                    )
                }
            }
            Phrases.groups.forEach { group ->
                item(key = group.titleRes) {
                    Text(
                        stringResource(group.titleRes),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(start = 4.dp, top = 16.dp, bottom = 4.dp),
                    )
                }
                items(group.phrases, key = { it.khmer + it.english }) { phrase ->
                    PhraseCard(phrase, onSpeak = if (speaker.available) ({ speaker.speak(phrase.khmer) }) else null)
                }
            }
        }
    }
}

@Composable
private fun PhraseCard(phrase: Phrase, onSpeak: (() -> Unit)?) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(phrase.khmer, style = MaterialTheme.typography.titleLarge)
                Text(phrase.romanized, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                Text(phrase.english, style = MaterialTheme.typography.bodyMedium)
                phrase.note?.let {
                    Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            if (onSpeak != null) {
                IconButton(onClick = onSpeak) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = stringResource(R.string.phrasebook_listen, phrase.english))
                }
            }
        }
    }
}

/** Reads Khmer text aloud with the phone's text-to-speech, if it has a Khmer voice. */
private class KhmerSpeaker(context: Context) {
    var available by mutableStateOf(false)
        private set

    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(KHMER)
            available = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    fun speak(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, text)
    }

    fun shutdown() = tts.shutdown()

    private companion object {
        val KHMER: Locale = Locale.forLanguageTag("km-KH")
    }
}

@Composable
private fun rememberKhmerSpeaker(): KhmerSpeaker {
    val context = LocalContext.current
    val speaker = remember { KhmerSpeaker(context) }
    DisposableEffect(speaker) { onDispose { speaker.shutdown() } }
    return speaker
}
