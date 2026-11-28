package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

/** Top colour of the app background (a hint of the colour theme); Home's photo header fades into it. */
@Composable
@ReadOnlyComposable
fun backgroundTopColor(): Color {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < 0.5f
    return lerp(scheme.surface, scheme.primaryContainer, if (isDark) 0.3f else 0.45f)
}

/**
 * The app-wide background: a soft gold-to-cream gradient (deep brown in dark mode), two soft glows
 * in gold and bronze, and a faint repeating Khmer flower-lattice pattern (inspired by the
 * four-petal "phka" motifs carved on temple walls). Drawn once into a single picture; it doesn't scroll.
 */
@Composable
fun KhmerBackground(modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < 0.5f
    val top = backgroundTopColor()
    val bottom = scheme.surface
    val glowGold = scheme.primary.copy(alpha = if (isDark) 0.18f else 0.14f)
    val glowBronze = scheme.secondary.copy(alpha = if (isDark) 0.12f else 0.07f)
    val patternColor = scheme.onSurface.copy(alpha = if (isDark) 0.05f else 0.045f)

    Box(
        modifier
            .fillMaxSize()
            .drawWithCache {
                val base = Brush.verticalGradient(listOf(top, bottom), endY = size.height * 0.6f)
                val gold = Brush.radialGradient(
                    listOf(glowGold, Color.Transparent),
                    center = Offset(size.width * 0.95f, size.height * 0.12f),
                    radius = size.width * 0.9f,
                )
                val bronze = Brush.radialGradient(
                    listOf(glowBronze, Color.Transparent),
                    center = Offset(0f, size.height * 0.6f),
                    radius = size.width * 0.85f,
                )
                // The lattice is drawn once into one small tile and repeated across the screen.
                val pattern = ShaderBrush(
                    ImageShader(latticeTile(this, patternColor), TileMode.Repeated, TileMode.Repeated)
                )
                // All four layers are then baked into one picture, once per screen size and colour
                // theme. Every frame only copies that picture, instead of blending four full-screen
                // layers, which took most of a mid-range phone's graphics time while scrolling.
                val baked = ImageBitmap(size.width.toInt().coerceAtLeast(1), size.height.toInt().coerceAtLeast(1))
                CanvasDrawScope().draw(this, layoutDirection, Canvas(baked), size) {
                    drawRect(base)
                    drawRect(gold)
                    drawRect(bronze)
                    drawRect(pattern)
                }
                onDrawBehind { drawImage(baked) }
            }
    )
}

/** One 64 dp tile of the flower lattice: a diamond (neighbouring tiles join up) around a four-petal flower. */
private fun latticeTile(density: Density, color: Color): ImageBitmap {
    val tilePx = with(density) { 64.dp.roundToPx() }.coerceAtLeast(1)
    val tile = tilePx.toFloat()
    val bitmap = ImageBitmap(tilePx, tilePx)
    val lattice = Path().apply {
        moveTo(tile / 2, 0f); lineTo(tile, tile / 2); lineTo(tile / 2, tile); lineTo(0f, tile / 2); close()
    }
    val petal = Path().apply {
        // One lens-shaped petal pointing up from the centre.
        val r = tile * 0.22f
        val w = tile * 0.09f
        moveTo(0f, 0f)
        quadraticTo(w, -r / 2, 0f, -r)
        quadraticTo(-w, -r / 2, 0f, 0f)
        close()
    }
    val stroke = Stroke(width = with(density) { 1.dp.toPx() })
    CanvasDrawScope().draw(density, LayoutDirection.Ltr, Canvas(bitmap), Size(tile, tile)) {
        drawPath(lattice, color, style = stroke)
        translate(tile / 2, tile / 2) {
            for (angle in 0 until 360 step 90) {
                rotate(angle.toFloat() + 45f, pivot = Offset.Zero) {
                    drawPath(petal, color, style = stroke)
                }
            }
            drawCircle(color, radius = tile * 0.035f, center = Offset.Zero)
        }
    }
    return bitmap
}
