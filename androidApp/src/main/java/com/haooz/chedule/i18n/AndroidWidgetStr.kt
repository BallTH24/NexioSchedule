package com.haooz.chedule.i18n

/** 桌面小组件（RemoteViews）文案 */
object AndroidWidgetStr {
    val tomorrow = L("明天", "Tomorrow", "明天", "明天", "明日", th = "พรุ่งนี้")
    val tomorrowCourses = L("明日课程", "Tomorrow's classes", "明日課程", "明日課程", "明日の授業", th = "วิชาพรุ่งนี้")
    val onBreak = L("放假中", "On break", "放假中", "放假中", "休暇中", th = "ปิดเทอม")
    val notStarted = L("未开始", "Not started", "未開始", "未開始", "未開始", th = "ยังไม่เริ่ม")
    val vacationNoClasses = L("假期中，暂无课程", "On break, no classes", "假期中，暫無課程", "假期中，暫無課程", "休暇中、授業はありません", th = "อยู่ในช่วงปิดเทอม ไม่มีเรียน")
    val semesterNotStarted = L("学期暂未开始", "Semester not started yet", "學期暫未開始", "學期暫未開始", "学期はまだ始まっていません", th = "ยังไม่เปิดภาคเรียน")
    val noClassesTomorrow = L("明日无课", "No classes tomorrow", "明日無課", "明日無課", "明日は授業なし", th = "พรุ่งนี้ไม่มีเรียน")
    val noClassesToday = L("今日无课", "No classes today", "今日無課", "今日無課", "本日授業なし", th = "วันนี้ไม่มีเรียน")
    val allClassesFinished = L("今日课程已上完", "Done for today", "今日課程已上完", "今日課程已上完", "今日の授業はすべて終了しました", th = "วันนี้เลิกเรียนแล้ว")
    val endsInN = L("%d分钟结束", "Ends in %d min", "%d分鐘結束", "%d分鐘結束", "あと%d分で終了", th = "อีก %d นาทีเลิก")
    val moreClassesN = L("还有%d节课", "%d more classes", "還有%d節課", "還有%d節課", "あと%d限", th = "เหลืออีก %d คาบ")
    val noOtherClasses = L("没有其他课程", "No other classes", "沒有其他課程", "沒有其他課程", "他の授業はありません", th = "ไม่มีวิชาอื่น")

    /** 课程信息项分隔符（教室｜教师），供小组件与超级岛展开态共用 */
    val infoSeparator = L("｜", " | ", "｜", "｜", "｜", th = " | ")
}
