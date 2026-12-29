package com.haooz.chedule.data.backup

import com.haooz.chedule.data.platform.DisplayLang
import com.haooz.chedule.data.repo.CourseRepository
import com.haooz.chedule.data.repo.localizedDefaultScheduleName
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class BackupLegacyFilenameTest {

    @Test
    fun parsesNewAndLegacyFullBackupPrefixes() {
        val (n1, f1) = parseBackupFileBaseName("${FULL_BACKUP_PREFIX}20261229_120000")
        assertNull(n1)
        assertTrue(f1)

        val (n2, f2) = parseBackupFileBaseName("${PRE_RESTORE_BACKUP_PREFIX}20261229_120000")
        assertNull(n2)
        assertTrue(f2)

        val (n3, f3) = parseBackupFileBaseName("${LEGACY_FULL_BACKUP_PREFIX}_20261220_093000")
        assertNull(n3)
        assertTrue(f3)

        val (n4, f4) = parseBackupFileBaseName("MySchedule_20261229_120000")
        assertEquals("MySchedule", n4)
        assertFalse(f4)
    }

    @Test
    fun directoryConstantsPreserveLegacyTypoForReads() {
        assertEquals("Nexio_Schedule", BACKUP_DIR_NAME)
        assertEquals("Neixo_Schedule", LEGACY_BACKUP_DIR_NAME)
    }

    @Test
    fun localizedDefaultNamesFollowDisplayLang() {
        val prevTag = DisplayLang.tag
        val prevZh = DisplayLang.isZh
        try {
            DisplayLang.tag = "th"
            DisplayLang.isZh = false
            assertEquals("ตารางเรียนเริ่มต้น", localizedDefaultScheduleName())
            assertEquals("โฟลเดอร์เริ่มต้น", CourseRepository.localizedDefaultFolderName())

            DisplayLang.tag = "en"
            DisplayLang.isZh = false
            assertEquals("Default schedule", localizedDefaultScheduleName())
            assertEquals("Default folder", CourseRepository.localizedDefaultFolderName())
        } finally {
            DisplayLang.tag = prevTag
            DisplayLang.isZh = prevZh
        }
    }
}
