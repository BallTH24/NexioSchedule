package com.haooz.chedule.widget

import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.RemoteViews
import android.widget.RemoteViewsService
import com.haooz.chedule.R
import com.haooz.chedule.data.WidgetWallpaperStore
import com.haooz.chedule.data.model.Course
import com.haooz.chedule.data.model.CourseTimeResolver
import com.haooz.chedule.data.repo.CourseRepository
import com.haooz.chedule.data.util.CourseTimeSpan
import com.haooz.chedule.i18n.AndroidWidgetStr
import com.haooz.chedule.reminder.CourseReminderHelper
import java.util.Calendar

/**
 * Scrollable list adapter backing the standard course widget (`ListView`),
 * supporting 7+ classes cleanly without fixed card slots or empty bottom boxes.
 */
class CourseWidgetRemoteViewsService : RemoteViewsService() {
    override fun onGetViewFactory(intent: Intent): RemoteViewsFactory =
        CourseListViewsFactory(applicationContext)
}

private class CourseListViewsFactory(
    private val context: Context,
) : RemoteViewsService.RemoteViewsFactory {

    private data class Item(
        val id: String,
        val name: String,
        val start: String,
        val end: String,
        val info: String,
        val color: Int,
        val remainingMinutes: Int?,
    )

    private var items: List<Item> = emptyList()

    override fun onCreate() = reload()
    override fun onDataSetChanged() = reload()
    override fun onDestroy() { items = emptyList() }
    override fun getCount(): Int = items.size
    override fun getItemId(position: Int): Long = items.getOrNull(position)?.id?.hashCode()?.toLong() ?: position.toLong()
    override fun hasStableIds(): Boolean = true
    override fun getViewTypeCount(): Int = 1
    override fun getLoadingView(): RemoteViews? = null

    override fun getViewAt(position: Int): RemoteViews {
        val item = items.getOrNull(position) ?: return RemoteViews(context.packageName, R.layout.widget_course_list_item)
        val views = RemoteViews(context.packageName, R.layout.widget_course_list_item)
        views.setTextViewText(R.id.widget_item_time_start, item.start)
        views.setTextViewText(R.id.widget_item_time_end, item.end)
        views.setTextViewText(R.id.widget_item_name, item.name)
        if (item.info.isNotBlank()) {
            views.setViewVisibility(R.id.widget_item_info, View.VISIBLE)
            views.setTextViewText(R.id.widget_item_info, item.info)
        } else {
            views.setViewVisibility(R.id.widget_item_info, View.GONE)
        }
        views.setImageViewBitmap(
            R.id.widget_item_color,
            WidgetCourseHelpers.createColorBarBitmap(context, item.color),
        )
        if (item.remainingMinutes != null) {
            views.setViewVisibility(R.id.widget_item_now, View.VISIBLE)
            views.setTextViewText(R.id.widget_item_now, AndroidWidgetStr.endsInN(item.remainingMinutes))
        } else {
            views.setViewVisibility(R.id.widget_item_now, View.GONE)
        }
        val dark = WidgetWallpaperRender.resolveDark(context, WidgetWallpaperStore.KEY_TODAY)
        val monet = WidgetMonetColors.palette(context, dark)
        WidgetWallpaperRender.applyCardBackground(
            views,
            R.id.widget_list_item_root,
            WidgetWallpaperStore.KEY_TODAY,
            dark,
            active = item.remainingMinutes != null,
            monet = monet,
        )
        views.setOnClickFillInIntent(R.id.widget_list_item_root, Intent())
        return views
    }

    private fun reload() {
        val repo = CourseRepository.getInstance()
        val cal = Calendar.getInstance()
        val currentMinutes = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        val todayResolution = CourseReminderHelper.resolveDaySchedule(forTomorrow = false)
        val todayCourses = todayResolution.courses.sortedBy { startMinutes(it, repo) }
        val unfinishedToday = todayCourses.filter { c ->
            val end = CourseTimeResolver.getEndTime(c, repo) ?: return@filter false
            toMinutes(end) > currentMinutes
        }
        val isNextDayEnabled = repo.getNextDayReminder()
        val reminderMinutes = repo.getNextDayReminderHour() * 60 + repo.getNextDayReminderMinute()
        val showTomorrow = isNextDayEnabled && currentMinutes >= reminderMinutes && unfinishedToday.isEmpty()
        val targetCourses = if (showTomorrow) {
            CourseReminderHelper.resolveDaySchedule(forTomorrow = true).courses.sortedBy { startMinutes(it, repo) }
        } else {
            unfinishedToday
        }
        items = targetCourses.map { c ->
            val start = CourseTimeResolver.getStartTime(c, repo).orEmpty()
            val end = CourseTimeResolver.getEndTime(c, repo).orEmpty()
            val rem = if (showTomorrow) null else remainingMinutes(start, end, currentMinutes)
            val info = buildList {
                if (!c.hasValidCustomTime()) add(c.timeDisplayTextLocalized())
                if (c.classroom.isNotEmpty()) add(c.classroom)
                if (c.teacher.isNotEmpty()) add(c.teacher)
            }.joinToString(AndroidWidgetStr.infoSeparator())
            Item(c.id, c.name, start, end, info, c.colorRes.toInt(), rem)
        }
    }

    private fun startMinutes(course: Course, repo: CourseRepository): Int =
        CourseTimeResolver.getStartTime(course, repo)?.let(::toMinutes) ?: Int.MAX_VALUE

    private fun toMinutes(hhmm: String): Int {
        val parts = hhmm.split(":")
        if (parts.size != 2) return Int.MAX_VALUE
        val h = parts[0].toIntOrNull() ?: return Int.MAX_VALUE
        val m = parts[1].toIntOrNull() ?: return Int.MAX_VALUE
        return h * 60 + m
    }

    private fun remainingMinutes(start: String, end: String, now: Int): Int? {
        val s = toMinutes(start)
        val e = toMinutes(end)
        if (s == Int.MAX_VALUE || e == Int.MAX_VALUE) return null
        return if (CourseTimeSpan.isActiveAt(s, e, now)) {
            CourseTimeSpan.endOffsetMinutes(s, e) - now
        } else null
    }
}
