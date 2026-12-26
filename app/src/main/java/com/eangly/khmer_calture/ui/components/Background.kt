package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.ui.theme.BackgroundArt
import com.eangly.khmer_calture.ui.theme.KhmerTheme
import com.eangly.khmer_calture.ui.theme.style

@Composable
@ReadOnlyComposable
fun backgroundTopColor(): Color {
    val scheme = MaterialTheme.colorScheme
    if (KhmerTheme.style.background == BackgroundArt.PLAIN) return scheme.surface
    val isDark = scheme.surface.luminance() < Thresholds.LIGHT_SURFACE_LUMINANCE
    return lerp(scheme.surface, scheme.primaryContainer, if (isDark) BackgroundTints.TOP_BLEND_DARK else BackgroundTints.TOP_BLEND_LIGHT)
}

@Composable
fun KhmerBackground(modifier: Modifier = Modifier, art: BackgroundArt = KhmerTheme.style.background) {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < Thresholds.LIGHT_SURFACE_LUMINANCE
    val plain = art == BackgroundArt.PLAIN
    val top = if (plain) scheme.surface else lerp(scheme.surface, scheme.primaryContainer, if (isDark) BackgroundTints.TOP_BLEND_DARK else BackgroundTints.TOP_BLEND_LIGHT)
    val bottom = scheme.surface
    val glowGold = scheme.primary.copy(alpha = if (isDark) BackgroundTints.GOLD_GLOW_DARK else BackgroundTints.GOLD_GLOW_LIGHT)
    val glowBronze = scheme.secondary.copy(alpha = if (isDark) BackgroundTints.BRONZE_GLOW_DARK else BackgroundTints.BRONZE_GLOW_LIGHT)
    val patternColor = scheme.onSurface.copy(alpha = if (isDark) BackgroundTints.PATTERN_DARK else BackgroundTints.PATTERN_LIGHT)

    Box(
        modifier
            .fillMaxSize()
            .drawWithCache {
                val baked = ImageBitmap(size.width.toInt().coerceAtLeast(1), size.height.toInt().coerceAtLeast(1))
                CanvasDrawScope().draw(this, layoutDirection, Canvas(baked), size) {
                    if (plain) {
                        drawRect(bottom)
                    } else {
                        drawRect(Brush.verticalGradient(listOf(top, bottom), endY = size.height * 0.6f))
                        drawRect(
                            Brush.radialGradient(
                                listOf(glowGold, Color.Transparent),
                                center = Offset(size.width * 0.95f, size.height * 0.12f),
                                radius = size.width * 0.9f,
                            )
                        )
                        drawRect(
                            Brush.radialGradient(
                                listOf(glowBronze, Color.Transparent),
                                center = Offset(0f, size.height * 0.6f),
                                radius = size.width * 0.85f,
                            )
                        )
                        drawRect(patternBrush(art, this@drawWithCache, patternColor))
                    }
                }
                onDrawBehind { drawImage(baked) }
            }
    )
}

fun patternBrush(art: BackgroundArt, density: Density, color: Color): Brush {
    val tile = when (art) {
        BackgroundArt.LATTICE -> drawTile(density, 64) { latticeTile(it, color) }
        BackgroundArt.SILK -> drawTile(density, 40) { silkTile(it, color) }
        BackgroundArt.STONE -> drawTile(density, 96, heightDp = 48) { stoneTile(it, color) }
        BackgroundArt.PLAIN -> return Brush.linearGradient(listOf(Color.Transparent, Color.Transparent))
    }
    return ShaderBrush(ImageShader(tile, TileMode.Repeated, TileMode.Repeated))
}

private fun drawTile(density: Density, widthDp: Int, heightDp: Int = widthDp, draw: DrawScope.(Density) -> Unit): ImageBitmap {
    val w = with(density) { widthDp.dp.roundToPx() }.coerceAtLeast(1)
    val h = with(density) { heightDp.dp.roundToPx() }.coerceAtLeast(1)
    val bitmap = ImageBitmap(w, h)
    CanvasDrawScope().draw(density, LayoutDirection.Ltr, Canvas(bitmap), Size(w.toFloat(), h.toFloat())) { draw(density) }
    return bitmap
}

private fun DrawScope.latticeTile(density: Density, color: Color) {
    val tile = size.width
    val lattice = Path().apply {
        moveTo(tile / 2, 0f); lineTo(tile, tile / 2); lineTo(tile / 2, tile); lineTo(0f, tile / 2); close()
    }
    val petal = Path().apply {
        val r = tile * 0.22f
        val w = tile * 0.09f
        moveTo(0f, 0f)
        quadraticTo(w, -r / 2, 0f, -r)
        quadraticTo(-w, -r / 2, 0f, 0f)
        close()
    }
    val stroke = Stroke(width = with(density) { 1.dp.toPx() })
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

private fun DrawScope.silkTile(density: Density, color: Color) {
    val s = size.width
    val thread = with(density) { 1.dp.toPx() }
    drawLine(color, Offset(0f, 0f), Offset(s, s), thread)
    drawLine(color, Offset(s, 0f), Offset(0f, s), thread)
    val diamond = Path().apply {
        val r = s * 0.12f
        moveTo(s / 2, s / 2 - r); lineTo(s / 2 + r, s / 2); lineTo(s / 2, s / 2 + r); lineTo(s / 2 - r, s / 2); close()
    }
    drawPath(diamond, color.copy(alpha = color.alpha * 1.6f))
    drawLine(color.copy(alpha = color.alpha * 0.6f), Offset(0f, s / 2), Offset(s * 0.3f, s / 2), thread * 0.7f)
    drawLine(color.copy(alpha = color.alpha * 0.6f), Offset(s * 0.7f, s / 2), Offset(s, s / 2), thread * 0.7f)
}

private fun DrawScope.stoneTile(density: Density, color: Color) {
    val w = size.width
    val h = size.height
    val stroke = with(density) { 1.dp.toPx() }
    val row = h / 2
    drawLine(color, Offset(0f, 0f), Offset(w, 0f), stroke)
    drawLine(color, Offset(0f, row), Offset(w, row), stroke)
    drawLine(color, Offset(0f, 0f), Offset(0f, row), stroke)
    drawLine(color, Offset(w / 2, row), Offset(w / 2, h), stroke)
    val groove = color.copy(alpha = color.alpha * 0.7f)
    drawLine(groove, Offset(w * 0.15f, row * 0.7f), Offset(w * 0.85f, row * 0.7f), stroke * 0.8f)
    drawCircle(color, radius = row * 0.12f, center = Offset(w / 2, row * 0.38f), style = Stroke(stroke))
    drawLine(groove, Offset(w * 0.65f, row * 1.7f), Offset(w * 1.0f, row * 1.7f), stroke * 0.8f)
    drawLine(groove, Offset(0f, row * 1.7f), Offset(w * 0.35f, row * 1.7f), stroke * 0.8f)
    drawCircle(color, radius = row * 0.12f, center = Offset(0f, row * 1.38f), style = Stroke(stroke))
    drawCircle(color, radius = row * 0.12f, center = Offset(w, row * 1.38f), style = Stroke(stroke))
}
