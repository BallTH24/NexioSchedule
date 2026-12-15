package com.haooz.chedule.i18n

/** 设置页（手机页 + 平板双栏页）文案 */
object SettingsStr {

    // ---- 搜索 ----
    val searchSettings = L("搜索设置项", "Search settings", "搜尋設定項", "搜尋設定項", "設定項目を検索", th = "ค้นหาการตั้งค่า")
    val searchNoResults = L("未找到相关设置", "No matching settings", "未找到相關設定", "未找到相關設定", "該当する設定が見つかりません", th = "ไม่พบการตั้งค่าที่ตรงกัน")

    // ---- 基本设置总览卡片 ----
    val scheduleSettings = L("课表管理", "Schedule Management", "課表管理", "課表管理", "時間割の管理", th = "จัดการตารางเรียน")
    /** 折叠态摘要：开始上课日期 · 当前周 / 总周数 */
    val scheduleSettingsSummary = L("%s · 第%d周 / 共%d周", "%s · Week %d / %d weeks", "%s · 第%d週 / 共%d週", "%s · 第%d週 / 共%d週", "%s · 第%d週 / 全%d週", th = "%s · สัปดาห์ที่ %d / %d สัปดาห์")
    /** 未开学 / 放假中：当前周换成状态文案 */
    val scheduleSettingsIdleSummary = L("%s · %s / 共%d周", "%s · %s / %d weeks", "%s · %s / 共%d週", "%s · %s / 共%d週", "%s · %s / 全%d週", th = "%s · %s / %d สัปดาห์")
    val selectCompareSchedules = L("选择对比课表", "Schedules to Compare", "選擇對比課表", "選擇對比課表", "比較する時間割を選択", th = "เลือกตารางเรียนที่ต้องการเปรียบเทียบ")
    /** 导入 / 导出合并页入口。 */
    val importExport: L10n get() = ChromeStr.importExport

    // ---- 学期与周次 ----
    val startDate = L("开始上课日期", "Semester Start Date", "開始上課日期", "開始上課日期", "授業開始日", th = "วันเปิดภาคเรียน")
    val currentWeek = L("当前周数", "Current Week", "當前週數", "當前週數", "現在の週", th = "สัปดาห์ปัจจุบัน")
    val notStarted = L("未开始", "Not started", "未開始", "未開始", "未開始", th = "ยังไม่เริ่ม")
    val onBreak = L("放假中", "On break", "放假中", "放假中", "休暇中", th = "ช่วงหยุดพัก")
    val totalWeeksTitle = L("本学期总周数", "Total Weeks", "本學期總週數", "本學期總週數", "今学期の総週数", th = "จำนวนสัปดาห์ทั้งหมด")
    val totalWeeksValue = L("共%d周", "%d weeks in total", "共%d週", "共%d週", "全%d週", th = "รวม %d สัปดาห์")
    val smartWeekend = L("智能显示周末", "Smart Weekend Display", "智慧顯示週末", "智能顯示週末", "週末をスマートに表示", th = "แสดงวันสุดสัปดาห์อัจฉริยะ")
    val smartWeekendSummary = L("开启后隐藏无课的周六日", "Hide weekends with no classes when enabled", "開啟後隱藏無課的週六日", "開啟後隱藏無課的週六日", "オンにすると、授業のない土曜・日曜を非表示にします", th = "ซ่อนวันเสาร์-อาทิตย์ที่ไม่มีเรียนเมื่อเปิดใช้งาน")
    val showNonCurrentWeek = L("显示非本周课程", "Show Courses from Other Weeks", "顯示非本週課程", "顯示非本週課程", "他の週の授業を表示", th = "แสดงวิชาที่ไม่ใช่สัปดาห์นี้")
    val yearN = L("%d年", "%d", "%d年", "%d年", "%d年", th = "%d")
    val monthN = L("%d月", "%d", "%d月", "%d月", "%d月", th = "%d")
    val selectCurrentWeek = L("选择当前周次", "Select Current Week", "選擇當前週次", "選擇當前週次", "現在の週を選択", th = "เลือกสัปดาห์ปัจจุบัน")
    val selectTotalWeeks = L("选择学期总周数", "Select Total Weeks", "選擇學期總週數", "選擇學期總週數", "学期の総週数を選択", th = "เลือกจำนวนสัปดาห์ทั้งหมดของภาคเรียน")

    // ---- 课程时间 ----
   val classTime = L("上课时间", "Class Time", "上課時間", "上課時間", "授業時間", th = "เวลาเรียน")
    val courseTimeSummary = L("管理课表的节数与课程时间", "Manage periods and course times in your schedule", "管理課表的節數與課程時間", "管理課表的節數與課程時間", "時間割の時限数と授業時刻を管理します", th = "จัดการจำนวนคาบและเวลาเรียนในตารางเรียน")

    // ---- 特色功能 ----
    val courseReminder = L("课程提醒", "Course Reminders", "課程提醒", "課程提醒", "授業リマインダー", th = "การแจ้งเตือนวิชาเรียน")
    val courseReminderSummary = L("课前提醒、次日课程提醒", "Before-class and next-day reminders", "課前提醒、次日課程提醒", "課前提醒、次日課程提醒", "授業前リマインダーと翌日の授業リマインダー", th = "แจ้งเตือนก่อนเข้าเรียนและตารางเรียนวันถัดไป")
    val holidayAndWorkswap = L("节假日与调休", "Holidays & Adjusted Workdays", "節假日與調休", "節假日與調休", "休日と振替出勤日", th = "วันหยุดและวันชดเชย")
    val homeScreenWidget = L("桌面小部件", "Widgets", "桌面小工具", "桌面小工具", "ホーム画面ウィジェット", th = "วิดเจ็ต")
    val aiFeatures = L("AI 功能", "AI Features", "AI 功能", "AI 功能", "AI 機能", th = "ฟีเจอร์ AI")
    val shiftMode = L("排班模式", "Shift Mode", "排班模式", "排班模式", "シフトモード", th = "โหมดตารางเวร")
    val shiftModeSummary = L("同时对比多个课表的排班情况", "Compare shifts across multiple schedules at once", "同時對比多個課表的排班情況", "同時對比多個課表的排班情況", "複数の時間割のシフトを一度に比較できます", th = "เปรียบเทียบตารางเวรของหลายตารางพร้อมกัน")
    val enterShiftMode = L("进入排班模式", "Enter Shift Mode", "進入排班模式", "進入排班模式", "シフトモードに入る", th = "เข้าสู่โหมดตารางเวร")
    val enterShiftModeSummary = L("将切换到排班课表模式，可同时对比多个课表的排班情况。确定进入？", "Switch to shift schedule mode to compare shifts across multiple schedules at once. Continue?", "將切換到排班課表模式，可同時比對多個課表的排班情況。確定進入嗎？", "將切換到排班課表模式，可同時對比多個課表的排班情況。確定進入？", "シフト時間割モードに切り替えます。複数の時間割のシフトを同時に比較できます。続けますか？", th = "ต้องการสลับไปใช้โหมดตารางเวรเพื่อเปรียบเทียบหลายตารางพร้อมกันหรือไม่?")
    val exitShiftMode = L("退出排班模式", "Exit Shift Mode", "退出排班模式", "退出排班模式", "シフトモードを終了", th = "ออกจากโหมดตารางเวร")

    // ---- 导入导出 / 备份 ----
    val scheduleBackup = L("备份与同步", "Backup & Sync", "備份與同步", "備份與同步", "バックアップと同期", th = "สำรองข้อมูลและซิงค์")

    // ---- 开启新学期 ----
    val newSemester = L("开启新学期", "Start New Semester", "開啟新學期", "開啟新學期", "新学期を開始", th = "เริ่มภาคเรียนใหม่")
    val newSemesterSummary = L("复用当前课表设置，创建空课程的新课表", "Create an empty schedule reusing current settings", "複用當前課表設定，建立空課程的新課表", "複用當前課表設定，創建空課程的新課表", "現在の時間割設定を再利用して、授業が空の新しい時間割を作成します", th = "สร้างตารางเรียนว่างใหม่โดยใช้การตั้งค่าจากตารางปัจจุบัน")
    val newSemesterDialogSummary = L("将复用当前课表的所有设置数据，创建一个清空课程的新课表", "Reuses all settings from the current schedule to create a new one with no courses", "將沿用目前課表的所有設定資料，建立一個清空課程的新課表", "將沿用現時課表的所有設定資料，建立一個清空課程的新課表", "現在の時間割の設定をすべて引き継ぎ、授業を空にした新しい時間割を作成します", th = "จะใช้การตั้งค่าทั้งหมดของตารางปัจจุบันเพื่อสร้างตารางเรียนใหม่ที่ไม่มีรายวิชา")
    val newScheduleNameLabel = L("新课表名称", "New Schedule Name", "新課表名稱", "新課表名稱", "新しい時間割の名前", th = "ชื่อตารางเรียนใหม่")
    val create = L("创建", "Create", "建立", "創建", "作成", th = "สร้าง")
    val emptyNameToast = L("请输入课表名称", "Please enter a schedule name", "請輸入課表名稱", "請輸入課表名稱", "時間割名を入力してください", th = "กรุณากรอกชื่อตารางเรียน")
    val duplicateNameToast = L("该课表名称已存在", "This schedule name already exists", "該課表名稱已存在", "該課表名稱已存在", "この時間割名はすでに存在します", th = "มีชื่อตารางเรียนนี้อยู่แล้ว")
    val createdToast = L("「%s」创建成功", "\"%s\" created successfully", "「%s」建立成功", "「%s」創建成功", "「%s」を作成しました", th = "สร้าง \"%s\" สำเร็จแล้ว")

    // ---- 其他入口 ----
    val appPreferences = L("应用个性化", "Personalization", "應用個性化", "應用個性化", "アプリのパーソナライズ", th = "ปรับแต่งแอป")
    val updateSettings = L("更新", "Update", "更新", "更新", "更新", th = "อัปเดต")
    val aboutApp = L("关于应用", "About", "關於應用", "關於應用", "アプリについて", th = "เกี่ยวกับแอป")

    val destAppreciate = L("捐赠支持", "Donate", "捐贈支援", "捐贈支持", "寄付で応援", th = "สนับสนุนผู้พัฒนา")
    val destCommunication = L("问题反馈", "Report a Problem", "問題反饋", "問題反饋", "問題を報告", th = "แจ้งปัญหา")

    // ---- 小部件引导 ----
    val addToHomeScreen = L("添加到桌面", "Add to Home Screen", "新增到桌面", "添加到桌面", "ホーム画面に追加", th = "เพิ่มลงหน้าจอหลัก")

    // ---- WebDAV ----
    val connected = L("已连接", "Connected", "已連線", "已連接", "接続済み", th = "เชื่อมต่อแล้ว")

    // ---- 通知测试 ----
    val testXiaomiSuperIsland = L("测试小米超级岛", "Test Xiaomi Super Island", "測試小米超級島", "測試小米超級島", "Xiaomi スーパーアイランドをテスト", th = "ทดสอบ Xiaomi Super Island")
    val testLiveActivity = L("测试实时活动", "Test Live Activity", "測試即時活動", "測試實時活動", "ライブアクティビティをテスト", th = "ทดสอบกิจกรรมสด")
}
