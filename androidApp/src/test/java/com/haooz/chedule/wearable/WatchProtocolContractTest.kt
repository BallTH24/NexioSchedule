package com.haooz.chedule.wearable

import com.haooz.chedule.data.model.ClassroomLabel
import com.haooz.chedule.data.model.ClassroomLabelRule
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Contract tests for the Watch S4 v4.2 sync protocol:
 * - UTF-8 `replace_chunk` splitting (<= 8 KB per JSON envelope, surrogate-safe round-trip)
 * - Compact course payload labels (`shortName`/`shortLocation` omitting redundant fields)
 * - Two-way quick-action envelopes (`cancel_class_today`, `snooze_reminder`, `action_ack`)
 */
class WatchProtocolContractTest {

    @Test
    fun splitByUtf8Bytes_thaiAndEmoji_staysWithin8KbAndRoundTrips() {
        val sample = "วิชาคณิตศาสตร์ขั้นสูง ห้องปฏิบัติการอาคารวิศวกรรมศาสตร์ ชั้น 4 📚🚀 "
        val fullPayload = sample.repeat(260)
        val chunks = WearableScheduleSync.splitByUtf8Bytes(fullPayload, WearableScheduleSync.CHUNK_TEXT_BYTES)

        assertTrue("Expected multi-chunk transfer", chunks.size > 5)
        assertEquals("Reassembled payload must match byte-for-byte", fullPayload, chunks.joinToString(""))

        chunks.forEachIndexed { index, part ->
            val partBytes = part.toByteArray(Charsets.UTF_8).size
            assertTrue(
                "Chunk $index raw UTF-8 ($partBytes) exceeded CHUNK_TEXT_BYTES",
                partBytes <= WearableScheduleSync.CHUNK_TEXT_BYTES,
            )
            val envelope = buildJsonObject {
                put("protocol", "nexio.schedule")
                put("version", 4.2)
                put("action", WearableScheduleSync.ACTION_CHUNK)
                put("transferId", "ctest123")
                put("index", index)
                put("total", chunks.size)
                put("data", part)
            }.toString()
            val envelopeBytes = envelope.toByteArray(Charsets.UTF_8).size
            assertTrue(
                "Envelope $index ($envelopeBytes bytes) exceeded 8 KB limit",
                envelopeBytes <= 8 * 1024,
            )
        }
    }

    @Test
    fun compactWatchCourse_omitsBlankAndUnchangedShortFields() {
        val rule = ClassroomLabelRule()
        val courseName = "Data Structures"
        val classroom = ""
        val teacher = ""
        val shortName = ClassroomLabel.applyCourse(courseName, rule)
        val shortLoc = ClassroomLabel.apply(classroom, rule)

        val courseJson = buildJsonObject {
            put("id", "c1")
            put("name", courseName)
            put("dayOfWeek", 1)
            put("startSection", 1)
            put("endSection", 2)
            if (classroom.isNotBlank()) put("location", classroom)
            if (teacher.isNotBlank()) put("teacher", teacher)
            if (shortName.isNotBlank() && shortName != courseName) put("shortName", shortName)
            if (shortLoc.isNotBlank() && shortLoc != classroom) put("shortLocation", shortLoc)
        }

        assertFalse(courseJson.containsKey("location"))
        assertFalse(courseJson.containsKey("teacher"))
        assertFalse(courseJson.containsKey("shortName"))
        assertFalse(courseJson.containsKey("shortLocation"))
    }

    @Test
    fun actionAckEnvelope_matchesWatchS4Contract() {
        val ackJson = buildJsonObject {
            put("protocol", "nexio.schedule")
            put("version", 4.2)
            put("action", "action_ack")
            put("targetAction", "snooze_reminder")
            put("reqId", "r-42")
            put("ok", true)
            put("detail", "Snoozed")
            put("snoozedMinutes", 10)
        }.toString()

        val parsed = Json.parseToJsonElement(ackJson).jsonObject
        assertEquals("nexio.schedule", parsed["protocol"]?.jsonPrimitive?.content)
        assertEquals("action_ack", parsed["action"]?.jsonPrimitive?.content)
        assertEquals("snooze_reminder", parsed["targetAction"]?.jsonPrimitive?.content)
        assertEquals("r-42", parsed["reqId"]?.jsonPrimitive?.content)
        assertEquals("true", parsed["ok"]?.jsonPrimitive?.content)
        assertEquals("10", parsed["snoozedMinutes"]?.jsonPrimitive?.content)

        val cancelReq = buildJsonObject {
            put("protocol", "nexio.schedule")
            put("action", "cancel_class_today")
            put("reqId", "c-1")
            put("courseId", "cs101")
            put("date", "2026-12-29")
        }.toString()
        val parsedCancel = Json.parseToJsonElement(cancelReq).jsonObject
        assertEquals("cancel_class_today", parsedCancel["action"]?.jsonPrimitive?.content)
        assertEquals("cs101", parsedCancel["courseId"]?.jsonPrimitive?.content)
    }
}
