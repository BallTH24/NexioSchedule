package com.haooz.chedule.ui.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.haooz.chedule.data.ai.OcrMediaPage
import java.io.ByteArrayOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val MAX_IMAGE_EDGE_PX = 1600
private const val MAX_PDF_PAGES = 3
private const val JPEG_QUALITY = 85

/**
 * Android document picker returning downsampled JPEG [OcrMediaPage] items
 * from gallery images or multi-page PDF timetables (via [PdfRenderer]).
 */
@Composable
fun rememberScheduleOcrPicker(): ((List<OcrMediaPage>) -> Unit) -> Unit {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var pendingCallback by remember { mutableStateOf<((List<OcrMediaPage>) -> Unit)?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        val callback = pendingCallback
        pendingCallback = null
        if (uri == null || callback == null) {
            callback?.invoke(emptyList())
            return@rememberLauncherForActivityResult
        }
        scope.launch {
            val pages = withContext(Dispatchers.IO) {
                loadOcrMediaPages(context, uri)
            }
            callback(pages)
        }
    }

    return remember(launcher) {
        { onPicked ->
            pendingCallback = onPicked
            launcher.launch(arrayOf("image/*", "application/pdf"))
        }
    }
}

private fun loadOcrMediaPages(context: Context, uri: Uri): List<OcrMediaPage> {
    val mime = context.contentResolver.getType(uri)?.lowercase().orEmpty()
    val name = queryDisplayName(context, uri).lowercase()
    val isPdf = mime == "application/pdf" || name.endsWith(".pdf")
    return if (isPdf) renderPdfPages(context, uri) else listOfNotNull(decodeImagePage(context, uri))
}

private fun renderPdfPages(context: Context, uri: Uri): List<OcrMediaPage> = runCatching {
    val pfd = context.contentResolver.openFileDescriptor(uri, "r") ?: return emptyList()
    pfd.use { descriptor ->
        PdfRenderer(descriptor).use { renderer ->
            val count = minOf(renderer.pageCount, MAX_PDF_PAGES)
            val result = ArrayList<OcrMediaPage>(count)
            for (index in 0 until count) {
                renderer.openPage(index).use { page ->
                    val targetWidth = 1440
                    val scale = targetWidth.toFloat() / page.width.coerceAtLeast(1)
                    val targetHeight = (page.height * scale).toInt().coerceIn(240, 2400)
                    val bitmap = Bitmap.createBitmap(targetWidth, targetHeight, Bitmap.Config.ARGB_8888)
                    Canvas(bitmap).drawColor(Color.WHITE)
                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    val bytes = bitmap.toJpegBytes()
                    bitmap.recycle()
                    result += OcrMediaPage(bytes = bytes, mimeType = "image/jpeg", label = "pdf-${index + 1}")
                }
            }
            result
        }
    }
}.getOrDefault(emptyList())

private fun decodeImagePage(context: Context, uri: Uri): OcrMediaPage? = runCatching {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    context.contentResolver.openInputStream(uri)?.use { stream ->
        BitmapFactory.decodeStream(stream, null, bounds)
    }
    var sampleSize = 1
    while (
        bounds.outWidth / sampleSize > MAX_IMAGE_EDGE_PX ||
        bounds.outHeight / sampleSize > MAX_IMAGE_EDGE_PX
    ) {
        sampleSize *= 2
    }
    val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
    val decoded = context.contentResolver.openInputStream(uri)?.use { stream ->
        BitmapFactory.decodeStream(stream, null, decodeOpts)
    } ?: return null
    val bytes = decoded.toJpegBytes()
    decoded.recycle()
    OcrMediaPage(bytes = bytes, mimeType = "image/jpeg", label = "image")
}.getOrNull()

private fun Bitmap.toJpegBytes(): ByteArray = ByteArrayOutputStream().use { out ->
    compress(Bitmap.CompressFormat.JPEG, JPEG_QUALITY, out)
    out.toByteArray()
}

private fun queryDisplayName(context: Context, uri: Uri): String = runCatching {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) cursor.getString(0).orEmpty() else ""
    }.orEmpty()
}.getOrDefault("")
