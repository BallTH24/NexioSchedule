package com.haooz.chedule.data.mcp

/** 单个 MCP 工具的名称与说明（服务端拿去当工具描述，页面拿去展示）。 */
data class McpToolSpec(
    val name: String,
    val descriptionZh: String,
    val descriptionEn: String,
    val descriptionTh: String = descriptionEn,
)

/**
 * 本地 MCP 服务的对外契约：端口、地址与工具清单。
 *
 * 服务端与设置页共用同一份，避免两边描述漂移。
 * 写操作统一「先预览、再确认」：首次调用只返回摘要，带 `confirm=true` 与
 * `pending_id` 再调一次才落库；可用 `undo_last_change` 回滚。
 */
object McpToolCatalog {

    const val PORT = 26611

    const val SERVER_URL = "http://127.0.0.1:$PORT/mcp"

    val tools: List<McpToolSpec> = listOf(
        McpToolSpec(
            name = "get_courses_on_date",
            descriptionZh = "查某天课程与特殊课程，不传 date 为今天。",
            descriptionEn = "List courses and special blocks on a date; today when omitted.",
            descriptionTh = "แสดงรายวิชาและคาบพิเศษในวันที่ระบุ หากไม่ระบุจะใช้วันนี้",
        ),
        McpToolSpec(
            name = "get_week_courses",
            descriptionZh = "查某教学周课表与特殊课程，不传 week 为当前周。",
            descriptionEn = "List a teaching week with special blocks; current week when omitted.",
            descriptionTh = "แสดงตารางเรียนและคาบพิเศษในสัปดาห์ที่ระบุ หากไม่ระบุจะใช้สัปดาห์ปัจจุบัน",
        ),
        McpToolSpec(
            name = "get_semester_info",
            descriptionZh = "学期信息：当前周、总周数、开学日期。",
            descriptionEn = "Semester info: week, total weeks, start date.",
            descriptionTh = "ข้อมูลภาคเรียน: สัปดาห์ปัจจุบัน จำนวนสัปดาห์ทั้งหมด และวันเปิดภาคเรียน",
        ),
        McpToolSpec(
            name = "get_next_class",
            descriptionZh = "下一节要上的课，含特殊课程。",
            descriptionEn = "The next upcoming class, special blocks included.",
            descriptionTh = "วิชาเรียนถัดไปที่กำลังจะถึง รวมคาบพิเศษ",
        ),
        McpToolSpec(
            name = "search_courses",
            descriptionZh = "按课程名、教师、地点或备注搜索，含特殊课程。",
            descriptionEn = "Search courses and special blocks by name, teacher, location or note.",
            descriptionTh = "ค้นหารายวิชาและคาบพิเศษตามชื่อ อาจารย์ สถานที่ หรือหมายเหตุ",
        ),
        McpToolSpec(
            name = "get_special_courses",
            descriptionZh = "特殊课程（早读/大课间等无编号时段）及其按星期的安排。",
            descriptionEn = "Special blocks (morning reading, long breaks) and their weekly arrangements.",
            descriptionTh = "คาบพิเศษ (เช่น อ่านหนังสือเช้า พักเบรกยาว) และกำหนดการรายสัปดาห์",
        ),
        McpToolSpec(
            name = "add_course",
            descriptionZh = "新增课程；先预览后确认。",
            descriptionEn = "Add a course; preview then confirm.",
            descriptionTh = "เพิ่มรายวิชา (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "update_course",
            descriptionZh = "修改课程，含星期、节次与周次；先预览后确认。",
            descriptionEn = "Edit a course, including weekday, sections and weeks.",
            descriptionTh = "แก้ไขรายวิชา รวมถึงวันเรียน คาบ และสัปดาห์",
        ),
        McpToolSpec(
            name = "delete_course",
            descriptionZh = "删除课程；先预览后确认。",
            descriptionEn = "Delete a course; preview then confirm.",
            descriptionTh = "ลบรายวิชา (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "add_special_course",
            descriptionZh = "新增特殊课程（自定时间与星期）；先预览后确认。",
            descriptionEn = "Add a special block with times and days; preview then confirm.",
            descriptionTh = "เพิ่มคาบพิเศษพร้อมเวลาและวัน (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "update_special_course",
            descriptionZh = "改特殊课程的时间、名称或星期安排；先预览后确认。",
            descriptionEn = "Edit a special block's time, name or day arrangements; preview then confirm.",
            descriptionTh = "แก้ไขเวลา ชื่อ หรือวันของคาบพิเศษ (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "delete_special_course",
            descriptionZh = "删除特殊课程，可按某一天取消；先预览后确认。",
            descriptionEn = "Delete a special block, optionally only on one day; preview then confirm.",
            descriptionTh = "ลบคาบพิเศษ หรือยกเลิกเฉพาะบางวัน (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "move_course_occurrence",
            descriptionZh = "只把某一天的课移到另一天；先预览后确认。",
            descriptionEn = "Move one occurrence to another date; preview then confirm.",
            descriptionTh = "ย้ายคาบเรียนของวันหนึ่งไปยังอีกวัน (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "cancel_class_on_date",
            descriptionZh = "停掉某天的课；先预览后确认。",
            descriptionEn = "Cancel classes on a date; preview then confirm.",
            descriptionTh = "งดเรียนในวันที่ระบุ (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "add_holiday",
            descriptionZh = "新增放假区间；先预览后确认。",
            descriptionEn = "Add a holiday range; preview then confirm.",
            descriptionTh = "เพิ่มช่วงวันหยุด (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "remove_holiday",
            descriptionZh = "删除假期；先预览后确认。",
            descriptionEn = "Remove a holiday; preview then confirm.",
            descriptionTh = "ลบวันหยุด (ดูตัวอย่างก่อนยืนยัน)",
        ),
        McpToolSpec(
            name = "set_semester_info",
            descriptionZh = "改开学日期、总周数或当前周。",
            descriptionEn = "Update start date, total weeks or current week.",
            descriptionTh = "แก้ไขวันเปิดภาคเรียน จำนวนสัปดาห์ทั้งหมด หรือสัปดาห์ปัจจุบัน",
        ),
        McpToolSpec(
            name = "undo_last_change",
            descriptionZh = "撤销上一次修改。",
            descriptionEn = "Undo the last change.",
            descriptionTh = "เลิกทำการแก้ไขล่าสุด",
        ),
    )
}
