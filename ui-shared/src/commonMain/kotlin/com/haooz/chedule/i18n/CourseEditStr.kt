package com.haooz.chedule.i18n

/** 课程添加/编辑/详情页与特殊课程安排文案 */
object CourseEditStr {

    // ---- 弹窗标题 ----
    val addCourse = L("添加课程", "Add Course", "新增課程", "添加課程", "授業を追加", th = "เพิ่มรายวิชา")
    val editCourse = L("编辑课程", "Edit Course", "編輯課程", "編輯課程", "授業を編集", th = "แก้ไขรายวิชา")
    val deleteCourse = L("删除课程", "Delete Course", "刪除課程", "刪除課程", "授業を削除", th = "ลบรายวิชา")
    val deleteCourseConfirm = L("确定要删除课程「%s」吗？\n此操作不可撤销。", "Delete course \"%s\"?\nThis action cannot be undone.", "確定要刪除課程「%s」嗎？\n此操作不可撤銷。", "確定要刪除課程「%s」嗎？\n此操作不可撤銷。", "授業「%s」を削除してもよろしいですか？\nこの操作は取り消せません。", th = "ต้องการลบรายวิชา \"%s\" หรือไม่?\nการดำเนินการนี้ไม่สามารถยกเลิกได้")
    val selectSectionTitle = L("选择上课节次", "Select Periods", "選擇上課節次", "選擇上課節次", "授業の時限を選択", th = "เลือกคาบเรียน")
    val selectTimeTitle = L("选择上课时间", "Select Time", "選擇上課時間", "選擇上課時間", "授業の時間を選択", th = "เลือกเวลาเรียน")
    val selectColorTitle = L("选择颜色", "Select Color", "選擇顏色", "選擇顏色", "色を選択", th = "เลือกสี")

    // ---- 校验提示 ----
    val enterCourseName = L("请输入课程名称", "Please enter the course name", "請輸入課程名稱", "請輸入課程名稱", "授業名を入力してください", th = "โปรดป้อนชื่อรายวิชา")
    val selectCourseDay = L("请选择上课星期", "Please select a weekday", "請選擇上課星期", "請選擇上課星期", "授業の曜日を選択してください", th = "โปรดเลือกวันเรียน")
    val selectCourseWeeks = L("请选择上课周次", "Please select the course weeks", "請選擇上課週次", "請選擇上課週次", "開講週を選択してください", th = "โปรดเลือกสัปดาห์ที่เรียน")
    val selectWeeksFirst = L("请先选择上课周次", "Please select the course weeks first", "請先選擇上課週次", "請先選擇上課週次", "まず開講週を選択してください", th = "โปรดเลือกสัปดาห์ที่เรียนก่อน")
    val timeSameError = L("开始与结束时间不能相同", "Start and end time cannot be the same", "開始與結束時間不能相同", "開始與結束時間不能相同", "開始時刻と終了時刻は同じにできません", th = "เวลาเริ่มต้นและเวลาสิ้นสุดต้องไม่ตรงกัน")

    // ---- 表单字段 ----
    val courseName = L("课程名称", "Course Name", "課程名稱", "課程名稱", "授業名", th = "ชื่อรายวิชา")
    val required = L("必填", "Required", "必填", "必填", "必須", th = "จำเป็น")
    val location = L("地点", "Location", "地點", "地點", "場所", th = "สถานที่")
    val teacher = L("教师", "Teacher", "教師", "教師", "担当教員", th = "อาจารย์")
    val classDay = L("上课星期", "Weekday", "上課星期", "上課星期", "授業の曜日", th = "วันเรียน")
    val customTime = L("自定义时间", "Custom time", "自訂時間", "自訂時間", "カスタム時刻", th = "กำหนดเวลาเอง")
    val classTime = L("上课时间", "Class time", "上課時間", "上課時間", "授業時間", th = "เวลาเรียน")
    val classPeriods = L("上课节次", "Periods", "上課節次", "上課節次", "授業の時限", th = "คาบเรียน")
    val periodsRange = L("第%d - %d节", "Periods %d–%d", "第%d - %d節", "第%d - %d節", "第%d〜%d時限", th = "คาบที่ %d–%d")
    val classWeeks = L("上课周次", "Weeks", "上課週次", "上課週次", "開講週", th = "สัปดาห์ที่เรียน")
    val all = L("全部", "All", "全部", "全部", "すべて", th = "ทั้งหมด")
    val oddWeeks = L("单周", "Odd", "單週", "單週", "奇数週", th = "สัปดาห์คี่")
    val evenWeeks = L("双周", "Even", "雙週", "雙週", "偶数週", th = "สัปดาห์คู่")
    val courseColor = L("课程颜色", "Course Color", "課程顏色", "課程顏色", "授業の色", th = "สีรายวิชา")
    val customColorLabel = L("自定义颜色", "Custom color", "自訂顏色", "自訂顏色", "カスタムカラー", th = "สีที่กำหนดเอง")
    val notSetTime = L("未设置时间", "Unscheduled", "未設定時間", "未設定時間", "時刻未設定", th = "ยังไม่ได้กำหนดเวลา")
    val coursesShareConfig = L("包含 %d 个相同配置的课程", "%d courses share this configuration", "包含 %d 個相同配置的課程", "包含 %d 個相同配置的課程", "同じ設定の授業が %d 件含まれています", th = "มี %d รายวิชาที่ใช้การตั้งค่าเดียวกัน")

    // ---- 节次/时间选择弹窗 ----
    val start = L("开始", "Start", "開始", "開始", "開始", th = "เริ่มต้น")
    val end = L("结束", "End", "結束", "結束", "終了", th = "สิ้นสุด")

    /** 星期一–星期日的单字格子标签（一…日 / Mon…Sun） */
    val dayLabels: List<L10n> = listOf(
        L("一", "Mon", "一", "一", "月", th = "จ."),
        L("二", "Tue", "二", "二", "火", th = "อ."),
        L("三", "Wed", "三", "三", "水", th = "พ."),
        L("四", "Thu", "四", "四", "木", th = "พฤ."),
        L("五", "Fri", "五", "五", "金", th = "ศ."),
        L("六", "Sat", "六", "六", "土", th = "ส."),
        L("日", "Sun", "日", "日", "日", th = "อา."),
    )

    // ---- 特殊课程安排 ----
    val name = L("名称", "Name", "名稱", "名稱", "名前", th = "ชื่อ")
    val addSpecialItem = L("添加安排", "Add Item", "新增安排", "添加安排", "予定を追加", th = "เพิ่มรายการ")
    val editSpecialItem = L("编辑安排", "Edit Item", "編輯安排", "編輯安排", "予定を編集", th = "แก้ไขรายการ")
    val deleteSpecialItem = L("删除该安排", "Delete This Item", "刪除該安排", "刪除該安排", "この予定を削除", th = "ลบรายการนี้")
    val noSpecialItems = L("还没有安排，点这里添加", "No items yet. Tap to add", "還沒有安排，點這裡新增", "還沒有安排，點這裡添加", "予定はまだありません。ここをタップして追加", th = "ยังไม่มีรายการ แตะเพื่อเพิ่ม")
    val unnamed = L("未命名", "Unnamed", "未命名", "未命名", "名称未設定", th = "ไม่มีชื่อ")
    val pickDaysHint = L("点选下方星期（不连续可分段保存）", "Tap weekdays below (non-contiguous selections are saved as separate ranges)", "點選下方星期（不連續可分段儲存）", "點擊下方星期（不連續可分段儲存）", "下の曜日をタップしてください（連続しない場合は分割して保存できます）", th = "แตะเลือกวันด้านล่าง (วันไม่ต่อเนื่องจะบันทึกแยกช่วง)")
    val weekDayN = L("周%s", "%s", "週%s", "週%s", "%s曜", th = "%s")
    val weekDayRange = L("周%s–周%s", "%s–%s", "週%s–週%s", "週%s–週%s", "%s曜〜%s曜", th = "%s–%s")
}
