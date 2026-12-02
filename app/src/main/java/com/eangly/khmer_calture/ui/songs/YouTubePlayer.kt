package com.eangly.khmer_calture.ui.songs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

/**
 * YouTube's official embedded player (the IFrame player, through android-youtube-player).
 * YouTube's terms don't allow background play, so it pauses with the screen and stops when the
 * user leaves; it may show YouTube's own ads. Changing [videoId] switches the video.
 */
@Composable
fun YouTubeVideoPlayer(videoId: String, modifier: Modifier = Modifier) {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var player by remember { mutableStateOf<YouTubePlayer?>(null) }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            YouTubePlayerView(context).apply {
                enableAutomaticInitialization = false
                lifecycle.addObserver(this)
                initialize(
                    object : AbstractYouTubePlayerListener() {
                        override fun onReady(youTubePlayer: YouTubePlayer) {
                            // The LaunchedEffect below loads the video once the player is ready.
                            player = youTubePlayer
                        }
                    },
                    IFramePlayerOptions.Builder(context)
                        .controls(1)
                        .rel(0) // related videos only from the same channel
                        .ivLoadPolicy(3) // no annotations
                        .build(),
                )
            }
        },
        onRelease = { view ->
            lifecycle.removeObserver(view)
            view.release()
        },
    )

    // Loads the first video when the player is ready, and switches videos without rebuilding it.
    LaunchedEffect(videoId, player) {
        player?.loadVideo(videoId, 0f)
    }
}
