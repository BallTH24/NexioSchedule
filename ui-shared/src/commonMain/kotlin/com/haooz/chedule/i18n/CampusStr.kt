package com.haooz.chedule.i18n

internal object CampusStr {
    val title = L("校园生活", "Campus Life", "校園生活", "校園生活", "キャンパスライフ", th = "ชีวิตในรั้วมหาวิทยาลัย")
    val pull = L("下拉进入校园生活", "Pull down to open Campus Life", "下拉進入校園生活", "下拉進入校園生活", "下に引いてキャンパスライフを開く", th = "ดึงลงเพื่อเข้าสู่ชีวิตในรั้วมหาวิทยาลัย")
    val release = L("松开进入校园生活", "Release to open Campus Life", "放開進入校園生活", "放手進入校園生活", "指を離してキャンパスライフを開く", th = "ปล่อยเพื่อเข้าสู่ชีวิตในรั้วมหาวิทยาลัย")
    val open = L("进入校园生活", "Open Campus Life", "進入校園生活", "進入校園生活", "キャンパスライフを開く", th = "เข้าสู่ชีวิตในรั้วมหาวิทยาลัย")
    val returnHome = L("返回首页", "Back to Home", "返回首頁", "返回首頁", "ホームに戻る", th = "กลับหน้าหลัก")

    val school = L("学校登录", "School sign-in", "學校登入", "學校登入", "学校アカウントでログイン", th = "เข้าสู่ระบบสถานศึกษา")
    val exams = L("考试安排", "Exam schedule", "考試安排", "考試安排", "試験日程", th = "ตารางสอบ")
    val grades = L("成绩查询", "Grades", "成績查詢", "成績查詢", "成績照会", th = "ผลการเรียน")
    val update = L("课表更新", "Timetable updates", "課表更新", "課表更新", "時間割の更新", th = "อัปเดตตารางเรียน")
    val credits = L("选修学分查询", "Elective credits", "選修學分查詢", "選修學分查詢", "選択科目の単位", th = "หน่วยกิตวิชาเลือก")
    val unavailable = L("暂未开放", "Coming soon", "尚未開放", "尚未開放", "準備中", th = "เร็วๆ นี้")
    val preview = L("功能预览", "Preview", "功能預覽", "功能預覽", "プレビュー", th = "ตัวอย่างฟีเจอร์")
    val examsHint = L("同步显示在「今日」和「课程表」", "Exams also appear in Today and Timetable.", "同步顯示在「今日」和「課程表」", "同步顯示在「今日」和「課程表」", "試験は「今日」と「時間割」にも表示されます", th = "แสดงการสอบในหน้าวันนี้และตารางเรียนด้วย")
    val gradesHint = L("按学期查看各科成绩", "View grades by term.", "按學期查看各科成績", "按學期查看各科成績", "学期ごとに成績を確認", th = "ดูผลการเรียนตามภาคเรียน")
    val updateHint = L("同步教务系统的最新课表", "Sync your timetable with your school.", "同步教務系統的最新課表", "同步教務系統的最新課表", "学校の最新の時間割を同期", th = "ซิงค์ตารางเรียนล่าสุดจากสถานศึกษา")
    val creditsHint = L("查看已修和剩余选修学分", "Check earned and remaining elective credits.", "查看已修及剩餘選修學分", "查看已修及剩餘選修學分", "選択科目の修得単位と残りを確認", th = "ตรวจสอบหน่วยกิตวิชาเลือกที่ได้และที่เหลือ")

    val springSummer = L("%d年 春夏学期", "Spring / Summer %d", "%d年 春夏學期", "%d年 春夏學期", "%d年 春夏学期", th = "ภาคฤดูใบไม้ผลิ / ฤดูร้อน %d")
    val autumnWinter = L("%d年 秋冬学期", "Autumn / Winter %d", "%d年 秋冬學期", "%d年 秋冬學期", "%d年 秋冬学期", th = "ภาคฤดูใบไม้ร่วง / ฤดูหนาว %d")

    val now = L("正在", "Now", "正在", "正在", "現在", th = "ตอนนี้")
    val ongoing = L("正在考试", "In progress", "正在考試", "正在考試", "試験中", th = "กำลังสอบ")
    val upcoming = L("待考", "Upcoming", "待考", "待考", "これからの試験", th = "กำลังจะมาถึง")
    val empty = L("还没有考试安排", "No exams yet", "還沒有考試安排", "暫無考試安排", "試験の予定はありません", th = "ยังไม่มีตารางสอบ")
    val addFirst = L("手动添加第一场考试", "Add your first exam", "手動新增第一場考試", "手動新增首場考試", "最初の試験を追加", th = "เพิ่มการสอบรายการแรก")
    val allEnded = L("暂无待考科目", "No upcoming exams", "暫無待考科目", "暫無待考科目", "今後の試験はありません", th = "ไม่มีวิชาที่รอสอบ")

    // 仅在卡片上标注类型与座位，编辑、保存仍使用原始科目和座位号。
    val examLabel = L("考试", "Exam", "考試", "考試", "試験", th = "สอบ")
    val examCardSeat = L("座位 %s", "Seat %s", "座位 %s", "座位 %s", "座席 %s", th = "ที่นั่ง %s")
    val examsToday = Lp(
        "今天有 %d 场考试", "%d exam today", "%d exams today",
        "今天有 %d 場考試", "今天有 %d 場考試", "今日の試験は%d件です",
        th = "วันนี้มีสอบ %d วิชา",
    )

    // ── 考试编辑 ──
    val addExam = L("添加考试", "New exam", "新增考試", "新增考試", "試験を追加", th = "เพิ่มการสอบ")
    val editExam = L("编辑考试", "Edit exam", "編輯考試", "編輯考試", "試験を編集", th = "แก้ไขการสอบ")
    val deleteExam = L("删除考试", "Delete exam", "刪除考試", "刪除考試", "試験を削除", th = "ลบการสอบ")
    val subject = L("科目", "Subject", "科目", "科目", "科目", th = "วิชา")
    val room = L("考场", "Room", "考場", "試場", "試験会場", th = "ห้องสอบ")
    val seatNumber = L("座位号", "Seat no.", "座位號碼", "座位編號", "座席番号", th = "เลขที่นั่ง")
    val examColor = L("考试颜色", "Exam color", "考試顏色", "考試顏色", "試験の色", th = "สีการสอบ")
    val examReminderAtStart = L("考试开始时", "At start time", "考試開始時", "考試開始時", "試験開始時", th = "เมื่อถึงเวลาเริ่มสอบ")
    val enterSubject = L("请填写考试科目", "Enter the exam subject", "請填寫考試科目", "請填寫考試科目", "試験科目を入力してください", th = "โปรดระบุวิชาที่สอบ")
    val examTimeError = L(
        "结束时间须晚于开始时间，且不能跨天",
        "Choose a later end time on the same day.",
        "結束時間須晚於開始時間，且不能跨日",
        "結束時間須晚於開始時間，且不能跨日",
        "終了時刻は同じ日の開始時刻より後にしてください",
        th = "เวลาสิ้นสุดต้องอยู่หลังเวลาเริ่มต้นในวันเดียวกัน"
    )
    val calendarPermissionRequired = L(
        "需要日历权限才能保存考试",
        "Allow calendar access to save this exam.",
        "需要日曆權限才能儲存考試",
        "需要日曆權限才能儲存考試",
        "試験の保存にはカレンダーへのアクセス権限が必要です",
        th = "โปรดอนุญาตการเข้าถึงปฏิทินเพื่อบันทึกการสอบนี้"
    )
}
