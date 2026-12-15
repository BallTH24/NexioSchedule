package com.haooz.chedule.i18n

/** 课程时间设置页（节次骨架与作息方案）文案 */
object TimeCfgStr {

    // ---- 时段 ----
    val morning = L("上午", "Morning", "上午", "上午", "午前", th = "เช้า")
    val afternoon = L("下午", "Afternoon", "下午", "下午", "午後", th = "บ่าย")
    val evening = L("晚上", "Evening", "晚上", "晚上", "夜", th = "ค่ำ")

    // ---- 节次骨架 ----
    val sectionCountTitle = L("课表节数", "Schedule Periods", "課表節數", "課表節數", "時間割の時限数", th = "จำนวนคาบเรียน")
    val sectionCountDialogTitle = L("课表节数设置", "Set Schedule Periods", "課表節數設定", "課表節數設定", "時間割の時限数設定", th = "ตั้งค่าจำนวนคาบเรียน")
    val sectionsBriefN = L("上午%d·下午%d·晚上%d · %d 套作息", "Morning %d · Afternoon %d · Evening %d · %d routines", "上午%d·下午%d·晚上%d · %d 套作息", "上午%d·下午%d·晚上%d · %d 套作息", "午前%d·午後%d·夜%d · 時間設定 %d 件", th = "เช้า %d · บ่าย %d · ค่ำ %d · %d ชุดเวลา")
    val sectionsCompactN = L("上%d·下%d·晚%d", "M%d·A%d·E%d", "上%d·下%d·晚%d", "上%d·下%d·晚%d", "午前%d·午後%d·夜%d", th = "เช้า%d·บ่าย%d·ค่ำ%d")
    val sectionsNote = L("节次决定课表的行数，所有作息方案共用", "Periods determine how many rows the schedule has and are shared by all routines", "節次決定課表的行數，所有作息方案共用", "節次決定課表的行數，所有作息方案共用", "時限数は時間割の行数を決定し、すべての時間設定で共通です。", th = "จำนวนคาบกำหนดจำนวนแถวของตารางเรียน และใช้ร่วมกันทุกชุดเวลา")
    val monthN = L("%d月", "%d", "%d月", "%d月", "%d月", th = "%d")

    // ---- 作息方案 ----
    val routinesTitle = L("作息方案", "Routines", "作息方案", "作息方案", "時間設定プラン", th = "ชุดเวลาเรียน")
    val effectiveFrom = L("%s生效", "Effective: %s", "%s生效", "%s生效", "%s から有効", th = "มีผล: %s")
    val alwaysActive = L("始终生效", "Always active", "始終生效", "始終生效", "常に有効", th = "ใช้งานตลอด")
    val activeNow = L("生效中", "Active", "生效中", "生效中", "有効中", th = "กำลังใช้งาน")
    val addRoutine = L("添加作息", "Add Routine", "新增作息", "添加作息", "時間設定を追加", th = "เพิ่มชุดเวลาเรียน")
    val addRoutineSummary = L("同一套节次，换一套时间", "Same sections, different times", "同一套節次，換一套時間", "同一套節次，換一套時間", "同じ時限構成で、違う時刻", th = "จำนวนคาบเดิม เปลี่ยนชุดเวลาใหม่")
    val routineNameLabel = L("作息名称", "Routine Name", "作息名稱", "作息名稱", "時間設定名", th = "ชื่อชุดเวลาเรียน")
    val defaultRoutineName = L("作息", "Routine", "作息", "作息", "時間設定", th = "ชุดเวลาเรียน")
    // 中文侧与 core TimeConfig.DEFAULT_ROUTINE_NAME 逐字一致（旧数据迁移/播种名）。
    val seededRoutineName = L("默认作息", "Default routine", "預設作息", "預設作息", "デフォルトの時間設定", th = "ชุดเวลาเริ่มต้น")
    val effectiveFromN = L("即「%d月%d日」起使用这套时间", "These times take effect from %d/%d", "即「%d月%d日」起使用這套時間", "即「%d月%d日」起使用這套時間", "「%d月%d日」からこの時間設定を使用します", th = "เวลาชุดนี้จะเริ่มมีผลตั้งแต่เดือน %d วันที่ %d")
    val routineDateTaken = L("该日期已有作息，请换一个生效日期", "A routine already exists on this date. Choose another date", "該日期已有作息，請換一個生效日期", "該日期已有作息，請換一個生效日期", "この日にはすでに時間設定があります。別の適用日を選んでください", th = "วันที่นี้มีชุดเวลาอยู่แล้ว กรุณาเลือกวันที่มีผลวันอื่น")

    // ---- 从其他课表复制 ----
    val copyFromSchedule = L("从其他课表复制", "Copy from Another Schedule", "從其他課表複製", "從其他課表複製", "他の時間割からコピー", th = "คัดลอกจากตารางเรียนอื่น")
    val copyFromScheduleSummary = L("完整复制该课表的节次与全部作息", "Copy all sections and routines from that schedule", "完整複製該課表的節次與全部作息時間", "完整複製該課表的節次與全部作息時間", "その時間割の時限とすべての時間設定をそのままコピーします", th = "คัดลอกจำนวนคาบและชุดเวลาทั้งหมดจากตารางเรียนนั้น")
    val noScheduleToCopy = L("没有其他课表可复制", "No other schedule to copy from", "沒有其他課表可複製", "沒有其他課表可複製", "コピーできる他の時間割がありません", th = "ไม่มีตารางเรียนอื่นให้คัดลอก")
    val selectSchedule = L("选择课表", "Select Schedule", "選擇課表", "選擇課表", "時間割を選択", th = "เลือกตารางเรียน")
    val confirmCopy = L("确定复制", "Copy", "確定複製", "確定複製", "コピーを確定", th = "คัดลอก")
    val copiedTimeConfig = L("已复制「%s」的时间配置", "Time settings copied from “%s”", "已複製「%s」的時間配置", "已複製「%s」的時間配置", "「%s」の時間設定をコピーしました", th = "คัดลอกการตั้งค่าเวลาจาก “%s” แล้ว")
}
