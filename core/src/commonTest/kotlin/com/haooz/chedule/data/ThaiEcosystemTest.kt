package com.haooz.chedule.data

import com.haooz.chedule.data.ai.AiProviders
import com.haooz.chedule.data.ai.OcrMediaPage
import com.haooz.chedule.data.ai.ScheduleOcrClient
import com.haooz.chedule.data.holiday.ExamPeriodKind
import com.haooz.chedule.data.holiday.HolidayEntry
import com.haooz.chedule.data.holiday.HolidayManager
import com.haooz.chedule.data.holiday.ThaiHolidayProvider
import com.haooz.chedule.data.school.AdapterData
import com.haooz.chedule.data.school.SchoolRepository
import com.haooz.chedule.data.school.ThaiEduPresets
import com.haooz.chedule.data.storage.AppStorage
import com.haooz.chedule.data.storage.InMemoryKeyValueStore
import kotlinx.datetime.LocalDate
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ThaiEcosystemTest {

    @Test
    fun builtInThaiHolidaysMergeConsecutiveSongkranAndInclude2026() {
        val entries2026 = ThaiHolidayProvider.builtInForYear(2026)
        assertTrue(entries2026.isNotEmpty())
        val songkran = entries2026.firstOrNull { it.date == "2026-04-13" }
        assertNotNull(songkran)
        assertEquals("2026-04-15", songkran.endDate)
        assertTrue(songkran.name.contains("สงกรานต์"))
    }

    @Test
    fun nagerDateJsonMergesWithBuiltInBuddhistAndSubHolidays() {
        val sampleJson = """
            [
              {"date":"2026-01-01","localName":"วันขึ้นปีใหม่","name":"New Year's Day"},
              {"date":"2026-05-01","localName":"วันแรงงานแห่งชาติ","name":"National Labour Day"}
            ]
        """.trimIndent()
        val parsed = ThaiHolidayProvider.parseNagerDateResponseOrThrow(sampleJson, 2026)
        assertTrue(parsed.any { it.date == "2026-01-01" && it.name == "วันขึ้นปีใหม่" })
        // Merged built-in Buddhist holiday even when Nager response omits it
        assertTrue(parsed.any { it.date == "2026-03-03" && it.name.contains("มาฆบูชา") })
    }

    @Test
    fun examPeriodEntryCreatesCustomHolidayRange() {
        val entry = ThaiHolidayProvider.createExamPeriodEntry(
            startDate = LocalDate(2026, 10, 5),
            daysCount = 5,
            kind = ExamPeriodKind.MIDTERM,
            isThai = true,
        )
        assertEquals("2026-10-05", entry.date)
        assertEquals("2026-10-09", entry.endDate)
        assertEquals(HolidayEntry.TYPE_HOLIDAY, entry.type)
        assertTrue(entry.custom)
        assertTrue(entry.name.contains("กลางภาค"))
    }

    @Test
    fun ocrBase64EncoderAndVisionMessagesMatchExpectedSchema() {
        assertEquals("", ScheduleOcrClient.encodeBase64(byteArrayOf()))
        assertEquals("SGVsbG8=", ScheduleOcrClient.encodeBase64("Hello".encodeToByteArray()))
        assertEquals("TQ==", ScheduleOcrClient.encodeBase64("M".encodeToByteArray()))

        val msgs = ScheduleOcrClient.buildVisionMessages(
            pages = listOf(OcrMediaPage(byteArrayOf(1, 2, 3), "image/jpeg", "p1")),
            defaultTotalWeeks = 16,
            morningCount = 4,
            afternoonCount = 4,
            eveningCount = 2,
        )
        assertEquals(2, msgs.size)
        val userObj = msgs[1] as JsonObject
        val content = userObj["content"] as JsonArray
        assertEquals(2, content.size)
        val imgPart = content[1] as JsonObject
        assertEquals("image_url", imgPart["type"]?.jsonPrimitive?.content)
        val url = (imgPart["image_url"] as JsonObject)["url"]?.jsonPrimitive?.content.orEmpty()
        assertTrue(url.startsWith("data:image/jpeg;base64,"))
    }

    @Test
    fun ocrOutputNormalizerStripsCodeFencesAndPreamble() {
        val raw = """
            Here is your schedule:
            ```text
            Morning sections=4
            Afternoon sections=4
            Evening sections=2
            แคลคูลัส 1|SCL-301|อ.สมชาย|1|1|2|1-16
            ```
        """.trimIndent()
        val clean = ScheduleOcrClient.normalizeOcrOutput(raw)
        val lines = clean.lines()
        assertEquals(4, lines.size)
        assertEquals("Morning sections=4", lines[0])
        assertEquals("แคลคูลัส 1|SCL-301|อ.สมชาย|1|1|2|1-16", lines[3])
    }

    @Test
    fun thaiEduPresetsExposeSgsAndMajorUniversityScripts() {
        assertTrue(ThaiEduPresets.schools.size >= 10)
        val sgs = ThaiEduPresets.schools.firstOrNull { it.id == "th_sgs_obec" }
        assertNotNull(sgs)
        assertEquals(AdapterData.SOURCE_THAI_PRESET, sgs.adapters.first().source)
        val sgsJs = ThaiEduPresets.scriptFor(sgs.adapters.first().assetJsPath)
        assertNotNull(sgsJs)
        assertTrue(sgsJs.contains("shiguangBridgePromise"))
        assertTrue(sgsJs.contains("saveImportedCourses"))

        val regJs = ThaiEduPresets.scriptFor(ThaiEduPresets.SCRIPT_REG)
        assertNotNull(regJs)
        assertTrue(regJs.contains("parseThaiDay"))
        assertTrue(regJs.contains("isCustomTime"))
    }

    @Test
    fun thailandAndGlobalDefaultsExcludeChinaEndpointsAndUniversities() {
        val store = InMemoryKeyValueStore()
        AppStorage.init { store }

        // School picker exposes ONLY Thai & Global presets (no Chinese mainland universities)
        val uiSchools = SchoolRepository().getSchoolsWithThaiPresets()
        assertEquals(ThaiEduPresets.schools.size, uiSchools.size)
        assertTrue(uiSchools.all { it.resourceFolder == ThaiEduPresets.RESOURCE_FOLDER })

        // Holiday sources expose only Thai & Global Nager.Date URLs (no CN/apihubs)
        assertEquals(HolidayManager.SOURCE_THAI_CALENDAR, HolidayManager.DEFAULT_SOURCE)
        assertTrue(HolidayManager.sourceUrlFor(2026).contains("/TH"))
        val parsedGlobal = ThaiHolidayProvider.parseNagerDateGlobalResponseOrThrow(
            """[{"date":"2026-01-01","localName":"New Year's Day","name":"New Year's Day"}]""",
        )
        assertEquals(1, parsedGlobal.size)

        // Global AI providers exclude China mainland endpoints (mimo/glm/kimi/qwen/etc.)
        val providerIds = AiProviders.presets.map { it.id }.toSet()
        assertTrue("gemini" in providerIds && "gpt" in providerIds && "claude" in providerIds)
        assertTrue("mimo" !in providerIds && "glm" !in providerIds && "qwen" !in providerIds)
    }
}
