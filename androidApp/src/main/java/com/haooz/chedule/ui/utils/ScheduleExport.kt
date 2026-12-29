package com.haooz.chedule.ui.utils

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.media.MediaScannerConnection
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.text.TextPaint
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.google.gson.GsonBuilder
import com.haooz.chedule.R
import com.haooz.chedule.data.platform.ApiEndpoints
import com.haooz.chedule.data.platform.DisplayLang
import com.haooz.chedule.data.platform.showToast
import com.haooz.chedule.data.repo.CourseRepository
import com.haooz.chedule.i18n.AndroidMiscStr
import com.haooz.chedule.i18n.BackupStr
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

// ════════════════════════════════════════════════════════════════════════
//  课表导出 —— 单文件全包（分享给其他 App / 分享口令）
//
//  完整链路：1. [buildShareScheduleMap] 等从 [CourseRepository] 组装分享 JSON；2. [ShareCodeApi] 创建 / 按口令取回（网络）；
//  3. [ShareImageGenerator] 生成口令卡片图；4. [performScheduleShare] 串起全流程（生成口令 → 复制 → 出图 → 分享）。
//  导入侧的 `parseShare*` 全套与分享 JSON 字段契约定义在 `ScheduleImport.kt`，改字段名时两文件都要改。
//  备份 / 恢复属另一套格式与生命周期，见 `ScheduleBackup.kt`。
// ════════════════════════════════════════════════════════════════════════

// ── 1. 分享数据组装（读取课表 → JSON）─────────────────────────
//
// buildShareScheduleMap / courseToShareMap / ShareCourseWeekModel 等 2026-10-11
// 已迁 :ui-shared（同包名，本文件直接可见，无需 import）
// —— 见 ui/utils/ShareScheduleCodec.kt。
// 它们只碰 CourseRepository + Map<String, Any>；留在本文件会让共享页反向依赖
// 本文件的 OkHttp / Gson / Bitmap（口令接口与出图都在这里）。

// ── 2 & 3. 口令接口 + 分享卡片图片 ────────────────────────────

/**
 * 课表分享口令接口。
 *
 * 创建（[createShare]）属导出、取回（[fetchShare]）属导入，但共用同一服务端地址与 OkHttp 客户端，
 * 故 object 整体留在本文件；导入侧（`ScheduleImport.kt`）直接调用 [fetchShare]，不重复定义。
 */
object ShareCodeApi {
    // 统一走域名 HTTPS；明文 3000 只保留给老版本兼容
    private const val BASE_URL = ApiEndpoints.SHARE

    private val client = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .callTimeout(30, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true)
        .build()

    data class CreateResult(
        val code: String,
        val scheduleName: String,
        val expiresInSeconds: Int,
    )

    data class FetchResult(
        val code: String,
        val scheduleName: String,
        val scheduleData: Map<String, Any>,
    )

    /**
     * 上传课表创建分享口令。
     * @param scheduleJson 已序列化的课表 JSON 字符串
     */
    suspend fun createShare(
        scheduleName: String,
        scheduleJson: String,
    ): Result<CreateResult> = withContext(Dispatchers.IO) {
        try {
            val payload = JSONObject().apply {
                put("schedule_name", scheduleName)
                put("schedule_data", JSONObject(scheduleJson))
            }
            val body = payload.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder().url(BASE_URL).post(body).build()
            client.newCall(request).execute().use { resp ->
                val text = resp.body.string()
                if (!resp.isSuccessful) {
                    val err = try {
                        JSONObject(text).optString("error")
                    } catch (_: Exception) {
                        ""
                    }
                    return@withContext Result.failure(
                        IllegalStateException(err.ifBlank { AndroidMiscStr.serverErrorHttpN(resp.code) })
                    )
                }
                val json = JSONObject(text)
                val code = json.optString("code")
                if (code.isBlank()) {
                    return@withContext Result.failure(IllegalStateException(AndroidMiscStr.serverNoCodeReturned()))
                }
                Result.success(
                    CreateResult(
                        code = code,
                        scheduleName = json.optString("schedule_name").ifBlank { scheduleName },
                        expiresInSeconds = json.optInt("expires_in", 1800),
                    )
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    /** 按口令取回课表数据（**导入侧入口**，结果交给 `ScheduleImport.kt` 的 `parseShare*` 解析） */
    suspend fun fetchShare(code: String): Result<FetchResult> = withContext(Dispatchers.IO) {
        try {
            val trimmed = code.trim()
            if (trimmed.isBlank()) {
                return@withContext Result.failure(IllegalArgumentException(BackupStr.enterShareCode()))
            }
            val url = "$BASE_URL?code=${java.net.URLEncoder.encode(trimmed, "UTF-8")}"
            val request = Request.Builder().url(url).get().build()
            client.newCall(request).execute().use { resp ->
                val text = resp.body.string()
                val json = try {
                    JSONObject(text)
                } catch (_: Exception) {
                    null
                }
                if (!resp.isSuccessful) {
                    val err = json?.optString("error").orEmpty()
                    return@withContext Result.failure(
                        IllegalStateException(
                            err.ifBlank {
                                when (resp.code) {
                                    404 -> BackupStr.shareCodeNotFound()
                                    else -> AndroidMiscStr.serverErrorHttpN(resp.code)
                                }
                            }
                        )
                    )
                }
                if (json == null || !json.optBoolean("ok", false)) {
                    return@withContext Result.failure(IllegalStateException(BackupStr.shareCodeNotFound()))
                }
                @Suppress("UNCHECKED_CAST")
                val data = json.optJSONObject("schedule_data")?.let { obj ->
                    val type = object : com.google.gson.reflect.TypeToken<Map<String, Any>>() {}.type
                    com.google.gson.Gson().fromJson<Map<String, Any>>(obj.toString(), type)
                }
                if (data == null) {
                    return@withContext Result.failure(IllegalStateException(AndroidMiscStr.scheduleDataInvalid()))
                }
                Result.success(
                    FetchResult(
                        code = json.optString("code").ifBlank { trimmed },
                        scheduleName = json.optString("schedule_name").ifBlank { AndroidMiscStr.sharedScheduleName() },
                        scheduleData = data,
                    )
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

/**
 * Procedural share card generator (1417x1417) rendered cleanly in TH/EN without Chinese bitmap text.
 */
object ShareImageGenerator {
    private const val CARD_SIZE = 1417
    private const val CODE_BOX_LEFT = 121f
    private const val CODE_BOX_TOP = 600f
    private const val CODE_BOX_RIGHT = 1296f
    private const val CODE_BOX_BOTTOM = 775f

    /** Draw localized TH/EN share card with system typeface for full Thai glyph rendering. */
    fun generateCard(context: Context, code: String): Bitmap? {
        return try {
            val isThai = DisplayLang.tag == "th"
            val bitmap = Bitmap.createBitmap(CARD_SIZE, CARD_SIZE, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            canvas.drawColor(Color.rgb(255, 248, 236))

            // App icon badge (top-left)
            val iconDrawable = ContextCompat.getDrawable(context, R.mipmap.nexio_schedule)
            if (iconDrawable != null) {
                val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.WHITE
                }
                canvas.drawRoundRect(RectF(88f, 70f, 238f, 220f), 40f, 40f, badgePaint)
                iconDrawable.setBounds(104, 86, 222, 204)
                iconDrawable.draw(canvas)
            }

            // Title: "Nexio Schedule" with soft gradient
            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                textSize = 84f
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
                shader = LinearGradient(
                    276f, 0f, 980f, 0f,
                    intArrayOf(Color.rgb(236, 114, 186), Color.rgb(79, 134, 247)),
                    null,
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawText("Nexio Schedule", 276f, 174f, titlePaint)

            // Header prompt
            val headerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(28, 28, 30)
                textSize = if (isThai) 64f else 66f
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
            }
            val headerText = if (isThai) "รหัสแชร์ตารางเรียน:" else "Share code:"
            canvas.drawText(headerText, 121f, 540f, headerPaint)

            // Rounded white code box
            val boxRect = RectF(CODE_BOX_LEFT, CODE_BOX_TOP, CODE_BOX_RIGHT, CODE_BOX_BOTTOM)
            val boxPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
            }
            canvas.drawRoundRect(boxRect, 42f, 42f, boxPaint)

            // Code text centered inside box (never modifies actual share code string)
            val boxWidth = CODE_BOX_RIGHT - CODE_BOX_LEFT
            val boxHeight = CODE_BOX_BOTTOM - CODE_BOX_TOP
            val centerX = (CODE_BOX_LEFT + CODE_BOX_RIGHT) / 2f
            val centerY = (CODE_BOX_TOP + CODE_BOX_BOTTOM) / 2f

            val codePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(28, 28, 30)
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
                textAlign = Paint.Align.CENTER
                val heightCap = boxHeight * 0.50f
                val widthCap = if (code.isNotEmpty()) (boxWidth - 80f) / (code.length * 0.85f) else heightCap
                textSize = minOf(heightCap, widthCap).coerceAtLeast(36f)
            }
            val bounds = Rect()
            codePaint.getTextBounds(code, 0, code.length, bounds)
            canvas.drawText(code, centerX, centerY - bounds.exactCenterY(), codePaint)

            // Expiry note
            val notePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(120, 120, 126)
                textSize = if (isThai) 46f else 44f
                typeface = Typeface.create("sans-serif", Typeface.NORMAL)
            }
            val noteText = if (isThai) "(รหัสนี้ใช้ได้ภายใน 30 นาที)" else "(Valid for 30 minutes)"
            canvas.drawText(noteText, 121f, 868f, notePaint)

            // Bottom slogan
            val sloganLine1 = if (isThai) "จัดตารางเรียนทุกวัน" else "Organize every class day"
            val sloganLine2 = if (isThai) "ได้อย่างเป็นระเบียบ" else "cleanly and effortlessly"
            val sloganPaint1 = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(28, 28, 30)
                textSize = if (isThai) 60f else 56f
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
            }
            val sloganPaint2 = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(42, 134, 248)
                textSize = if (isThai) 60f else 56f
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
            }
            canvas.drawText(sloganLine1, 121f, 1185f, sloganPaint1)
            canvas.drawText(sloganLine2, 121f, 1272f, sloganPaint2)

            // Subtle package attribution
            val footerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(142, 142, 147)
                textSize = 30f
                textAlign = Paint.Align.RIGHT
                typeface = Typeface.create("sans-serif", Typeface.NORMAL)
            }
            canvas.drawText("com.haooz.chedule.th", 1296f, 1342f, footerPaint)

            bitmap
        } catch (_: Exception) {
            null
        }
    }

    /**
     * 生成分享卡片并写入 cache/share/，返回 FileProvider 可用的 content Uri。
     */
    fun writeShareImage(context: Context, code: String): android.net.Uri? {
        val bitmap = generateCard(context, code) ?: return null
        return try {
            val dir = File(context.cacheDir, "share").apply { mkdirs() }
            // 文件名只用安全字符，避免口令里的中文/符号导致路径问题
            val safeName = "share_${System.currentTimeMillis()}.png"
            val file = File(dir, safeName)
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            bitmap.recycle()
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        } catch (_: Exception) {
            null
        }
    }

    /** 系统分享：图片 + 口令文案（[validMinutes] 用服务端返回的 expires_in，别写死） */
    fun shareCard(context: Context, code: String, scheduleName: String, validMinutes: Int): Boolean {
        val uri = writeShareImage(context, code) ?: return false
        val text = AndroidMiscStr.shareTextNN(scheduleName, code, validMinutes)
        val intent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(android.content.Intent.EXTRA_STREAM, uri)
            putExtra(android.content.Intent.EXTRA_TEXT, text)
            addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        return try {
            context.startActivity(
                android.content.Intent.createChooser(intent, AndroidMiscStr.shareScheduleChooser()).apply {
                    addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
            true
        } catch (_: Exception) {
            false
        }
    }
}

// ── 3.5 课表图片保存 ─────────────────────────────────────────────

/**
 * 把学期课表海报写入系统相册（Pictures/NexioSchedule）。
 *
 * Android 10+ 走 MediaStore，无需存储权限；旧版本需要 WRITE_EXTERNAL_STORAGE，
 * 未授权时返回 `false` 由调用方提示。返回 `false` 时调用方提示失败。
 */
fun saveScheduleImageToGallery(context: Context, bitmap: Bitmap): Boolean {
    val fileName = "schedule_${System.currentTimeMillis()}.png"
    return try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val resolver = context.contentResolver
            val values = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                put(
                    MediaStore.Images.Media.RELATIVE_PATH,
                    "${Environment.DIRECTORY_PICTURES}/NexioSchedule"
                )
                put(MediaStore.Images.Media.IS_PENDING, 1)
            }
            val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
                ?: return false
            resolver.openOutputStream(uri)?.use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            } ?: return false
            values.clear()
            values.put(MediaStore.Images.Media.IS_PENDING, 0)
            resolver.update(uri, values, null, null)
        } else {
            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return false
            }
            @Suppress("DEPRECATION")
            val dir = File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
                "NexioSchedule"
            ).apply { mkdirs() }
            val file = File(dir, fileName)
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            @Suppress("DEPRECATION")
            MediaScannerConnection.scanFile(
                context,
                arrayOf(file.absolutePath),
                arrayOf("image/png"),
                null
            )
        }
        true
    } catch (_: Exception) {
        false
    }
}

// ── 4. 全流程：上传 → 复制口令 → 出图 → 唤起系统分享 ────────────

/** 上传课表生成趣味口令并唤起系统分享（确认后调用）；成功后自动复制口令到剪贴板 */
fun performScheduleShare(
    context: Context,
    scope: CoroutineScope,
    scheduleName: String,
    onSharingChanged: (Boolean) -> Unit = {},
) {
    val repository = CourseRepository.getInstance()
    val scheduleMap = buildShareScheduleMap(repository, scheduleName)
    if (scheduleMap == null) {
        showToast(AndroidMiscStr.scheduleEmptyNoShareN(scheduleName))
        return
    }
    onSharingChanged(true)
    scope.launch {
        try {
            showToast(AndroidMiscStr.generatingShareCode())
            val json = GsonBuilder().create().toJson(scheduleMap)
            ShareCodeApi.createShare(scheduleName, json).fold(
                onSuccess = { created ->
                    // 有效期以服务端 expires_in 为准，向上取整到分钟，至少 1
                    val validMinutes = ((created.expiresInSeconds + 59) / 60).coerceAtLeast(1)
                    copyShareCodeToClipboard(context, created.code)
                    val ok = ShareImageGenerator.shareCard(
                        context,
                        created.code,
                        created.scheduleName,
                        validMinutes,
                    )
                    if (ok) {
                        showToast(
                            AndroidMiscStr.codeCopiedValidN(created.code, validMinutes),
                            longDuration = true,
                        )
                    } else {
                        showToast(AndroidMiscStr.codeCopiedImageFailedN(created.code), longDuration = true)
                    }
                },
                onFailure = { e ->
                    showToast(AndroidMiscStr.shareFailedN(e.message ?: AndroidMiscStr.networkErrorShort()))
                }
            )
        } finally {
            onSharingChanged(false)
        }
    }
}
