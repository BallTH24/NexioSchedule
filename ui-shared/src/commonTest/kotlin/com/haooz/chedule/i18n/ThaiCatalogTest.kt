package com.haooz.chedule.i18n

import com.haooz.chedule.i18n.th.ThaiCatalog
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ThaiCatalogTest {

    private val placeholderRegex = Regex("""%(?:\d+\$)?[sd]""")

    @Test
    fun catalogEntriesAreNonBlankAndPreservePlaceholders() {
        val entries = ThaiCatalog.allEntries()
        assertTrue(entries.size >= 1900, "Expected >= 1900 Thai entries, found ${entries.size}")

        val mismatched = mutableListOf<String>()
        for ((key, th) in entries) {
            val (_, en) = key
            if (en.isNotEmpty()) {
                assertTrue(th.isNotBlank(), "Blank Thai translation for EN='$en'")
            }
            val enPlaceholders = placeholderRegex.findAll(en).map { it.value }.toList()
            val thPlaceholders = placeholderRegex.findAll(th).map { it.value }.toList()
            if (enPlaceholders.sorted() != thPlaceholders.sorted()) {
                mismatched += "EN='$en' $enPlaceholders vs TH='$th' $thPlaceholders"
            }
        }
        assertTrue(
            mismatched.isEmpty(),
            "Placeholder mismatches (${mismatched.size}):\n${mismatched.take(10).joinToString("\n")}",
        )
    }

    @Test
    fun l10nResolvesUpstreamStringsViaThaiCatalogAndHonorsExplicitOverride() {
        val previous = AppLanguage.pref
        try {
            AppLanguage.init(LanguagePref.TH)

            // Upstream *Str objects have no inline `th = ...` argument and resolve via ThaiCatalog.
            assertEquals("ตกลง", CommonStr.ok())
            assertEquals("โควตาฟรี", AiStr.freeQuota())
            assertEquals("14 ธ.ค. จ.", AgendaStr.dateWithWeek(12, 14, CommonStr.weekdayMon()))
            assertTrue(ReminderStr.preClassSettings() != ReminderStr.preClassReminder())

            // Explicit `th = ...` override still takes precedence over catalog entries.
            val overridden = L("确定", "OK", th = "ยืนยันเฉพาะจุด")
            assertEquals("ยืนยันเฉพาะจุด", overridden())

            // Default-name matching still recognizes Thai values resolved via ThaiCatalog.
            assertEquals("ชุดเวลาเริ่มต้น", "默认作息".orDefaultName(TimeCfgStr.seededRoutineName))
            assertEquals("ชุดเวลาเริ่มต้น", "ชุดเวลาเริ่มต้น".orDefaultName(TimeCfgStr.seededRoutineName))
            assertEquals("โฟลเดอร์เริ่มต้น", "Default folder".orDefaultName(SwitchStr.defaultFolderName))
        } finally {
            AppLanguage.init(previous)
        }
    }
}
