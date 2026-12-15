package com.haooz.chedule.data.ai

import com.haooz.chedule.data.platform.HttpService
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/** Single rendered image/PDF page prepared for multimodal Vision OCR. */
data class OcrMediaPage(
    val bytes: ByteArray,
    val mimeType: String = "image/jpeg",
    val label: String = "",
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is OcrMediaPage) return false
        return mimeType == other.mimeType && label == other.label && bytes.contentEquals(other.bytes)
    }

    override fun hashCode(): Int = 31 * (31 * bytes.contentHashCode() + mimeType.hashCode()) + label.hashCode()
}

/**
 * Multimodal Vision OCR timetable extractor.
 *
 * Reuses the user's configured OpenAI-compatible BYOK provider ([AiDirectClient],
 * e.g. Gemini / GPT / Qwen-VL / MiMo / custom endpoint) and outputs structured lines
 * compatible with `AiImportScreen` (`Morning sections=...` + `Course|Room|Teacher|Day|Start|End|Weeks`).
 */
object ScheduleOcrClient {

    private const val BASE64_ALPHABET =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    /** Extracts a structured timetable from one or more timetable images / rendered PDF pages. */
    suspend fun extractScheduleFromMedia(
        http: HttpService,
        pages: List<OcrMediaPage>,
        defaultTotalWeeks: Int = 16,
        morningCount: Int = 4,
        afternoonCount: Int = 4,
        eveningCount: Int = 2,
        configOverride: AiByokConfig? = null,
    ): AiResult<String> {
        if (pages.isEmpty()) return AiResult.Error("No image or PDF pages provided")
        val cfg = configOverride ?: AiByokStore.load()
        if (!cfg.isUsable) {
            return AiResult.Error("Missing AI provider API key (configure in Settings -> AI Features)")
        }
        val messages = buildVisionMessages(
            pages = pages,
            defaultTotalWeeks = defaultTotalWeeks,
            morningCount = morningCount,
            afternoonCount = afternoonCount,
            eveningCount = eveningCount,
        )
        return when (
            val result = AiDirectClient(http).complete(
                cfg = cfg,
                messages = messages,
                temperature = 0.0,
                maxTokens = 4096,
                reasoningEffort = "none",
            )
        ) {
            is AiResult.Error -> result
            is AiResult.Ok -> {
                val normalized = normalizeOcrOutput(result.value)
                if (normalized.isBlank()) {
                    AiResult.Error("Vision model returned empty timetable output")
                } else {
                    AiResult.Ok(normalized)
                }
            }
        }
    }

    internal fun buildVisionMessages(
        pages: List<OcrMediaPage>,
        defaultTotalWeeks: Int,
        morningCount: Int,
        afternoonCount: Int,
        eveningCount: Int,
    ): JsonArray = buildJsonArray {
        add(buildJsonObject {
            put("role", "system")
            put(
                "content",
                "You are a precision timetable OCR parser for Thai, English, and Chinese school/university schedules. " +
                    "Output ONLY raw structured text lines with NO markdown fences, NO explanations, and NO extra commentary.",
            )
        })
        add(buildJsonObject {
            put("role", "user")
            put("content", buildJsonArray {
                add(buildJsonObject {
                    put("type", "text")
                    put(
                        "text",
                        buildPrompt(
                            defaultTotalWeeks = defaultTotalWeeks,
                            morningCount = morningCount,
                            afternoonCount = afternoonCount,
                            eveningCount = eveningCount,
                        ),
                    )
                })
                pages.forEach { page ->
                    val b64 = encodeBase64(page.bytes)
                    add(buildJsonObject {
                        put("type", "image_url")
                        put("image_url", buildJsonObject {
                            put("url", "data:${page.mimeType};base64,$b64")
                        })
                    })
                }
            })
        })
    }

    internal fun buildPrompt(
        defaultTotalWeeks: Int,
        morningCount: Int,
        afternoonCount: Int,
        eveningCount: Int,
    ): String {
        val total = (morningCount + afternoonCount + eveningCount).coerceAtLeast(10)
        return """
            Read every class block from the attached timetable image/PDF page(s) and output strictly in this format:

            Morning sections=$morningCount
            Afternoon sections=$afternoonCount
            Evening sections=$eveningCount
            (Optional if exact slot clock ranges are visible on the timetable grid; use relative 1-based slot numbers per period block:)
            Morning times=1:08:00-08:50,2:09:00-09:50
            Afternoon times=1:13:00-13:50
            Evening times=1:18:00-18:50

            Then output one line per class occurrence with EXACTLY 7 pipe-separated fields:
            CourseName|Classroom|Teacher|DayOfWeek|StartSection|EndSection|Weeks

            Rules:
            1. Preserve original Thai/English/Chinese course name, room code (e.g. SCL-301, อาคาร 4-202), and instructor name (leave Classroom or Teacher empty if unreadable, still keep 7 fields with '|').
            2. DayOfWeek must be integer 1..7 (Monday/จันทร์/จ.=1, Tuesday/อังคาร/อ.=2, Wednesday/พุธ/พ.=3, Thursday/พฤหัสบดี/พฤ.=4, Friday/ศุกร์/ศ.=5, Saturday/เสาร์/ส.=6, Sunday/อาทิตย์/อา.=7).
            3. StartSection and EndSection are global 1..$total integers (Morning=1..MorningSections, Afternoon starts at MorningSections+1, etc.). Adjust Morning/Afternoon/Evening counts if the timetable clearly has more slots, and align each class's clock time cleanly to sequential sections.
            4. Weeks: comma/range list like 1-$defaultTotalWeeks if not explicitly printed on the sheet.
            5. Output raw lines only. No bullets, no markdown ``` blocks, no header/footer explanation.
        """.trimIndent()
    }

    /** Strips accidental markdown fences and conversational intro lines before the first config or pipe line. */
    internal fun normalizeOcrOutput(raw: String): String {
        val cleanedLines = raw
            .replace("\r\n", "\n")
            .lines()
            .map { it.trim() }
            .filterNot { it.startsWith("```") }
        val filtered = cleanedLines.filter { line ->
            if (line.isBlank()) return@filter false
            line.contains("|") || (line.contains("=") && line.substringBefore("=").trim().lowercase().let { key ->
                key.endsWith("sections") || key.endsWith("times") ||
                    key in setOf("上午节数", "下午节数", "晚上节数", "上午时间", "下午时间", "晚上时间", "คาบเช้า", "คาบบ่าย", "คาบค่ำ", "เวลาเช้า", "เวลาบ่าย", "เวลาค่ำ")
            })
        }
        return if (filtered.isNotEmpty()) filtered.joinToString("\n") else cleanedLines.joinToString("\n").trim()
    }

    /** Pure-Kotlin RFC 4648 Base64 encoder safe across all KMP targets (Android / JVM / iOS). */
    internal fun encodeBase64(bytes: ByteArray): String {
        if (bytes.isEmpty()) return ""
        val out = StringBuilder(((bytes.size + 2) / 3) * 4)
        var i = 0
        while (i < bytes.size) {
            val b0 = bytes[i].toInt() and 0xFF
            val hasB1 = i + 1 < bytes.size
            val hasB2 = i + 2 < bytes.size
            val b1 = if (hasB1) bytes[i + 1].toInt() and 0xFF else 0
            val b2 = if (hasB2) bytes[i + 2].toInt() and 0xFF else 0
            val triple = (b0 shl 16) or (b1 shl 8) or b2
            out.append(BASE64_ALPHABET[(triple ushr 18) and 0x3F])
            out.append(BASE64_ALPHABET[(triple ushr 12) and 0x3F])
            out.append(if (hasB1) BASE64_ALPHABET[(triple ushr 6) and 0x3F] else '=')
            out.append(if (hasB2) BASE64_ALPHABET[triple and 0x3F] else '=')
            i += 3
        }
        return out.toString()
    }
}
