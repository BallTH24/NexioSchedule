package com.haooz.chedule.i18n

/** 「AI 功能」页：免费额度、自带服务商设置与功能入口。 */
object AiStr {

    val freeQuota = L("免费额度", "Free Quota", "免費額度", "免費額度", "無料枠", th = "โควตาฟรี")
    val quotaShrink = L("通知精简", "Notification labels", "通知精簡", "通知精簡", "通知の短縮", th = "ย่อข้อความแจ้งเตือน")
    val quotaAgent = L("AI 教务导入", "AI academic import", "AI 教務匯入", "AI 教務導入", "AI 学務インポート", th = "นำเข้าด้วย AI")
    val quotaUsed = L("今天已用 %d / %d 次", "%d of %d used today", "今天已用 %d / %d 次", "今天已用 %d / %d 次", "本日は %d / %d 回使用済み", th = "วันนี้ใช้ไปแล้ว %d / %d ครั้ง")
    val quotaRemaining = L("剩余 %d 次", "%d left", "剩餘 %d 次", "剩餘 %d 次", "残り %d 回", th = "เหลือ %d ครั้ง")
    val quotaNote = L("每天 0 点重置；使用其它服务商不用免费额度", "Resets at midnight. Using your own provider does not consume free quota.", "每天 0 點重置；使用其他服務商不用免費額度", "每天 0 點重置；使用其他服務商不用免費額度", "毎日 0 時にリセットされます。他のプロバイダーを使用する場合は無料枠を消費しません。", th = "รีเซ็ตเวลา 00:00 น. หากใช้ผู้ให้บริการอื่นจะไม่หักโควตาฟรี")
    val quotaLoading = L("正在读取额度…", "Loading quota…", "正在讀取額度…", "正在讀取額度…", "無料枠を読み込み中…", th = "กำลังโหลดข้อมูลโควตา…")
    val quotaUnavailable = L("暂时拿不到额度信息", "Quota is unavailable right now", "暫時拿不到額度資訊", "暫時拿不到額度資訊", "現在、無料枠の情報を取得できません", th = "ไม่สามารถดึงข้อมูลโควตาได้ในขณะนี้")
    val retry = L("重试", "Retry", "重試", "重試", "再試行", th = "ลองใหม่")
    val serverDisabled = L("Nexio 免费 AI 暂未启用", "Nexio free AI is not enabled", "Nexio 免費 AI 暫未啟用", "Nexio 免費 AI 暫未啟用", "Nexio 無料 AI はまだ有効化されていません", th = "ยังไม่เปิดใช้งาน AI ฟรีของ Nexio")

    val byokSection = L("模型服务商", "Model Provider", "模型服務商", "模型服務商", "モデルプロバイダー", th = "ผู้ให้บริการโมเดล")
    val providerLabel = L("服务商", "Provider", "服務商", "服務商", "プロバイダー", th = "ผู้ให้บริการ")
    val providerFree = L("每日免费 AI", "Free daily AI", "每日免費 AI", "每日免費 AI", "毎日無料の AI", th = "AI ฟรีรายวัน")
    val providerCustom = L("自定义", "Custom", "自訂", "自訂", "カスタム", th = "กำหนดเอง")
    /** 免费额度且拿得到服务端模型名时用这条：显示名由服务端预设里填，可自定义 */
    val providerFreeModel = L("当前使用 Nexio 免费额度，模型：%s", "Nexio's free quota is in use · Model: %s", "目前使用 Nexio 免費額度，模型：%s", "現時使用 Nexio 免費額度，模型：%s", "Nexio の無料枠を使用中 · モデル：%s", th = "กำลังใช้โควตาฟรีของ Nexio · โมเดล: %s")
    val byokBaseUrl = L("接口地址", "Base URL", "接口地址", "接口地址", "接続先アドレス", th = "ที่อยู่ API (Base URL)")
    val byokBaseUrlHint = L("https://…/v1", "https://…/v1", "https://…/v1", "https://…/v1", "https://…/v1")
    val byokModel = L("模型名", "Model", "模型名", "模型名", "モデル名", th = "ชื่อโมเดล")
    val byokModelHint = L("模型 ID", "Model ID", "模型 ID", "模型 ID", "モデル ID", th = "Model ID")
    val modelCustom = L("自定义模型", "Custom model", "自訂模型", "自訂模型", "カスタムモデル", th = "โมเดลกำหนดเอง")
    val byokApiKey = L("API key", "API key", "API key", "API key", "API キー", th = "API key")
    val byokApiKeyHint = L("sk-...", "sk-...", "sk-...", "sk-...", "sk-...")
    val byokPrivacy = L("API key 只保存在本机，不会上传到服务器", "Your API key stays on this device and is never uploaded.", "API 金鑰只儲存在本機，不會上傳到伺服器", "API 金鑰只儲存在本機，不會上傳到伺服器", "API キーはこの端末にのみ保存され、サーバーにアップロードされません。", th = "API key จะถูกเก็บไว้ในเครื่องนี้เท่านั้น และจะไม่ถูกอัปโหลดไปยังเซิร์ฟเวอร์")
    val testConnection = L("测试", "Test", "測試", "測試", "テスト", th = "ทดสอบ")
    val testIdle = L("尚未测试", "Not tested yet", "尚未測試", "尚未測試", "未テスト", th = "ยังไม่ได้ทดสอบ")
    val testingConnection = L("测试中…", "Testing…", "測試中…", "測試中…", "テスト中…", th = "กำลังทดสอบ…")
    val testConnectionOk = L("连接正常，耗时 %d ms", "Connected in %d ms", "連線正常，耗時 %d ms", "連接正常，耗時 %d ms", "接続正常、所要時間 %d ms", th = "เชื่อมต่อสำเร็จ (%d ms)")
    val testServerOk = L("Nexio 免费 AI 可用", "Nexio free AI is available", "Nexio 免費 AI 可用", "Nexio 免費 AI 可用", "Nexio の無料AIを利用できます", th = "AI ฟรีของ Nexio พร้อมใช้งาน")
    val testConnectionFailed = L("连接失败：%s", "Connection failed: %s", "連線失敗：%s", "連接失敗：%s", "接続に失敗しました：%s", th = "เชื่อมต่อไม่สำเร็จ: %s")

    val features = L("功能入口", "Features", "功能入口", "功能入口", "機能へのアクセス", th = "ฟีเจอร์")
    val entryShrink = L("通知精简缩略语", "Shorten notification labels", "通知精簡縮略語", "通知精簡縮略語", "通知の略称を短縮", th = "ย่อป้ายข้อความแจ้งเตือน")
    val entryShrinkSummary = L("AI 自动压缩课程名与上课地点", "Let AI shorten course names and locations", "AI 自動壓縮課程名與上課地點", "AI 自動壓縮課程名與上課地點", "授業名と教室をAIで自動的に短縮", th = "ให้ AI ย่อชื่อวิชาและสถานที่เรียนอัตโนมัติ")
    val entryEduImport = L("AI 教务导入", "AI academic import", "AI 教務匯入", "AI 教務導入", "AI 学務インポート", th = "นำเข้าจากระบบทะเบียนด้วย AI")
    val entryEduImportSummary = L("自动读取教务系统并生成导入脚本", "Read the academic system and generate an import script", "自動讀取教務系統並產生匯入腳本", "自動讀取教務系統並產生導入腳本", "学務システムを自動で読み取り、インポートスクリプトを生成します", th = "อ่านข้อมูลจากระบบทะเบียนการศึกษาและสร้างสคริปต์นำเข้า")
    val entryTextImport = L("AI 文本导入", "AI text import", "AI 文本匯入", "AI 文本導入", "AI テキストインポート", th = "นำเข้าจากข้อความด้วย AI")
    val entryTextImportSummary = L("用提示词把课表文本整理成导入格式", "Turn schedule text into the import format with a prompt", "用提示詞把課表文字整理成匯入格式", "用提示詞把課表文字整理成導入格式", "プロンプトを使って時間割のテキストをインポート形式に整形", th = "ใช้พรอมต์แปลงข้อความตารางเรียนให้เป็นรูปแบบนำเข้า")
}
