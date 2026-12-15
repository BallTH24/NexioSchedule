package com.haooz.chedule.i18n

/** 课程提醒设置页文案。 */
object ReminderStr {

    // 总开关
    val enableReminders = L("开启提醒", "Enable Reminders", "開啟提醒", "開啟提醒", "リマインダーを有効にする", th = "เปิดใช้งานการแจ้งเตือน")
    val notificationPermissionRequired =
        L("需要通知权限才能使用课程提醒功能", "Notification permission is required for course reminders", "需要通知權限才能使用課程提醒功能", "需要通知權限才能使用課程提醒功能", "授業リマインダー機能の利用には通知権限が必要です", th = "ต้องได้รับสิทธิ์การแจ้งเตือนเพื่อใช้งานการแจ้งเตือนรายวิชา")

    // 提醒项
    val preClassReminder = L("下节课提醒", "Pre-class Reminder", "下節課提醒", "下節課提醒", "次の授業のリマインダー", th = "แจ้งเตือนก่อนเข้าเรียน")
    val preClassReminderSummary =
        L("提供下节上课时间、地点等信息，和上课勿扰等操作建议", "Shows next class time, location, and suggestions like in-class Do Not Disturb", "提供下節上課時間、地點等資訊，和上課勿擾等操作建議", "提供下節上課時間、地點等資訊，和上課勿擾等操作建議", "次の授業の時刻や場所などの情報と、授業中のおやすみモードなどの操作提案を表示します", th = "แสดงเวลาเรียนถัดไป สถานที่ และคำแนะนำ เช่น โหมดห้ามรบกวนระหว่างเรียน")
    val reminderLeadTime = L("提前提醒时间", "Reminder Lead Time", "提前提醒時間", "提前提醒時間", "事前リマインダーの時間", th = "เวลาแจ้งเตือนล่วงหน้า")
    /** 设置弹窗里夹在分钟滚轮两侧的前后缀。 */
    val leadTimePrefix = L("提前", "Remind", "提前", "提前", "授業開始の", th = "แจ้งเตือน")
    val leadTimeSuffix = L("提醒", "before class", "提醒", "提醒", "前に通知", th = "ก่อนเข้าเรียน")
    val minutesN = L("%d分钟", "%d min", "%d分鐘", "%d分鐘", "%d分", th = "%d นาที")
    val allSections = L("全部节次", "All periods", "全部節次", "全部節次", "すべての時限", th = "ทุกคาบ")
    val sectionRangeN = L("第%d-%d节", "Periods %d–%d", "第%d-%d節", "第%d-%d節", "第%d〜%d時限", th = "คาบ %d–%d")
    val sectionRangeFromN = L("第%d节起", "From period %d", "第%d節起", "第%d節起", "第%d時限から", th = "ตั้งแต่คาบ %d")
    val sectionRangeUntilN = L("第1-%d节", "Periods 1–%d", "第1-%d節", "第1-%d節", "第1〜%d時限", th = "คาบ 1–%d")
    val sectionN = L("第%d节", "P%d", "第%d節", "第%d節", "第%d時限", th = "คาบ %d")
    val sectionRangeHint =
        L("提醒上课时间在「起始节上课 ~ 结束节下课」\n之间的课程（含自定义时间的课）", "Reminds only classes starting between the first period's start and the last period's end (custom-time classes included)", "提醒上課時間在「起始節上課 ~ 結束節下課」\n之間的課程（含自訂時間的課）", "提醒上課時間在「起始節上課 ~ 結束節下課」\n之間的課程（含自訂時間的課）", "「開始時限の開始時刻〜終了時限の終了時刻」の間の授業のみ通知します（カスタム時刻の授業を含む）", th = "แจ้งเตือนเฉพาะรายวิชาที่เริ่มเรียนระหว่างเวลาเริ่มคาบแรกถึงเวลาเลิกคาบสุดท้าย (รวมวิชาที่กำหนดเวลาเอง)")
    val nextDayReminder = L("次日课程提醒", "Next-Day Class Reminder", "次日課程提醒", "次日課程提醒", "翌日の授業リマインダー", th = "แจ้งเตือนตารางเรียนวันพรุ่งนี้")
    val nextDayReminderSummary =
        L("提供明天课程、首节时间、地点等信息，和定闹钟等操作建议", "Shows tomorrow's classes, first period time and location, with suggestions like setting an alarm", "提供明天課程、首節時間、地點等資訊，和設鬧鐘等操作建議", "提供明天課程、首節時間、地點等資訊，和設鬧鐘等操作建議", "明日の授業、最初の時限の時刻と場所などの情報と、アラーム設定などの提案を表示します", th = "แสดงรายวิชาวันพรุ่งนี้ เวลาคาบแรก สถานที่ พร้อมคำแนะนำ เช่น การตั้งนาฬิกาปลุก")
    val reminderTime = L("提醒时间", "Reminder Time", "提醒時間", "提醒時間", "リマインダーの時間", th = "เวลาแจ้งเตือน")
    val inClassReminder = L("课中提醒", "In-Class Reminder", "課中提醒", "課中提醒", "授業中のリマインダー", th = "แจ้งเตือนระหว่างเรียน")
    val inClassReminderSummary =
        L("上课中展示距离下课时间与课程状态", "Shows time until class ends and class status during class", "上課中展示距離下課時間與課程狀態", "上課中展示距離下課時間與課程狀態", "授業中に授業終了までの時間と授業状況を表示します", th = "แสดงเวลาที่เหลือก่อนเลิกเรียนและสถานะวิชาขณะกำลังเรียน")
    val reminderTiming = L("提醒时机", "Reminder Timing", "提醒時機", "提醒時機", "リマインダーのタイミング", th = "จังหวะการแจ้งเตือน")
    val inClassTimingFull = L("全程", "Entire class", "全程", "全程", "授業全体", th = "ตลอดคาบ")
    val inClassTimingBeforeEnd = L("距下课", "Until class ends", "距下課", "距下課", "授業終了まで", th = "ก่อนเลิกเรียน")
    val beforeEndN = L("距下课 %d 分钟", "%d min before end", "距下課 %d 分鐘", "距下課 %d 分鐘", "授業終了まで %d 分", th = "ก่อนเลิกเรียน %d นาที")
    val inClassFullDesc = L("全程显示课中进度", "Show in-class progress throughout the class", "全程顯示課中進度", "全程顯示課中進度", "授業中ずっと進捗を表示します", th = "แสดงความคืบหน้าระหว่างเรียนตลอดทั้งคาบ")
    val inClassBeforeEndDesc = L("距下课 %d 分钟开始显示", "Starts %d min before class ends", "距下課 %d 分鐘開始顯示", "距下課 %d 分鐘開始顯示", "授業終了の %d 分前から表示", th = "เริ่มแสดง %d นาทีก่อนเลิกเรียน")

    // 上课勿扰
    val autoDnd = L("自动开启勿扰", "Auto Do Not Disturb", "自動開啟勿擾", "自動開啟勿擾", "おやすみモードを自動オンにする", th = "ห้ามรบกวนอัตโนมัติ")
    val autoDndNeedsPermission =
        L("需要先授予勿扰权限才能自动开启勿扰", "Grant Do Not Disturb access first to turn this on", "需要先授予勿擾權限才能自動開啟勿擾", "需要先授予勿擾權限才能自動開啟勿擾", "自動でおやすみモードにするには、まずアクセス許可が必要です", th = "โปรดอนุญาตสิทธิ์ห้ามรบกวนก่อนเพื่อเปิดใช้งานฟีเจอร์นี้")
    val autoDndSummary =
        L("上课时自动勿扰，下课后恢复", "Turns on DND during class, restores after", "上課時自動勿擾，下課後恢復", "上課時自動勿擾，下課後恢復", "授業中は自動でおやすみモード、終了後に復元", th = "เปิดโหมดห้ามรบกวนระหว่างเรียน และคืนค่าเมื่อเลิกเรียน")
    val dndModeNeedsPermission =
        L("该档位需要勿扰权限，已为你打开授权页", "This level needs Do Not Disturb access; the permission page has been opened", "該檔位需要勿擾權限，已為你開啟授權頁", "該檔位需要勿擾權限，已為你打開授權頁", "このレベルにはおやすみモード権限が必要です。許可画面を開きました", th = "ระดับนี้ต้องใช้สิทธิ์ห้ามรบกวน ระบบได้เปิดหน้าการอนุญาตให้แล้ว")
    val dndModeTitle = L("勿扰模式档位", "Do Not Disturb Level", "勿擾模式檔位", "勿擾模式檔位", "おやすみモードのレベル", th = "ระดับโหมดห้ามรบกวน")
    val dndModeTotalSilence = L("完全勿扰 (DND)", "Total Silence (DND)", "完全勿擾 (DND)", "完全勿擾 (DND)", "完全サイレント（DND）", th = "เงียบสนิท (DND)")
    val dndModeTotalSilenceSummary = L("屏蔽全部通知与铃声", "Blocks all notifications and sounds", "封鎖全部通知與鈴聲", "屏蔽全部通知與鈴聲", "すべての通知とサウンドをブロックします", th = "ปิดกั้นการแจ้งเตือนและเสียงทั้งหมด")
    val dndModeSilent = L("静音模式 (SILENT)", "Silent Mode (SILENT)", "靜音模式 (SILENT)", "靜音模式 (SILENT)", "サイレントモード (SILENT)", th = "โหมดปิดเสียง (SILENT)")
    val dndModeSilentSummary = L("关闭铃声与振动", "Mutes ringtones and vibration", "關閉鈴聲與振動", "關閉鈴聲與振動", "着信音とバイブレーションをオフにします", th = "ปิดเสียงเรียกเข้าและการสั่น")
    val dndModePriority = L("勿扰模式 (PRIORITY)", "Priority Mode (PRIORITY)", "勿擾模式 (PRIORITY)", "勿擾模式 (PRIORITY)", "おやすみモード (PRIORITY)", th = "โหมดสำคัญเท่านั้น (PRIORITY)")
    val dndModePrioritySummary = L("只放行优先通知", "Allows priority notifications only", "只放行優先通知", "只放行優先通知", "優先度の高い通知のみ許可します", th = "อนุญาตเฉพาะการแจ้งเตือนสำคัญ")

    // 分组标题与摘要
    val sectionReminders = L("提醒内容", "Reminders", "提醒內容", "提醒內容", "リマインダーの内容", th = "การแจ้งเตือน")
    val sectionDnd = L("上课勿扰", "In-Class DND", "上課勿擾", "上課勿擾", "授業中のおやすみモード", th = "ห้ามรบกวนระหว่างเรียน")
    val sectionAppearance = L("通知外观", "Notification Look", "通知外觀", "通知外觀", "通知の見た目", th = "รูปแบบการแจ้งเตือน")
    val allReady = L("全部已就绪", "All set", "全部已就緒", "全部已就緒", "すべて準備完了", th = "พร้อมใช้งานทั้งหมด")
    val pendingN = L("%d 项待授权", "%d pending", "%d 項待授權", "%d 項待授權", "%d 件が未許可", th = "รอดำเนินการ %d รายการ")
    val grantAction = L("去授权", "Grant", "去授權", "去授權", "許可する", th = "อนุญาต")
    val dndMissingShort =
        L("未授予勿扰权限", "Do Not Disturb access missing", "未授予勿擾權限", "未授予勿擾權限", "おやすみモードへのアクセスが未許可", th = "ยังไม่ได้รับสิทธิ์ห้ามรบกวน")
    val preClassSettings = L("下节课提醒设置", "Pre-class reminder", "下節課提醒設定", "下節課提醒設定", "次の授業のリマインダー設定", th = "แจ้งเตือนก่อนเข้าเรียน")
    val shizukuEntry = L("Shizuku", "Shizuku", "Shizuku", "Shizuku", "Shizuku")

    // 通知样式
    val styleTitle = L("通知样式", "Notification Style", "通知樣式", "通知樣式", "通知のスタイル", th = "สไตล์การแจ้งเตือน")
    val stylePlain = L("普通通知", "Plain", "普通通知", "普通通知", "通常の通知", th = "ธรรมดา")
    val styleLive = L("实况通知", "Live", "實況通知", "實況通知", "ライブ通知", th = "สด (Live)")
    val promotedMissing =
        L("未开启实况通知权限", "Live notification permission missing", "未開啟實況通知權限", "未開啟實況通知權限", "ライブ通知の権限が未許可", th = "ยังไม่ได้รับสิทธิ์การแจ้งเตือนแบบสด")

    // 超级岛 / 灵动岛 / 实时活动
    val xiaomiSuperIsland = L("小米超级岛", "Xiaomi Super Island", "小米超級島", "小米超級島", "Xiaomi スーパーアイランド", th = "Xiaomi Super Island")
    val dynamicIsland = L("灵动岛", "Dynamic Island", "靈動島", "靈動島", "ダイナミックアイランド", th = "Dynamic Island")
    val liveRightSide = L("实时动态右侧", "Live Notification Right Side", "即時動態右側", "實時動態右側", "ライブ通知の右側", th = "ด้านขวาการแจ้งเตือนแบบสด")
    val superIslandLeft = L("超级岛左侧", "Super Island Left", "超級島左側", "超級島左側", "スーパーアイランドの左側", th = "ด้านซ้าย Super Island")
    val dynamicIslandLeft = L("灵动岛左侧", "Dynamic Island Left", "靈動島左側", "靈動島左側", "ダイナミックアイランドの左側", th = "ด้านซ้าย Dynamic Island")
    val superIslandRight = L("超级岛右侧", "Super Island Right", "超級島右側", "超級島右側", "スーパーアイランドの右側", th = "ด้านขวา Super Island")
    val dynamicIslandRight = L("灵动岛右侧", "Dynamic Island Right", "靈動島右側", "靈動島右側", "ダイナミックアイランドの右側", th = "ด้านขวา Dynamic Island")
    val inClassDynamicIslandRight = L("课中灵动岛右侧", "In-Class Dynamic Island Right", "課中靈動島右側", "課中靈動島右側", "授業中ダイナミックアイランドの右側", th = "ด้านขวา Dynamic Island ระหว่างเรียน")
    val islandAod = L("息屏显示", "Always-On Display", "全天候顯示", "全天候顯示", "常時表示", th = "หน้าจอแสดงตลอดเวลา (AOD)")
    val islandAodSummary = L("全天候显示时无效", "No effect with the system Always-On Display", "全天候顯示時無效", "全天候顯示時無效", "常時表示（AOD）では効果がありません", th = "ไม่มีผลเมื่อเปิดใช้งานการแสดงผลตลอดเวลาของระบบ")

    // 岛上显示内容
    val courseName = L("课程名称", "Course Name", "課程名稱", "課程名稱", "授業名", th = "ชื่อรายวิชา")
    val classLocation = L("上课地点", "Class Location", "上課地點", "上課地點", "授業の場所", th = "สถานที่เรียน")
    val countdown = L("倒计时", "Countdown", "倒數計時", "倒數計時", "カウントダウン", th = "นับถอยหลัง")

    // Shizuku
    val shizukuStatus = L("Shizuku 状态", "Shizuku Status", "Shizuku 狀態", "Shizuku 狀態", "Shizuku の状態", th = "สถานะ Shizuku")
    val notRunning = L("未运行", "Not running", "未執行", "未運行", "未起動", th = "ไม่ได้ทำงาน")
    val notAuthorized = L("未授权", "Not granted", "未授權", "未授權", "未許可", th = "ไม่ได้รับสิทธิ์")
    val ready = L("已就绪", "Ready", "已就緒", "已就緒", "準備完了", th = "พร้อมใช้งาน")
    val installShizuku = L("请安装并启动 Shizuku 应用", "Install and start the Shizuku app", "請安裝並啟動 Shizuku 應用", "請安裝並啟動 Shizuku 應用", "Shizuku アプリをインストールして起動してください", th = "กรุณาติดตั้งและเปิดใช้งานแอป Shizuku")
    val authorizeShizuku = L("授权 Shizuku", "Authorize Shizuku", "授權 Shizuku", "授權 Shizuku", "Shizuku を許可", th = "อนุญาตสิทธิ์ Shizuku")
    val shizukuAuthFailed = L("Shizuku 授权失败", "Shizuku authorization failed", "Shizuku 授權失敗", "Shizuku 授權失敗", "Shizuku の許可に失敗しました", th = "การอนุญาตสิทธิ์ Shizuku ล้มเหลว")

    // 通知精简（地点用于缩略态与展开态，课程名仅缩略态）
    val thumbAbbreviation = L("通知精简", "Notification Abbreviation", "通知精簡", "通知精簡", "通知の短縮", th = "ย่อข้อความแจ้งเตือน")
    val scopeOriginal = L("原始文本", "Original text", "原始文本", "原始文本", "元のテキスト", th = "ข้อความต้นฉบับ")
    val scopeClassroom = L("精简地点", "Abbreviate classroom", "精簡地點", "精簡地點", "場所を短縮", th = "ย่อชื่อห้องเรียน")
    val scopeCourse = L("精简课程", "Abbreviate course", "精簡課程", "精簡課程", "授業名を短縮", th = "ย่อชื่อวิชา")
    val scopeBoth = L("精简地点与课程", "Abbreviate classroom and course", "精簡地點與課程", "精簡地點與課程", "場所と授業名を短縮", th = "ย่อห้องเรียนและชื่อวิชา")
    val abbreviationMethod = L("精简方式", "Method", "精簡方式", "精簡方式", "短縮方式", th = "วิธีที่ใช้ย่อ")
    val abbreviationScope = L("精简范围", "Scope", "精簡範圍", "精簡範圍", "短縮する範囲", th = "ขอบเขตการย่อ")
    val methodRegex = L("正则精简", "Regex", "正則精簡", "正則精簡", "正規表現で短縮", th = "Regex")
    val methodRegexSummary = L("按预设规则对地点进行精简", "Abbreviate classrooms with preset rules", "按預設規則對地點進行精簡", "按預設規則對地點進行精簡", "事前設定したルールで場所を短縮します", th = "ย่อชื่อห้องเรียนตามกฎที่ตั้งไว้ล่วงหน้า")
    val methodAi = L("AI 精简", "AI", "AI 精簡", "AI 精簡", "AI 短縮", th = "AI")
    val methodAiSummary = L("一键按课表生成精简结果", "Generate abbreviations from the schedule in one tap", "一鍵按課表生成精簡結果", "一鍵按課表生成精簡結果", "時間割からワンタップで短縮結果を生成", th = "สร้างตัวย่อจากตารางเรียนในแตะเดียว")
    val viewAbbreviationPreview = L("查看精简预览", "Preview Abbreviations", "檢視精簡預覽", "查看精簡預覽", "短縮プレビューを見る", th = "ดูตัวอย่างตัวย่อ")
    val viewAbbreviationPreviewSummary =
        L("预览精简后的课程地点", "Preview the abbreviated courses and classrooms", "預覽精簡後的課程地點", "預覽精簡後的課程地點", "短縮後の授業場所をプレビュー", th = "ดูตัวอย่างชื่อวิชาและห้องเรียนที่ย่อแล้ว")
    val abbreviationPreview = L("精简预览", "Abbreviation Preview", "精簡預覽", "精簡預覽", "短縮プレビュー", th = "ตัวอย่างตัวย่อ")
    val previewEditHint =
        L("点右侧文本可手动改写", "Tap the right side to edit", "點右側文字可手動改寫", "點擊右側文字可手動改寫", "右側をタップして手動で変更", th = "แตะข้อความด้านขวาเพื่อแก้ไขด้วยตนเอง")
    val currentMethod = L("当前方式", "Current method", "目前方式", "當前方式", "現在の方式", th = "วิธีปัจจุบัน")
    val scheduleEmpty = L("课表为空", "No courses", "課表為空", "課表為空", "時間割は空です", th = "ไม่มีรายวิชา")
    val willBeRewritten = L("将被改写", "will be rewritten", "將被改寫", "將被改寫", "が書き換えられます", th = "จะถูกเขียนทับ")
    val scheduleNoCourseOrClassroom =
        L("课表里还没有课程或地点", "No courses or classrooms in the schedule yet", "課表裡還沒有課程或地點", "課表裡還沒有課程或地點", "時間割にはまだ授業や場所がありません", th = "ยังไม่มีรายวิชาหรือห้องเรียนในตารางเรียน")
    val restoreAutoN = L("恢复自动（%d）", "Restore Auto (%d)", "恢復自動（%d）", "恢復自動（%d）", "自動短縮に戻す（%d）", th = "คืนค่าอัตโนมัติ (%d)")
    val allRestoredAuto = L("已全部恢复自动精简", "All restored to automatic abbreviation", "已全部恢復自動精簡", "已全部恢復自動精簡", "すべて自動短縮に戻しました", th = "คืนค่าเป็นตัวย่ออัตโนมัติทั้งหมดแล้ว")
    val oneTapAbbreviate = L("一键精简", "One-Tap Abbreviation", "一鍵精簡", "一鍵精簡", "ワンタップで短縮", th = "ย่อในแตะเดียว")
    val alreadyShort =
        L("这些地点已经很短了，没有可精简的", "These classroom names are already short, nothing to abbreviate", "這些地點已經很短了，沒有可精簡的", "這些地點已經很短了，沒有可精簡的", "これらの場所名はもう十分短く、短縮できるものがありません", th = "ชื่อห้องเรียนเหล่านี้สั้นอยู่แล้ว ไม่มีส่วนที่ต้องย่อ")
    val aiShrinkFailedS = L("AI 精简失败：%s", "AI abbreviation failed: %s", "AI 精簡失敗：%s", "AI 精簡失敗：%s", "AI による短縮に失敗しました：%s", th = "การย่อด้วย AI ล้มเหลว: %s")
    val aiShrinkDoneRemaining = L("已精简 %d 条，今天还能用 %d 次", "Abbreviated %d entries, %d uses left today", "已精簡 %d 條，今天還能用 %d 次", "已精簡 %d 條，今天還能用 %d 次", "%d 件を短縮しました。本日はあと %d 回使用できます", th = "ย่อแล้ว %d รายการ วันนี้ใช้ได้อีก %d ครั้ง")
    val aiShrinkDone = L("已精简 %d 条", "Abbreviated %d entries", "已精簡 %d 條", "已精簡 %d 條", "%d 件を短縮しました", th = "ย่อแล้ว %d รายการ")
    val unknownError = L("未知错误", "Unknown error", "未知錯誤", "未知錯誤", "不明なエラー", th = "ข้อผิดพลาดที่ไม่ทราบสาเหตุ")

    // 权限设置
    val authorized = L("已授权", "Granted", "已授權", "已授權", "許可済み", th = "อนุญาตแล้ว")
    val liveNotificationPermission = L("实况通知权限", "Live Notification Permission", "實況通知權限", "實況通知權限", "ライブ通知の権限", th = "สิทธิ์การแจ้งเตือนสด")
    val exactAlarmPermission = L("精确闹钟权限", "Exact Alarm Permission", "精確鬧鐘權限", "精確鬧鐘權限", "正確なアラームの権限", th = "สิทธิ์นาฬิกาปลุกแบบแม่นยำ")
    val batteryOptimization = L("电池优化", "Battery Optimization", "電池最佳化", "電池優化", "バッテリー最適化", th = "การเพิ่มประสิทธิภาพแบตเตอรี่")
    val optimizationDisabled = L("已关闭", "Disabled", "已關閉", "已關閉", "オフ", th = "ปิดอยู่")
    val optimizationNotDisabled = L("未关闭", "Not disabled", "未關閉", "未關閉", "オフになっていません", th = "ไม่ได้ปิด")
    val dndPermission = L("勿扰权限", "Do Not Disturb Permission", "勿擾權限", "勿擾權限", "おやすみモードの権限", th = "สิทธิ์ห้ามรบกวน")
    val dndPermissionManual =
        L("请手动在系统设置中授予勿扰权限", "Please grant Do Not Disturb access manually in system settings", "請手動在系統設定中授予勿擾權限", "請手動在系統設定中授予勿擾權限", "システム設定でおやすみモードへのアクセスを手動で許可してください", th = "กรุณาให้สิทธิ์ห้ามรบกวนด้วยตนเองในการตั้งค่าระบบ")
    val autostartPermission = L("自启动权限", "Auto-Start Permission", "自啟動權限", "自啟動權限", "自動起動の権限", th = "สิทธิ์เปิดใช้งานอัตโนมัติ")
    val goToCheck = L("前往检查", "Check", "前往檢查", "前往檢查", "確認へ", th = "ตรวจสอบ")
}
