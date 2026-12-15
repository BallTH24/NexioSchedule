package com.haooz.chedule.i18n

/**
 * 跨页面共用的高频文案。各页面的 Str 对象遇到语义一致的条目必须引用这里，
 * 不得重复定义；仅当语义有差别（如「取消」在某处特指某操作）才在本页面 Str 中新建。
 *
 * 本文件由公共维护，页面迁移时不修改它。
 */
object CommonStr {
    val ok = L("确定", "OK", "確定", "確定", "OK", th = "ตกลง")
    val cancel = L("取消", "Cancel", "取消", "取消", "キャンセル", th = "ยกเลิก")
    val confirm = L("确认", "Confirm", "確認", "確認", "確認", th = "ยืนยัน")
    val save = L("保存", "Save", "儲存", "保存", "保存", th = "บันทึก")
    val delete = L("删除", "Delete", "刪除", "刪除", "削除", th = "ลบ")
    val edit = L("编辑", "Edit", "編輯", "編輯", "編集", th = "แก้ไข")
    val add = L("添加", "Add", "新增", "添加", "追加", th = "เพิ่ม")
    val done = L("完成", "Done", "完成", "完成", "完了", th = "เสร็จสิ้น")
    val back = L("返回", "Back", "返回", "返回", "戻る", th = "ย้อนกลับ")
    val close = L("关闭", "Close", "關閉", "關閉", "閉じる", th = "ปิด")
    val searchHint = L("试试更短的关键词", "Try a shorter search term", "試試更短的關鍵字", "試試更短的關鍵字", "短いキーワードで検索してみてください", th = "ลองใช้คำค้นหาที่สั้นลง")
    val retry = L("重试", "Retry", "重試", "重試", "再試行", th = "ลองอีกครั้ง")
    val copy = L("复制", "Copy", "複製", "複製", "コピー", th = "คัดลอก")
    val copied = L("已复制", "Copied", "已複製", "已複製", "コピーしました", th = "คัดลอกแล้ว")
    val update = L("更新", "Update", "更新", "更新", "更新", th = "อัปเดต")
    val other = L("其他", "Other", "其他", "其他", "その他", th = "อื่นๆ")
    val more = L("更多", "More", "更多", "更多", "もっと見る", th = "เพิ่มเติม")
    val settings = L("设置", "Settings", "設定", "設定", "設定", th = "ตั้งค่า")
    val no = L("否", "No", "否", "否", "いいえ", th = "ไม่")
    val on = L("开启", "On", "開啟", "開啟", "オン", th = "เปิด")
    val off = L("关闭", "Off", "關閉", "關閉", "オフ", th = "ปิด")
    val enable = L("启用", "Enable", "啟用", "啟用", "有効にする", th = "เปิดใช้งาน")
    val disable = L("停用", "Disable", "停用", "停用", "無効にする", th = "ปิดใช้งาน")
    val default = L("默认", "Default", "預設", "預設", "デフォルト", th = "ค่าเริ่มต้น")
    val notRequired = L("非必填", "Not required", "非必填", "非必填", "任意", th = "ไม่บังคับ")
    val unknown = L("未知", "Unknown", "未知", "未知", "不明", th = "ไม่ทราบ")
    val notSet = L("未设置", "Not set", "未設定", "未設定", "未設定", th = "ไม่ได้ตั้งค่า")
    val loading = L("加载中…", "Loading…", "載入中…", "載入中…", "読み込み中…", th = "กำลังโหลด…")
    val success = L("成功", "Success", "成功", "成功", "成功", th = "สำเร็จ")
    val failed = L("失败", "Failed", "失敗", "失敗", "失敗", th = "ล้มเหลว")
    val deleteSuccess = L("删除成功", "Deleted", "刪除成功", "刪除成功", "削除しました", th = "ลบแล้ว")
    val today = L("今日", "Today", "今日", "今日", "今日", th = "วันนี้")
    val week = L("周", "Week", "週", "週", "週", th = "สัปดาห์")
    val weekdayMon = L("周一", "Mon", "週一", "週一", "月曜", th = "จ.")
    val weekdayTue = L("周二", "Tue", "週二", "週二", "火曜", th = "อ.")
    val weekdayWed = L("周三", "Wed", "週三", "週三", "水曜", th = "พ.")
    val weekdayThu = L("周四", "Thu", "週四", "週四", "木曜", th = "พฤ.")
    val weekdayFri = L("周五", "Fri", "週五", "週五", "金曜", th = "ศ.")
    val weekdaySat = L("周六", "Sat", "週六", "週六", "土曜", th = "ส.")
    val weekdaySun = L("周日", "Sun", "週日", "週日", "日曜", th = "อา.")
    val dateN = L("%d日", "%d", "%d日", "%d日", "%d日", th = "%d")
    val weekN = L("第%d周", "Week %d", "第%d週", "第%d週", "第%d週", th = "สัปดาห์ที่ %d")
    val language = L("语言", "Language", "語言", "語言", "言語", th = "ภาษา")
    val appLanguage = L("应用语言", "App Language", "應用語言", "應用語言", "アプリの言語", th = "ภาษาของแอป")
    // 语言名称用各自语言的原生写法，不随界面语言变化；「跟随系统」是界面文案，照常本地化。
    // 五条语言名在每种界面语言下都写同一个原生名称：切换语言时列表只换选中项，不换写法。
    val followSystem = L("跟随系统", "Follow system", "跟隨系統", "跟隨系統", "システムに従う", th = "ตามระบบ")
    val simplifiedChinese = L("简体中文", "简体中文")
    val traditionalChineseTw = L("繁體中文（台灣）", "繁體中文（台灣）")
    val traditionalChineseHk = L("繁體中文（香港）", "繁體中文（香港）")
    val japanese = L("日本語", "日本語")
    val english = L("English", "English")
    val thai = L("ไทย", "ไทย")
}
