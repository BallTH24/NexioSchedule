package com.haooz.chedule.i18n

/**
 * 日程（事项）文案。
 *
 * 「日程」用的是系统日历里的那个词，与「课程」并列出现在添加弹窗顶部的分段控件上；
 * 不在别处另造「事项 / 待办」等同义词，避免同一个东西三个叫法。
 */
object AgendaStr {

    // ── 类型分段控件 ──
    val typeCourse = L("课程", "Class", "課程", "課程", "授業", th = "รายวิชา")
    val typeAgenda = L("日程", "Event", "日程", "日程", "予定", th = "กิจกรรม")

    // ── 弹窗标题 ──
    val addAgenda = L("添加日程", "New event", "新增日程", "新增日程", "予定を追加", th = "เพิ่มกิจกรรม")
    val editAgenda = L("编辑日程", "Edit event", "編輯日程", "編輯日程", "予定を編集", th = "แก้ไขกิจกรรม")

    // ── 表单字段 ──
    val title = L("名称", "Title", "名稱", "名稱", "タイトル", th = "ชื่อ")
    val location = L("地点", "Location", "地點", "地點", "場所", th = "สถานที่")
    val date = L("日期", "Date", "日期", "日期", "日付", th = "วันที่")
    val time = L("时间", "Time", "時間", "時間", "時刻", th = "เวลา")
    val note = L("备注", "Note", "備註", "備註", "メモ", th = "หมายเหตุ")
    val color = L("日程颜色", "Event Color", "日程顏色", "日程顏色", "予定の色", th = "สีกิจกรรม")

    // ── 提醒：写进系统日历事件的 Reminders，本应用不另行调度通知 ──
    val reminder = L("提醒", "Reminder", "提醒", "提醒", "リマインダー", th = "แจ้งเตือน")
    val reminderOff = L("不提醒", "No reminder", "不提醒", "不提醒", "通知しない", th = "ไม่แจ้งเตือน")
    val reminderAtStart = L("日程开始时", "At start time", "日程開始時", "日程開始時", "予定開始時", th = "เมื่อเริ่มกิจกรรม")
    val reminderCustom = L("自定义", "Custom", "自訂", "自訂", "カスタム", th = "กำหนดเอง")
    /** 轮盘右侧的单位；英文用小写单词，与 iOS 日历的写法一致。 */
    val reminderUnitMinute = L("分钟", "minute", "分鐘", "分鐘", "分", th = "นาที")
    val reminderUnitHour = L("小时", "hour", "小時", "小時", "時間", th = "ชั่วโมง")
    val reminderUnitDay = L("天", "day", "天", "天", "日", th = "วัน")
    // 提前量整句由语言自己拼，中英的词序与空格没法靠模板统一
    val reminderLeadMinute = L("提前 %d 分钟", "%d min before", "提前 %d 分鐘", "提前 %d 分鐘", "%d 分前", th = "ล่วงหน้า %d นาที")
    val reminderLeadHour = L("提前 %d 小时", "%d hr before", "提前 %d 小時", "提前 %d 小時", "%d 時間前", th = "ล่วงหน้า %d ชั่วโมง")
    val reminderLeadDay = L("提前 %d 天", "%d days before", "提前 %d 天", "提前 %d 天", "%d 日前", th = "ล่วงหน้า %d วัน")

    // ── 校验与删除 ──
    val enterTitle = L("请填写日程名称", "Enter a title", "請填寫日程名稱", "請填寫日程名稱", "予定のタイトルを入力してください", th = "กรุณากรอกชื่อกิจกรรม")
    /** 日程要落进系统日历（提醒只能挂在日历事件上），没授权就不让保存。 */
    val calendarPermissionRequired = L(
        "需要日历权限才能添加日程",
        "Calendar access is required to add events",
        "需要日曆權限才能新增日程",
        "需要日曆權限才能新增日程",
        "予定の追加にはカレンダーへのアクセス権限が必要です",
        th = "ต้องอนุญาตสิทธิ์ปฏิทินเพื่อเพิ่มกิจกรรม"
    )
    val deleteAgenda = L("删除日程", "Delete event", "刪除日程", "刪除日程", "予定を削除", th = "ลบกิจกรรม")
    val deleteAgendaConfirm = L(
        "删除「%s」？该操作不可撤销。",
        "Delete \"%s\"? This cannot be undone.",
        "刪除「%s」？此操作無法復原。",
        "刪除「%s」？此操作無法復原。",
        "「%s」を削除してもよろしいですか？この操作は取り消せません。",
        th = "ลบ \"%s\" หรือไม่? การดำเนินการนี้ไม่สามารถย้อนกลับได้"
    )

    // ── 日期显示：中文「12月4日」，英文由 [dateWithWeek] 自行拼「Dec 4」 ──
    val monthDay = L("%d月%d日", "%d/%d", "%d月%d日", "%d月%d日", "%d月%d日", th = "%d/%d")
    /** 日历标题「2026年12月」。 */
    val yearMonth = L("%d年%d月", "%d/%d", "%d年%d月", "%d年%d月", "%d年%d月", th = "%d/%d")
    val prevMonth = L("上个月", "Previous month", "上個月", "上個月", "前の月", th = "เดือนก่อนหน้า")
    val nextMonth = L("下个月", "Next month", "下個月", "下個月", "次の月", th = "เดือนถัดไป")

    /** 英文月份缩写；其它语言不用它，直接走 [monthDay]。 */
    private val enMonths = listOf(
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    )

    private val thMonths = listOf(
        "ม.ค.", "ก.พ.", "มี.ค.", "เม.ย.", "พ.ค.", "มิ.ย.",
        "ก.ค.", "ส.ค.", "ก.ย.", "ต.ค.", "พ.ย.", "ธ.ค."
    )

    /**
     * 星期前缀：中文要「周五」，日文的「金」和英文的「Fri」自己就够，留空。
     *
     * 日历顶部的列头仍用单字（`CourseEditStr.dayLabels`），只有正文日期才带这个前缀。
     */
    val weekdayPrefix = L("周", "", "週", "週", "", th = "")

    /** 日期 + 星期（星期标签由调用方给出，见 `CourseEditStr.dayLabels`）。 */
    fun dateWithWeek(month: Int, day: Int, weekday: String): String {
        val md = when (AppLanguage.resolved) {
            AppLang.EN -> "${enMonths[(month - 1).coerceIn(0, 11)]} $day"
            AppLang.TH -> "$day ${thMonths[(month - 1).coerceIn(0, 11)]}"
            else -> monthDay(month, day)
        }
        return "$md $weekday"
    }

    // ── 重复：日程的重复规则只换日期，不改时刻 ──
    val repeat = L("重复", "Repeat", "重複", "重複", "繰り返し", th = "ทำซ้ำ")
    val repeatOff = L("不重复", "Never", "不重複", "不重複", "繰り返さない", th = "ไม่ทำซ้ำ")
    val repeatDaily = L("每天", "Daily", "每天", "每天", "毎日", th = "ทุกวัน")
    val repeatWeekly = L("每周", "Weekly", "每週", "每週", "毎週", th = "ทุกสัปดาห์")
    val repeatMonthly = L("每月", "Monthly", "每月", "每月", "毎月", th = "ทุกเดือน")
    val repeatYearly = L("每年", "Yearly", "每年", "每年", "毎年", th = "ทุกปี")
    val repeatCustom = L("自定义", "Custom", "自訂", "自訂", "カスタム", th = "กำหนดเอง")
    /** 自定义弹窗顶部那一行：下拉选「天 / 周 / 月 / 年」。 */
    val repeatRule = L("重复频率", "Frequency", "重複頻率", "重複頻率", "繰り返しの頻度", th = "ความถี่")
    /** 月频率下的二级下拉：按号数还是按第几个星期。 */
    val repeatMonthMode = L("按月", "By month", "按月", "按月", "月ごと", th = "ตามเดือน")
    val repeatOnDate = L("日期", "Date", "日期", "日期", "日付", th = "วันที่")
    val repeatOnWeekday = L("星期", "Weekday", "星期", "星期", "曜日", th = "วันในสัปดาห์")

    /** 周一至周五 / 周末 / 整周：既是快捷选择，也是摘要里的整体说法。 */
    val repeatWeekdays = L("周一至周五", "Mon–Fri", "週一至週五", "週一至週五", "月〜金", th = "จ.–ศ.")
    val repeatWeekend = L("周末", "weekends", "週末", "週末", "週末", th = "สุดสัปดาห์")
    val repeatWholeWeek = L("整周", "every day", "整週", "整週", "毎日", th = "ทุกวัน")
    /** 并列日期/号数的分隔符：中文顿号、英文逗号、日文中点。 */
    val repeatListSeparator = L("、", ", ", "、", "、", "・", th = ", ")

    val repeatOrdinalFirst = L("第一个", "1st", "第一個", "第一個", "第1", th = "ลำดับที่ 1")
    val repeatOrdinalSecond = L("第二个", "2nd", "第二個", "第二個", "第2", th = "ลำดับที่ 2")
    val repeatOrdinalThird = L("第三个", "3rd", "第三個", "第三個", "第3", th = "ลำดับที่ 3")
    val repeatOrdinalLast = L("最后一个", "last", "最後一個", "最後一個", "最終", th = "สุดท้าย")

    /** 摘要模板：各语言的参数顺序统一为「间隔 → 第几个 → 星期/号数 → 日」，一次调用即可。 */
    val repeatEveryNDays = L("每 %d 天", "Every %d days", "每 %d 天", "每 %d 天", "%d 日ごと", th = "ทุก %d วัน")
    val repeatEveryNWeeksOn = L(
        "每 %d 周的 %s", "Every %d weeks on %s", "每 %d 週的 %s", "每 %d 週的 %s", "%d 週ごとの %s",
        th = "ทุก %d สัปดาห์ (%s)"
    )
    val repeatEveryWeekOn = L("每周 %s", "Every week on %s", "每週 %s", "每週 %s", "毎週 %s", th = "ทุกสัปดาห์ (%s)")
    val repeatEveryNMonthsOn = L(
        "每 %d 月的 %s 日", "Every %d months on day %s", "每 %d 月的 %s 日", "每 %d 月的 %s 日", "%d か月ごとの %s 日",
        th = "ทุก %d เดือน วันที่ %s"
    )
    val repeatEveryMonthOn = L("每月 %s 日", "Monthly on day %s", "每月 %s 日", "每月 %s 日", "毎月 %s 日", th = "ทุกเดือน วันที่ %s")
    val repeatEveryNMonthsOrdinal = L(
        "每 %d 月的%s%s", "Every %d months: the %s %s", "每 %d 月的%s%s", "每 %d 月的%s%s", "%d か月ごとの%s%s",
        th = "ทุก %d เดือน: %s %s"
    )
    val repeatEveryMonthOrdinal = L(
        "每月%s%s", "The %s %s of every month", "每月%s%s", "每月%s%s", "毎月%s%s",
        th = "ทุกเดือน: %s %s"
    )
    val repeatEveryNYearsOnMonths = L(
        "每 %d 年的 %s %d 日", "Every %d years in %s on day %d",
        "每 %d 年的 %s %d 日", "每 %d 年的 %s %d 日", "%d 年ごとの %s %d 日",
        th = "ทุก %d ปี เดือน%s วันที่ %d"
    )
    val repeatEveryYearOnMonths = L(
        "每年 %s %d 日", "Every year in %s on day %d", "每年 %s %d 日", "每年 %s %d 日", "毎年 %s %d 日",
        th = "ทุกปี เดือน%s วันที่ %d"
    )

    /** 参数弹窗里的静态说明：年份规则的日子取锚点当天。 */
    val repeatYearlyDayHint = L("日期：%d 日（当前日）", "Day: %d (the anchor day)", "日期：%d 日（當前日）", "日期：%d 日（當前日）", "日：%d 日（基準日）", th = "วันที่: %d (วันอ้างอิง)")
    val repeatDayUnit = L("天", "days", "天", "天", "日", th = "วัน")
    val repeatWeekUnit = L("周", "weeks", "週", "週", "週", th = "สัปดาห์")
    val repeatMonthUnit = L("月", "months", "月", "月", "か月", th = "เดือน")
    val repeatYearUnit = L("年", "years", "年", "年", "年", th = "ปี")

    // ---- 结束重复 ----
    val repeatEnd = L("结束重复", "Repeat until", "結束重複", "結束重複", "繰り返しの終了", th = "สิ้นสุดการทำซ้ำ")
    val repeatEndNever = L("永不", "Never", "永不", "永不", "なし", th = "ไม่มีกำหนด")
    val repeatEndOnDate = L("时间", "On a date", "時間", "時間", "日付", th = "ในวันที่")
    val repeatEndAfterCount = L("次数", "After a count", "次數", "次數", "回数", th = "ตามจำนวนครั้ง")
    val repeatTimesUnit = L("次", "times", "次", "次", "回", th = "ครั้ง")
}
