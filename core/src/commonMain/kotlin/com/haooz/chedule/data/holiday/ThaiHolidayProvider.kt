package com.haooz.chedule.data.holiday

import com.haooz.chedule.data.util.optString
import com.haooz.chedule.data.util.parseJsonArray
import com.haooz.chedule.data.util.plusDays
import kotlinx.datetime.LocalDate
import kotlinx.serialization.json.JsonObject

/** Type of academic exam period used to pause regular class reminders during exam weeks. */
enum class ExamPeriodKind(val thTitle: String, val enTitle: String) {
    MIDTERM("ช่วงสอบกลางภาค", "Midterm Exams"),
    FINAL("ช่วงสอบปลายภาค", "Final Exams"),
}

/**
 * Thai official public holiday, Buddhist observance, and exam-period provider.
 *
 * Online fetches use Nager.Date public API (`TH`), merged with a curated built-in
 * 2025–2028 calendar so Buddhist lunar holidays and substitution days still work offline.
 */
object ThaiHolidayProvider {

    /** Creates an exam-week block that suppresses regular class alerts across the range. */
    fun createExamPeriodEntry(
        startDate: LocalDate,
        daysCount: Int = 5,
        kind: ExamPeriodKind = ExamPeriodKind.MIDTERM,
        isThai: Boolean = true,
    ): HolidayEntry {
        val safeDays = daysCount.coerceIn(1, 30)
        val endDate = startDate.plusDays((safeDays - 1).toLong())
        return HolidayEntry(
            date = startDate.toString(),
            endDate = endDate.toString(),
            name = if (isThai) kind.thTitle else kind.enTitle,
            type = HolidayEntry.TYPE_HOLIDAY,
            custom = true,
        )
    }

    /** Parses Nager.Date `/api/v3/PublicHolidays/{year}/TH` JSON and merges offline Buddhist/sub holidays. */
    fun parseNagerDateResponseOrThrow(json: String, targetYear: Int? = null): List<HolidayEntry> {
        val parsed = parseNagerDateArray(json, defaultName = "วันหยุดราชการ")
        val inferredYear = targetYear ?: parsed.firstOrNull()?.date?.take(4)?.toIntOrNull()
        val combined = if (inferredYear != null) {
            mergeUniqueByDate(parsed, builtInForYear(inferredYear))
        } else {
            parsed
        }
        return HolidayManager.mergeConsecutive(combined)
    }

    /** Parses Nager.Date `/api/v3/PublicHolidays/{year}/{countryCode}` JSON for international/global countries. */
    fun parseNagerDateGlobalResponseOrThrow(json: String): List<HolidayEntry> =
        HolidayManager.mergeConsecutive(parseNagerDateArray(json, defaultName = "Public Holiday"))

    private fun parseNagerDateArray(json: String, defaultName: String): List<HolidayEntry> {
        val array = parseJsonArray(json)
        val parsed = mutableListOf<HolidayEntry>()
        for (i in 0 until array.size) {
            val item = array[i] as? JsonObject
                ?: throw IllegalArgumentException("Invalid holiday row")
            val date = item.optString("date").trim()
            if (runCatching { LocalDate.parse(date) }.isFailure) continue
            val name = item.optString("localName").ifBlank { item.optString("name") }.ifBlank { defaultName }
            parsed += HolidayEntry(
                date = date,
                name = name,
                type = HolidayEntry.TYPE_HOLIDAY,
            )
        }
        return parsed
    }

    /** Offline curated Thai national & Buddhist holidays (including substitution days) for 2025–2028. */
    fun builtInForYear(year: Int): List<HolidayEntry> {
        val raw = when (year) {
            2025 -> listOf(
                "2025-01-01" to "วันขึ้นปีใหม่",
                "2025-02-12" to "วันมาฆบูชา",
                "2025-04-06" to "วันจักรี",
                "2025-04-07" to "วันชดเชยวันจักรี",
                "2025-04-13" to "วันสงกรานต์",
                "2025-04-14" to "วันสงกรานต์",
                "2025-04-15" to "วันสงกรานต์",
                "2025-05-01" to "วันแรงงานแห่งชาติ",
                "2025-05-04" to "วันฉัตรมงคล",
                "2025-05-05" to "วันชดเชยวันฉัตรมงคล",
                "2025-05-11" to "วันวิสาขบูชา",
                "2025-05-12" to "วันชดเชยวันวิสาขบูชา",
                "2025-06-03" to "วันเฉลิมฯ พระราชินี",
                "2025-07-10" to "วันอาสาฬหบูชา",
                "2025-07-11" to "วันเข้าพรรษา",
                "2025-07-28" to "วันเฉลิมฯ พระเจ้าอยู่หัว ร.10",
                "2025-08-12" to "วันแม่แห่งชาติ",
                "2025-10-13" to "วันนวมินทรมหาราช",
                "2025-10-23" to "วันปิยมหาราช",
                "2025-12-05" to "วันพ่อแห่งชาติ",
                "2025-12-10" to "วันรัฐธรรมนูญ",
                "2025-12-31" to "วันสิ้นปี",
            )
            2026 -> listOf(
                "2026-01-01" to "วันขึ้นปีใหม่",
                "2026-03-03" to "วันมาฆบูชา",
                "2026-04-06" to "วันจักรี",
                "2026-04-13" to "วันสงกรานต์",
                "2026-04-14" to "วันสงกรานต์",
                "2026-04-15" to "วันสงกรานต์",
                "2026-05-01" to "วันแรงงานแห่งชาติ",
                "2026-05-04" to "วันฉัตรมงคล",
                "2026-05-31" to "วันวิสาขบูชา",
                "2026-06-01" to "วันชดเชยวันวิสาขบูชา",
                "2026-06-03" to "วันเฉลิมฯ พระราชินี",
                "2026-07-28" to "วันเฉลิมฯ พระเจ้าอยู่หัว ร.10",
                "2026-07-29" to "วันอาสาฬหบูชา",
                "2026-07-30" to "วันเข้าพรรษา",
                "2026-08-12" to "วันแม่แห่งชาติ",
                "2026-10-13" to "วันนวมินทรมหาราช",
                "2026-10-23" to "วันปิยมหาราช",
                "2026-12-05" to "วันพ่อแห่งชาติ",
                "2026-12-07" to "วันชดเชยวันพ่อแห่งชาติ",
                "2026-12-10" to "วันรัฐธรรมนูญ",
                "2026-12-31" to "วันสิ้นปี",
            )
            2027 -> listOf(
                "2027-01-01" to "วันขึ้นปีใหม่",
                "2027-02-21" to "วันมาฆบูชา",
                "2027-02-22" to "วันชดเชยวันมาฆบูชา",
                "2027-04-06" to "วันจักรี",
                "2027-04-13" to "วันสงกรานต์",
                "2027-04-14" to "วันสงกรานต์",
                "2027-04-15" to "วันสงกรานต์",
                "2027-05-01" to "วันแรงงานแห่งชาติ",
                "2027-05-03" to "วันชดเชยวันแรงงานแห่งชาติ",
                "2027-05-04" to "วันฉัตรมงคล",
                "2027-05-20" to "วันวิสาขบูชา",
                "2027-06-03" to "วันเฉลิมฯ พระราชินี",
                "2027-07-18" to "วันอาสาฬหบูชา",
                "2027-07-19" to "วันเข้าพรรษา",
                "2027-07-20" to "วันชดเชยวันอาสาฬหบูชา",
                "2027-07-28" to "วันเฉลิมฯ พระเจ้าอยู่หัว ร.10",
                "2027-08-12" to "วันแม่แห่งชาติ",
                "2027-10-13" to "วันนวมินทรมหาราช",
                "2027-10-23" to "วันปิยมหาราช",
                "2027-10-25" to "วันชดเชยวันปิยมหาราช",
                "2027-12-05" to "วันพ่อแห่งชาติ",
                "2027-12-06" to "วันชดเชยวันพ่อแห่งชาติ",
                "2027-12-10" to "วันรัฐธรรมนูญ",
                "2027-12-31" to "วันสิ้นปี",
            )
            2028 -> listOf(
                "2028-01-01" to "วันขึ้นปีใหม่",
                "2028-01-03" to "วันชดเชยวันขึ้นปีใหม่",
                "2028-02-10" to "วันมาฆบูชา",
                "2028-04-06" to "วันจักรี",
                "2028-04-13" to "วันสงกรานต์",
                "2028-04-14" to "วันสงกรานต์",
                "2028-04-15" to "วันสงกรานต์",
                "2028-04-17" to "วันชดเชยวันสงกรานต์",
                "2028-05-01" to "วันแรงงานแห่งชาติ",
                "2028-05-04" to "วันฉัตรมงคล",
                "2028-05-08" to "วันวิสาขบูชา",
                "2028-06-03" to "วันเฉลิมฯ พระราชินี",
                "2028-06-05" to "วันชดเชยวันเฉลิมฯ พระราชินี",
                "2028-07-06" to "วันอาสาฬหบูชา",
                "2028-07-07" to "วันเข้าพรรษา",
                "2028-07-28" to "วันเฉลิมฯ พระเจ้าอยู่หัว ร.10",
                "2028-08-12" to "วันแม่แห่งชาติ",
                "2028-08-14" to "วันชดเชยวันแม่แห่งชาติ",
                "2028-10-13" to "วันนวมินทรมหาราช",
                "2028-10-23" to "วันปิยมหาราช",
                "2028-12-05" to "วันพ่อแห่งชาติ",
                "2028-12-10" to "วันรัฐธรรมนูญ",
                "2028-12-11" to "วันชดเชยวันรัฐธรรมนูญ",
                "2028-12-31" to "วันสิ้นปี",
            )
            else -> emptyList()
        }
        return HolidayManager.mergeConsecutive(
            raw.map { (date, name) ->
                HolidayEntry(date = date, name = name, type = HolidayEntry.TYPE_HOLIDAY)
            },
        )
    }

    private fun mergeUniqueByDate(
        primary: List<HolidayEntry>,
        secondary: List<HolidayEntry>,
    ): List<HolidayEntry> {
        val byDate = LinkedHashMap<String, HolidayEntry>()
        primary.forEach { byDate[it.date] = it }
        secondary.forEach { if (it.date !in byDate) byDate[it.date] = it }
        return byDate.values.toList()
    }
}
