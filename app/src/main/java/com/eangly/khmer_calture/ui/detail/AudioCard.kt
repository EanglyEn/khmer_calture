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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.PhotoCredit
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor

private enum class PlayerState { IDLE, LOADING, PLAYING, PAUSED, ERROR }

/**
 * Plays an item's recording. Recordings are packaged inside the app (file:///android_asset/...),
 * so they play without internet; other URLs are streamed. Stops when the page closes.
 */
@Composable
fun AudioCard(url: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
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
                    if (url.startsWith(ASSET_PREFIX)) {
                        context.assets.openFd(url.removePrefix(ASSET_PREFIX)).use { file ->
                            player.setDataSource(file.fileDescriptor, file.startOffset, file.length)
                        }
                    } else {
                        player.setDataSource(url)
                    }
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
            }
        }
    }
}

private const val ASSET_PREFIX = "file:///android_asset/"
