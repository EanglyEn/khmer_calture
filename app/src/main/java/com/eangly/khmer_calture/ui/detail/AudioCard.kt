package com.eangly.khmer_calture.ui.detail

import android.media.AudioAttributes
import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.PhotoCredit
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor

private enum class PlayerState { IDLE, LOADING, PLAYING, PAUSED, ERROR }

/**
 * Plays an item's recording, streamed from Wikimedia Commons, with its credit (required by the
 * licence, and a courtesy for public-domain and CC0 recordings). Stops when the page closes.
 */
@Composable
fun AudioCard(url: String, credit: PhotoCredit?, modifier: Modifier = Modifier) {
    var state by remember(url) { mutableStateOf(PlayerState.IDLE) }
    val player = remember(url) { MediaPlayer() }
    DisposableEffect(player) {
        player.setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()
        )
        player.setOnPreparedListener {
            it.start()
            state = PlayerState.PLAYING
        }
        player.setOnCompletionListener { state = PlayerState.PAUSED }
        player.setOnErrorListener { _, _, _ ->
            state = PlayerState.ERROR
            true
        }
        onDispose { player.release() }
    }

    val onToggle = {
        when (state) {
            PlayerState.IDLE, PlayerState.ERROR -> {
                state = PlayerState.LOADING
                try {
                    player.reset()
                    player.setDataSource(url)
                    player.prepareAsync()
                } catch (_: Exception) {
                    state = PlayerState.ERROR
                }
            }
            PlayerState.PLAYING -> {
                player.pause()
                state = PlayerState.PAUSED
            }
            PlayerState.PAUSED -> {
                player.start()
                state = PlayerState.PLAYING
            }
            PlayerState.LOADING -> Unit
        }
    }

    val uriHandler = LocalUriHandler.current
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
            ) {
                if (state == PlayerState.LOADING) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(24.dp),
                    )
                } else {
                    IconButton(onClick = onToggle) {
                        Icon(
                            if (state == PlayerState.PLAYING) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = stringResource(if (state == PlayerState.PLAYING) R.string.audio_pause else R.string.audio_play),
                            tint = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.audio_listen), style = MaterialTheme.typography.titleMedium)
                Text(
                    stringResource(
                        when (state) {
                            PlayerState.LOADING -> R.string.audio_loading
                            PlayerState.ERROR -> R.string.audio_error
                            PlayerState.PLAYING -> R.string.audio_playing
                            else -> R.string.audio_hint
                        }
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (state == PlayerState.ERROR) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (credit != null) {
                    Text(
                        stringResource(R.string.audio_credit, credit.author, credit.license),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.clickable(onClickLabel = stringResource(R.string.open_photo_source)) {
                            uriHandler.openUri(credit.sourceUrl)
                        },
                    )
                }
            }
        }
    }
}
