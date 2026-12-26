package com.eangly.khmer_calture.ui.share

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextUtils
import androidx.core.content.FileProvider
import androidx.core.graphics.createBitmap
import androidx.core.graphics.withTranslation
import coil.imageLoader
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.components.startActivitySafely
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

object ShareCard {
    private const val WIDTH = 1080
    private const val HEIGHT = 1350
    private const val PHOTO_HEIGHT = 800
    private const val MARGIN = 64f
    private const val PNG_QUALITY = 100
    private const val FADE_START = 0.55f
    private const val TEXT_START_OFFSET = 130f
    private const val TITLE_GAP = 8f
    private const val DESCRIPTION_GAP = 28f
    private const val CREDIT_BOTTOM_OFFSET = 56f
    private const val LINE_SPACING = 1.1f

    private const val TITLE_SIZE = 76f
    private const val SUBTITLE_SIZE = 46f
    private const val DESCRIPTION_SIZE = 40f
    private const val CREDIT_SIZE = 24f
    private const val FOOTER_SIZE = 32f

    private const val TITLE_LINES = 2
    private const val SUBTITLE_LINES = 1
    private const val DESCRIPTION_LINES = 5

    private const val BACKGROUND_COLOR = 0xFF1E1912.toInt()
    private const val BACKGROUND_CLEAR = 0x001E1912
    private const val TITLE_COLOR = 0xFFFFFFFF.toInt()
    private const val DESCRIPTION_COLOR = 0xFFE8DED2.toInt()
    private const val CREDIT_COLOR = 0x99E8DED2.toInt()

    private const val CREDIT_LICENSE_PREFIX = "CC BY"
    private const val SHARE_FOLDER = "shared"
    private const val PNG_TYPE = "image/png"

    suspend fun share(context: Context, item: CulturalItem, khmer: Boolean, accentColor: Int) {
        val photo = loadPhoto(context, item)
        val file = withContext(Dispatchers.Default) {
            val bitmap = draw(context, item, photo, khmer, accentColor)
            withContext(Dispatchers.IO) {
                val dir = File(context.cacheDir, SHARE_FOLDER).apply { mkdirs() }
                File(dir, "${item.id}.png").also { out ->
                    out.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, PNG_QUALITY, it) }
                }
            }
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val title = if (khmer) item.khmerTitle else item.title
        val text = localDescription(item, khmer)
        val send = Intent(Intent.ACTION_SEND)
            .setType(PNG_TYPE)
            .putExtra(Intent.EXTRA_STREAM, uri)
            .putExtra(Intent.EXTRA_TEXT, "$title — $text\n\n${context.getString(R.string.share_footer)}")
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivitySafely(
            Intent.createChooser(send, context.getString(R.string.share_item, title))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }

    private fun localDescription(item: CulturalItem, khmer: Boolean): String =
        if (khmer) item.khmer?.shortDescription ?: item.shortDescription else item.shortDescription

    private suspend fun loadPhoto(context: Context, item: CulturalItem): Bitmap? {
        val request = ImageRequest.Builder(context)
            .data(item.imageUrl)
            .size(WIDTH, PHOTO_HEIGHT)
            .allowHardware(false)
            .build()
        val result = context.imageLoader.execute(request) as? SuccessResult ?: return null
        return (result.drawable as? BitmapDrawable)?.bitmap
    }

    internal fun draw(context: Context, item: CulturalItem, photo: Bitmap?, khmer: Boolean, accent: Int): Bitmap {
        val bitmap = createBitmap(WIDTH, HEIGHT)
        val canvas = Canvas(bitmap)
        canvas.drawColor(BACKGROUND_COLOR)

        if (photo != null && photo.width > 0 && photo.height > 0) {
            val scale = maxOf(WIDTH / photo.width.toFloat(), PHOTO_HEIGHT / photo.height.toFloat())
            val matrix = Matrix().apply {
                setScale(scale, scale)
                postTranslate((WIDTH - photo.width * scale) / 2f, (PHOTO_HEIGHT - photo.height * scale) / 2f)
            }
            val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply {
                shader = BitmapShader(photo, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP).apply { setLocalMatrix(matrix) }
            }
            canvas.drawRect(0f, 0f, WIDTH.toFloat(), PHOTO_HEIGHT.toFloat(), paint)
        }
        val fade = Paint().apply {
            shader = LinearGradient(
                0f, PHOTO_HEIGHT * FADE_START, 0f, PHOTO_HEIGHT.toFloat(),
                BACKGROUND_CLEAR, BACKGROUND_COLOR, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, WIDTH.toFloat(), PHOTO_HEIGHT.toFloat(), fade)

        val textWidth = (WIDTH - 2 * MARGIN).toInt()
        var y = PHOTO_HEIGHT - TEXT_START_OFFSET
        val first = if (khmer) item.khmerTitle else item.title
        val second = if (khmer) item.title else item.khmerTitle

        y += drawText(canvas, first, textPaint(TITLE_SIZE, TITLE_COLOR, bold = true), textWidth, y, TITLE_LINES)
        y += TITLE_GAP
        y += drawText(canvas, second, textPaint(SUBTITLE_SIZE, accent, bold = true), textWidth, y, SUBTITLE_LINES)
        y += DESCRIPTION_GAP
        drawText(canvas, localDescription(item, khmer), textPaint(DESCRIPTION_SIZE, DESCRIPTION_COLOR), textWidth, y, DESCRIPTION_LINES)

        item.imageCredit?.takeIf { it.license.startsWith(CREDIT_LICENSE_PREFIX) }?.let { credit ->
            val creditPaint = textPaint(CREDIT_SIZE, CREDIT_COLOR)
            val text = context.getString(R.string.photo_credit, credit.author, credit.license)
            canvas.drawText(
                TextUtils.ellipsize(text, creditPaint, WIDTH - 2 * MARGIN, TextUtils.TruncateAt.END).toString(),
                MARGIN,
                HEIGHT - MARGIN - CREDIT_BOTTOM_OFFSET,
                creditPaint,
            )
        }

        val footer = textPaint(FOOTER_SIZE, accent, bold = true)
        canvas.drawText(context.getString(R.string.share_footer), MARGIN, HEIGHT - MARGIN, footer)
        return bitmap
    }

    private fun textPaint(size: Float, color: Int, bold: Boolean = false) =
        TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = size
            this.color = color
            typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        }

    private fun drawText(canvas: Canvas, text: String, paint: TextPaint, width: Int, top: Float, maxLines: Int): Float {
        if (text.isEmpty()) return 0f
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, width)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setMaxLines(maxLines)
            .setEllipsize(TextUtils.TruncateAt.END)
            .setLineSpacing(0f, LINE_SPACING)
            .build()
        canvas.withTranslation(MARGIN, top) { layout.draw(this) }
        return layout.height.toFloat()
    }
}
