package com.eangly.khmer_calture.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.ui.components.SkeletonBox
import com.eangly.khmer_calture.ui.components.SkeletonCorner
import com.eangly.khmer_calture.ui.components.SkeletonLine
import com.eangly.khmer_calture.ui.components.SkeletonPulse

/** Widest the skeleton grows, like the app's centred content on tablets. */
private val ContentMaxWidth = 1200.dp

/**
 * The shape of the Home screen in placeholder boxes, shown while the items load: header, a row
 * of cards, category tiles and a festival card. Fits phones and tablets alike.
 */
@Composable
fun HomeSkeleton(modifier: Modifier = Modifier) {
    SkeletonPulse(modifier.fillMaxSize().safeDrawingPadding()) {
        BoxWithConstraints(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            val columns = when {
                maxWidth >= 960.dp -> 5
                maxWidth >= 600.dp -> 3
                else -> 2
            }
            Column(
                Modifier
                    .widthIn(max = ContentMaxWidth)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
            ) {
                SkeletonBox(Modifier.fillMaxWidth().height(220.dp), SkeletonCorner.LARGE)
                Spacer(Modifier.height(20.dp))
                SkeletonLine(Modifier.width(200.dp), height = 22.dp)
                Spacer(Modifier.height(8.dp))
                SkeletonLine(Modifier.width(260.dp))
                Spacer(Modifier.height(16.dp))
                // Like Home's card rows, which scroll sideways: the last card runs off the edge.
                Row(
                    Modifier.horizontalScroll(rememberScrollState(), enabled = false),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    repeat(6) { CardSkeleton() }
                }
                Spacer(Modifier.height(28.dp))
                SkeletonLine(Modifier.width(160.dp), height = 22.dp)
                Spacer(Modifier.height(16.dp))
                repeat(2) { row ->
                    if (row > 0) Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        repeat(columns) { SkeletonBox(Modifier.weight(1f).height(110.dp)) }
                    }
                }
                Spacer(Modifier.height(28.dp))
                SkeletonBox(Modifier.fillMaxWidth().height(96.dp))
            }
        }
    }
}

/** A photo with two lines of text under it, like an item card. */
@Composable
private fun CardSkeleton() {
    Column(Modifier.width(150.dp)) {
        SkeletonBox(Modifier.fillMaxWidth().height(140.dp))
        Spacer(Modifier.height(10.dp))
        SkeletonLine(Modifier.width(110.dp))
        Spacer(Modifier.height(6.dp))
        SkeletonLine(Modifier.width(70.dp), height = 12.dp)
    }
}
