package com.haooz.chedule.data

import com.haooz.chedule.data.repo.WidgetCourseListMode
import com.haooz.chedule.data.repo.selectWidgetDisplayCourses
import com.haooz.chedule.data.repo.shouldUseWidgetListView
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WidgetCourseListModeTest {

    @Test
    fun storageRoundTripAndFallbackToAuto() {
        assertEquals(WidgetCourseListMode.AUTO, WidgetCourseListMode.fromStorageValue(0))
        assertEquals(WidgetCourseListMode.STRETCH, WidgetCourseListMode.fromStorageValue(1))
        assertEquals(WidgetCourseListMode.SCROLLABLE, WidgetCourseListMode.fromStorageValue(2))
        assertEquals(WidgetCourseListMode.AUTO, WidgetCourseListMode.fromStorageValue(-1))
        assertEquals(WidgetCourseListMode.AUTO, WidgetCourseListMode.fromStorageValue(99))
    }

    @Test
    fun emptyDayNeverUsesListViewOrCourses() {
        WidgetCourseListMode.entries.forEach { mode ->
            assertFalse(shouldUseWidgetListView(mode, courseCount = 0, rowCount = 3))
            assertEquals(emptyList(), selectWidgetDisplayCourses(mode, emptyList<String>(), rowCount = 3))
        }
    }

    @Test
    fun autoModeSwitchesAtRowCapacity() {
        // 3 courses fit in 3 rows (stretch), 5 courses overflow 3 rows (scrollable)
        assertFalse(shouldUseWidgetListView(WidgetCourseListMode.AUTO, courseCount = 3, rowCount = 3))
        assertTrue(shouldUseWidgetListView(WidgetCourseListMode.AUTO, courseCount = 5, rowCount = 3))

        // On a 4-cell widget (rowCount = 5): 3 and 5 fit; 7 and 8 overflow
        assertFalse(shouldUseWidgetListView(WidgetCourseListMode.AUTO, courseCount = 3, rowCount = 5))
        assertFalse(shouldUseWidgetListView(WidgetCourseListMode.AUTO, courseCount = 5, rowCount = 5))
        assertTrue(shouldUseWidgetListView(WidgetCourseListMode.AUTO, courseCount = 7, rowCount = 5))
        assertTrue(shouldUseWidgetListView(WidgetCourseListMode.AUTO, courseCount = 8, rowCount = 5))

        val eight = (1..8).toList()
        assertEquals(eight, selectWidgetDisplayCourses(WidgetCourseListMode.AUTO, eight, rowCount = 5))
    }

    @Test
    fun stretchModeAlwaysUsesFixedLayoutAndCapsSafely() {
        listOf(3, 5, 7, 8, 12).forEach { count ->
            assertFalse(shouldUseWidgetListView(WidgetCourseListMode.STRETCH, courseCount = count, rowCount = 3))
            assertFalse(shouldUseWidgetListView(WidgetCourseListMode.STRETCH, courseCount = count, rowCount = 5))
        }

        val eight = (1..8).toList()
        assertEquals(listOf(1, 2, 3), selectWidgetDisplayCourses(WidgetCourseListMode.STRETCH, eight, rowCount = 3))
        assertEquals(listOf(1, 2, 3, 4, 5), selectWidgetDisplayCourses(WidgetCourseListMode.STRETCH, eight, rowCount = 5))
        // Even if caller passes a rowCount > maxStretchSlots, capacity clamps to maxStretchSlots (5)
        assertEquals(listOf(1, 2, 3, 4, 5), selectWidgetDisplayCourses(WidgetCourseListMode.STRETCH, eight, rowCount = 9))
        assertEquals(listOf(1, 2, 3), selectWidgetDisplayCourses(WidgetCourseListMode.STRETCH, listOf(1, 2, 3), rowCount = 5))
    }

    @Test
    fun scrollableModeAlwaysUsesListViewForNonEmptyDays() {
        listOf(3, 5, 7, 8, 12).forEach { count ->
            assertTrue(shouldUseWidgetListView(WidgetCourseListMode.SCROLLABLE, courseCount = count, rowCount = 3))
            assertTrue(shouldUseWidgetListView(WidgetCourseListMode.SCROLLABLE, courseCount = count, rowCount = 5))
        }
        val seven = (1..7).toList()
        assertEquals(seven, selectWidgetDisplayCourses(WidgetCourseListMode.SCROLLABLE, seven, rowCount = 5))
    }
}
