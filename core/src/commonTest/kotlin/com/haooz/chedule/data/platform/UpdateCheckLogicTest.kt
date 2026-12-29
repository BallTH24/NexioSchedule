package com.haooz.chedule.data.platform

import com.haooz.chedule.data.storage.InMemoryKeyValueStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class UpdateCheckLogicTest {

    private fun fakeRelease(tag: String) = UpdateRelease(
        tagName = tag,
        name = tag,
        body = "notes",
        htmlUrl = "https://github.com/BallTH24/NexioSchedule/releases/tag/$tag",
        apkUrl = "https://github.com/BallTH24/NexioSchedule/releases/download/$tag/app.apk",
        createdAt = "2026-12-22T00:00:00Z",
    )

    @Test
    fun errorResultDoesNotWriteTimestampOrClearCachedUpdate() {
        val prefs = InMemoryKeyValueStore()
        prefs.edit {
            putLong("last_check_ts", 1_000L)
            putBoolean("has_update", true)
            putString("latest_tag", "v2.1.2-th")
        }

        val effective = applyUpdateCheckResult(prefs, UpdateCheckResult.Error("timeout"), nowMs = 999_999L)

        assertTrue(effective)
        assertEquals(1_000L, prefs.getLong("last_check_ts", 0L))
        assertTrue(prefs.getBoolean("has_update", false))
        assertEquals("v2.1.2-th", prefs.getString("latest_tag", ""))
    }

    @Test
    fun updateAvailableWritesTimestampAndClearsLegacyDate() {
        val prefs = InMemoryKeyValueStore()
        prefs.edit {
            putString("last_check_date", "2026-12-21")
            putBoolean("has_update", false)
        }

        val effective = applyUpdateCheckResult(
            prefs,
            UpdateCheckResult.UpdateAvailable(fakeRelease("v2.1.2-th")),
            nowMs = 50_000L,
        )

        assertTrue(effective)
        assertEquals(50_000L, prefs.getLong("last_check_ts", 0L))
        assertEquals("", prefs.getString("last_check_date", ""))
        assertTrue(prefs.getBoolean("has_update", false))
    }

    @Test
    fun upToDateWritesTimestampAndClearsHasUpdate() {
        val prefs = InMemoryKeyValueStore()
        prefs.edit {
            putString("last_check_date", "2026-12-21")
            putBoolean("has_update", true)
        }

        val effective = applyUpdateCheckResult(
            prefs,
            UpdateCheckResult.UpToDate(fakeRelease("v2.1.2-th")),
            nowMs = 75_000L,
        )

        assertFalse(effective)
        assertEquals(75_000L, prefs.getLong("last_check_ts", 0L))
        assertEquals("", prefs.getString("last_check_date", ""))
        assertFalse(prefs.getBoolean("has_update", true))
    }

    @Test
    fun autoCheckRespectsThreeHourCooldownAndClockRollback() {
        val start = 1_700_000_000_000L
        assertTrue(shouldAutoCheckUpdate(0L, start))
        assertFalse(shouldAutoCheckUpdate(start, start + UPDATE_CHECK_COOLDOWN_MS - 1L))
        assertTrue(shouldAutoCheckUpdate(start, start + UPDATE_CHECK_COOLDOWN_MS))
        assertTrue(shouldAutoCheckUpdate(start, start - 1_000L))
    }

    @Test
    fun parseVersionAndCompareV212ThAgainstOlderAndTestBuilds() {
        assertEquals(listOf(2, 1, 2), parseVersion("v2.1.2-th"))
        assertTrue(isNewerVersion("v2.1.2-th", "2.1.0-th"))
        assertTrue(isNewerVersion("v2.1.2-th", "2.1.1-104"))
        assertTrue(isNewerVersion("v2.1.2-th", "2.1.1-th"))
        assertFalse(isNewerVersion("v2.1.2-th", "2.1.2-th"))
    }
}
