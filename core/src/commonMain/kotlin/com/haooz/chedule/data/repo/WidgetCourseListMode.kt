package com.haooz.chedule.data.repo

/**
 * Layout mode for the resizable standard Android course reminder widget.
 */
enum class WidgetCourseListMode(val storageValue: Int) {
    /** Stretched `LinearLayout` cards when courses fit in `rowCount`, `ListView` when overflowing. */
    AUTO(0),

    /** Always use stretched `LinearLayout` (`layout_weight`) cards, capped at slot capacity. */
    STRETCH(1),

    /** Always use the scrollable `ListView` (`CourseWidgetRemoteViewsService`). */
    SCROLLABLE(2);

    companion object {
        fun fromStorageValue(value: Int): WidgetCourseListMode =
            entries.firstOrNull { it.storageValue == value } ?: AUTO
    }
}

/**
 * Pure decision helper determining whether the standard widget renders its scrollable `ListView`.
 */
fun shouldUseWidgetListView(
    mode: WidgetCourseListMode,
    courseCount: Int,
    rowCount: Int,
    maxStretchSlots: Int = 5,
): Boolean {
    if (courseCount <= 0) return false
    val capacity = rowCount.coerceIn(1, maxStretchSlots.coerceAtLeast(1))
    return when (mode) {
        WidgetCourseListMode.AUTO -> courseCount > capacity
        WidgetCourseListMode.STRETCH -> false
        WidgetCourseListMode.SCROLLABLE -> true
    }
}

/**
 * Returns the courses passed to the standard widget for the selected [mode].
 * `STRETCH` caps to the visible slot capacity so the fixed layout never overflows or crashes.
 */
fun <T> selectWidgetDisplayCourses(
    mode: WidgetCourseListMode,
    courses: List<T>,
    rowCount: Int,
    maxStretchSlots: Int = 5,
): List<T> {
    if (courses.isEmpty()) return emptyList()
    val capacity = rowCount.coerceIn(1, maxStretchSlots.coerceAtLeast(1))
    return when (mode) {
        WidgetCourseListMode.STRETCH -> courses.take(capacity)
        WidgetCourseListMode.AUTO,
        WidgetCourseListMode.SCROLLABLE -> courses
    }
}
