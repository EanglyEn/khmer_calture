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
import androidx.core.content.FileProvider
import coil.imageLoader
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Shares an item as a picture card: its photo, its name in both languages, the short description
 * and the app's name, in a 4:5 image that fits Facebook, Instagram and Telegram.
 */
object ShareCard {

    private const val WIDTH = 1080
    private const val HEIGHT = 1350
    private const val PHOTO_HEIGHT = 800
    private const val MARGIN = 64f

    /**
     * Draws the card and opens Android's share menu. [khmer] puts the Khmer name and description
     * first; [accentColor] (an ARGB int) colours the second name and the footer.
     */
    suspend fun share(context: Context, item: CulturalItem, khmer: Boolean, accentColor: Int) {
        val photo = loadPhoto(context, item)
        val file = withContext(Dispatchers.Default) {
            val bitmap = draw(context, item, photo, khmer, accentColor)
            withContext(Dispatchers.IO) {
                val dir = File(context.cacheDir, "shared").apply { mkdirs() }
                File(dir, "${item.id}.png").also { out ->
                    out.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
                }
            }
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val title = if (khmer) item.khmerTitle else item.title
        val text = if (khmer) item.khmer?.shortDescription ?: item.shortDescription else item.shortDescription
        val send = Intent(Intent.ACTION_SEND)
            .setType("image/png")
            .putExtra(Intent.EXTRA_STREAM, uri)
            .putExtra(Intent.EXTRA_TEXT, "$title — $text\n\n${context.getString(R.string.share_footer)}")
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivity(
            Intent.createChooser(send, context.getString(R.string.share_item, title))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }

    /** The item's photo from the app's image cache (downloaded if needed); null if it can't load. */
    private suspend fun loadPhoto(context: Context, item: CulturalItem): Bitmap? {
        val request = ImageRequest.Builder(context)
            .data(item.imageUrl)
            .size(WIDTH, PHOTO_HEIGHT)
            .allowHardware(false) // the bitmap is drawn on a software canvas below
            .build()
        val result = context.imageLoader.execute(request) as? SuccessResult ?: return null
        return (result.drawable as? BitmapDrawable)?.bitmap
    }

    private fun draw(context: Context, item: CulturalItem, photo: Bitmap?, khmer: Boolean, accent: Int): Bitmap {
        val bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(0xFF1E1912.toInt())

        // Photo, cropped to fill the top part.
        if (photo != null) {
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
        // Fade the photo into the dark panel underneath.
        val fade = Paint().apply {
            shader = LinearGradient(
                0f, PHOTO_HEIGHT * 0.55f, 0f, PHOTO_HEIGHT.toFloat(),
                0x001E1912, 0xFF1E1912.toInt(), Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, WIDTH.toFloat(), PHOTO_HEIGHT.toFloat(), fade)

        val textWidth = (WIDTH - 2 * MARGIN).toInt()
        var y = PHOTO_HEIGHT - 130f
        val first = if (khmer) item.khmerTitle else item.title
        val second = if (khmer) item.title else item.khmerTitle
        val description = if (khmer) item.khmer?.shortDescription ?: item.shortDescription else item.shortDescription

        y += drawText(canvas, first, textPaint(76f, 0xFFFFFFFF.toInt(), bold = true), textWidth, y, maxLines = 2)
        y += 8f
        y += drawText(canvas, second, textPaint(46f, accent, bold = true), textWidth, y, maxLines = 1)
        y += 28f
        drawText(canvas, description, textPaint(40f, 0xFFE8DED2.toInt()), textWidth, y, maxLines = 5)

        // A shared picture leaves the app, so photos whose licence asks for credit (CC BY and
        // CC BY-SA) carry it on the picture itself. Public-domain and CC0 photos need none.
        item.imageCredit?.takeIf { it.license.startsWith("CC BY") }?.let { credit ->
            val creditPaint = textPaint(24f, 0x99E8DED2.toInt())
            val text = context.getString(R.string.photo_credit, credit.author, credit.license)
            canvas.drawText(
                android.text.TextUtils.ellipsize(text, creditPaint, WIDTH - 2 * MARGIN, android.text.TextUtils.TruncateAt.END).toString(),
                MARGIN,
                HEIGHT - MARGIN - 56f,
                creditPaint,
            )
        }

        // Footer: the app's name in both languages.
        val footer = textPaint(32f, accent, bold = true)
        canvas.drawText(context.getString(R.string.share_footer), MARGIN, HEIGHT - MARGIN, footer)
        return bitmap
    }

    private fun textPaint(size: Float, color: Int, bold: Boolean = false) =
        TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = size
            this.color = color
            typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        }

    /** Draws wrapped text at [top]; returns the height it took. */
    private fun drawText(canvas: Canvas, text: String, paint: TextPaint, width: Int, top: Float, maxLines: Int): Float {
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, width)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setMaxLines(maxLines)
            .setEllipsize(android.text.TextUtils.TruncateAt.END)
            .setLineSpacing(0f, 1.1f)
            .build()
        canvas.save()
        canvas.translate(MARGIN, top)
        layout.draw(canvas)
        canvas.restore()
        return layout.height.toFloat()
    }
}
