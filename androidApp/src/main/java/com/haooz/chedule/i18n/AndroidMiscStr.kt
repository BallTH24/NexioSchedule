package com.haooz.chedule.i18n

/**
 * androidApp 宿主层杂项文案（导入/导出、更新、崩溃日志、Web 导入桥、
 * 文件 SAF 通道、小组件状态、主页/设置注入层）。
 *
 * 与 CommonStr / BackupStr / ImportStr 等已有命名空间语义完全一致的字面量
 * 直接复用那边，不在这里重复定义。
 */
object AndroidMiscStr {

    // ---- 课表导入（ScheduleImport / AndroidBridge）----

    val importFailed = L("导入失败", "Import failed", "匯入失敗", "導入失敗", "読み込みに失敗しました", th = "นำเข้าไม่สำเร็จ")
    val parseFailed = L("课程数据解析失败", "Failed to parse course data", "課程資料解析失敗", "課程數據解析失敗", "授業データの解析に失敗しました", th = "แยกวิเคราะห์ข้อมูลรายวิชาไม่สำเร็จ")
    val parseFailedN = L("课程数据解析失败：%s", "Failed to parse course data: %s", "課程資料解析失敗：%s", "課程數據解析失敗：%s", "授業データの解析に失敗しました：%s", th = "แยกวิเคราะห์ข้อมูลรายวิชาไม่สำเร็จ: %s")
    val noCourseData = L("未获取到课程数据", "No course data received", "未獲取到課程資料", "未獲取到課程數據", "授業データを取得できませんでした", th = "ไม่ได้รับข้อมูลรายวิชา")
    val shareCodeInvalidHttpN = L("分享码已失效或网络异常（HTTP %d）", "Share code expired or network error (HTTP %d)", "分享碼已失效或網路異常（HTTP %d）", "分享碼已失效或網絡異常（HTTP %d）", "共有コードの有効期限が切れた、またはネットワーク異常です（HTTP %d）", th = "รหัสแชร์หมดอายุหรือเครือข่ายขัดข้อง (HTTP %d)")
    val starLinkInvalidResponse = L("星链课表响应格式无效", "Invalid StarLink schedule response", "星鏈課表響應格式無效", "星鏈課表響應格式無效", "星链 時間割のレスポンス形式が無効です", th = "รูปแบบการตอบกลับตารางเรียน StarLink ไม่ถูกต้อง")
    val unknownTeacher = L("未知教师", "Unknown teacher", "未知教師", "未知教師", "担当教員不明", th = "ไม่ทราบอาจารย์")
    val noLocation = L("未排地点", "No location", "未排地點", "未排地點", "場所未設定", th = "ยังไม่ระบุสถานที่")
    val wakeUpScriptDownloadFailed = L("WakeUp 适配脚本下载失败，请检查网络后重试", "Failed to download the WakeUp adapter script. Check your network and try again", "WakeUp 適配指令碼下載失敗，請檢查網路後重試", "WakeUp 適配腳本下載失敗，請檢查網絡後重試", "WakeUp 対応スクリプトのダウンロードに失敗しました。ネットワークを確認して再試行してください", th = "ดาวน์โหลดสคริปต์ตัวแปลง WakeUp ไม่สำเร็จ โปรดตรวจสอบเครือข่ายแล้วลองใหม่")
    val wakeUpScriptEmpty = L("WakeUp 适配脚本为空", "The WakeUp adapter script is empty", "WakeUp 適配指令碼為空", "WakeUp 適配腳本為空", "WakeUp 対応スクリプトが空です", th = "สคริปต์ตัวแปลง WakeUp ว่างเปล่า")
    val wakeUpScriptStartFailed = L("WakeUp 脚本启动失败", "Failed to start the WakeUp script", "WakeUp 指令碼啟動失敗", "WakeUp 腳本啓動失敗", "WakeUp スクリプトの起動に失敗しました", th = "เริ่มทำงานสคริปต์ WakeUp ไม่สำเร็จ")
    val wakeUpWebViewCreateFailed = L("WakeUp WebView 创建失败", "Failed to create the WakeUp WebView", "WakeUp WebView 建立失敗", "WakeUp WebView 創建失敗", "WakeUp WebView の作成に失敗", th = "สร้าง WakeUp WebView ไม่สำเร็จ")
    val clipboardShareLabel = L("Nexio课表口令", "Nexio share code", "Nexio課表口令", "Nexio課表口令", "Nexio 時間割の共有コード", th = "รหัสแชร์ตารางเรียน Nexio")

    // ---- 课表导出（ScheduleExport）----

    val serverErrorHttpN = L("服务器错误 HTTP %d", "Server error HTTP %d", "伺服器錯誤 HTTP %d", "伺服器錯誤 HTTP %d", "サーバーエラー HTTP %d", th = "เซิร์ฟเวอร์ขัดข้อง HTTP %d")
    val serverNoCodeReturned = L("服务器未返回口令", "The server did not return a share code", "伺服器未返回口令", "伺服器未返回口令", "サーバーが共有コードを返しませんでした", th = "เซิร์ฟเวอร์ไม่ได้ส่งคืนรหัสแชร์")
    val scheduleDataInvalid = L("课表数据无效", "Invalid schedule data", "課表資料無效", "課表數據無效", "時間割データが無効です", th = "ข้อมูลตารางเรียนไม่ถูกต้อง")
    val sharedScheduleName = L("分享的课表", "Shared schedule", "分享的課表", "分享的課表", "共有された時間割", th = "ตารางเรียนที่แชร์")
    // 有效期用服务端返回的 expires_in 渲染（此前写死「30 分钟」，服务端一调就与实际不符）
    val shareTextNN = L("我分享了课表「%s」\n口令：%s\n打开 Nexio课程表，用口令导入即可（%s 分钟内有效）", "I shared my schedule \"%s\"\nCode: %s\nOpen Nexio Schedule and import with this code (valid for %s minutes)", "我分享了課表「%s」\n口令：%s\n開啟 Nexio課程表，用口令匯入即可（%s 分鐘內有效）", "我分享了課表「%s」\n口令：%s\n打開 Nexio課程表，用口令導入即可（%s 分鐘內有效）", "時間割「%s」を共有しました\n共有コード：%s\nNexio 時間割を開き、コードでインポートしてください（%s 分間有効）", th = "ฉันได้แชร์ตารางเรียน \"%s\"\nรหัส: %s\nเปิดตารางเรียน Nexio แล้วนำเข้าด้วยรหัสนี้ (ใช้ได้ภายใน %s นาที)")
    val shareScheduleChooser = L("分享课表", "Share Schedule", "分享課表", "分享課表", "時間割を共有", th = "แชร์ตารางเรียน")
    val scheduleEmptyNoShareN = L("「%s」课表为空，无法分享", "\"%s\" is empty and cannot be shared", "「%s」課表為空，無法分享", "「%s」課表為空，無法分享", "「%s」の時間割は空のため共有できません", th = "ตารางเรียน \"%s\" ว่างเปล่า ไม่สามารถแชร์ได้")
    val generatingShareCode = L("正在生成分享口令…", "Generating share code…", "正在生成分享口令…", "正在生成分享口令…", "共有コードを生成中…", th = "กำลังสร้างรหัสแชร์…")
    val codeCopiedValidN = L("口令已复制：「%s」%s 分钟内有效", "Code copied: \"%s\". Valid for %s minutes", "口令已複製：「%s」%s 分鐘內有效", "口令已複製：「%s」%s 分鐘內有效", "共有コードをコピーしました：「%s」%s 分間有効", th = "คัดลอกรหัสแล้ว: \"%s\" (ใช้ได้ภายใน %s นาที)")
    val codeCopiedImageFailedN = L("口令已复制「%s」，但生成图片失败", "Code copied: \"%s\", but generating the image failed", "口令已複製「%s」，但生成圖片失敗", "口令已複製「%s」，但生成圖片失敗", "コード「%s」をコピーしましたが、画像の生成に失敗しました", th = "คัดลอกรหัส \"%s\" แล้ว แต่สร้างรูปภาพไม่สำเร็จ")
    val shareFailedN = L("分享失败：%s", "Share failed: %s", "分享失敗：%s", "分享失敗：%s", "共有に失敗しました：%s", th = "แชร์ไม่สำเร็จ: %s")
    val saveImageFailed = L("生成课表图片失败", "Failed to generate the schedule image", "生成課表圖片失敗", "生成課表圖片失敗", "時間割画像の生成に失敗しました", th = "สร้างรูปภาพตารางเรียนไม่สำเร็จ")
    val scheduleImageSaved = L("已保存到相册", "Saved to gallery", "已儲存到相簿", "已保存到相冊", "アルバムに保存しました", th = "บันทึกลงในอัลบั้มแล้ว")
    val networkErrorShort = L("网络错误", "Network error", "網路錯誤", "網絡錯誤", "ネットワークエラー", th = "เครือข่ายขัดข้อง")

    // ---- 应用更新（UpdateChecker / UpdateInstaller / AndroidUpdateController）----

    val logCheckDoneN = L("检查完成：channel=%s, hasUpdate=%s, remote=%s, local=%s", "Check done: channel=%s, hasUpdate=%s, remote=%s, local=%s", "檢查完成：channel=%s, hasUpdate=%s, remote=%s, local=%s", "檢查完成：channel=%s, hasUpdate=%s, remote=%s, local=%s", "チェック完了: channel=%s, hasUpdate=%s, remote=%s, local=%s", th = "ตรวจสอบเสร็จสิ้น: channel=%s, hasUpdate=%s, remote=%s, local=%s")
    val logCheckUpdateFailed = L("检查更新失败", "Failed to check for updates", "檢查更新失敗", "檢查更新失敗", "更新の確認に失敗しました", th = "ตรวจสอบการอัปเดตไม่สำเร็จ")
    val logReleaseNoApkN = L("release %s 未下发 APK 资产，下载时回源重查", "release %s shipped no APK asset; re-fetching at download time", "release %s 未下發 APK 資產，下載時回源重查", "release %s 未下發 APK 資產，下載時回源重查", "release %s に APK アセットが含まれていないため、ダウンロード時に再取得します", th = "รีลีส %s ไม่มีไฟล์ APK แนบมา จะดึงข้อมูลใหม่อีกครั้งขณะดาวน์โหลด")
    val logResolveUrlFoundN = L("回源解析到下载地址：%s channel=%s source=%s", "Resolved download URL: %s channel=%s source=%s", "回源解析到下載地址：%s channel=%s source=%s", "回源解析到下載地址：%s channel=%s source=%s", "ダウンロード元を解決しました：%s channel=%s source=%s", th = "พบลิงก์ดาวน์โหลดแล้ว: %s channel=%s source=%s")
    val logResolveUrlFailedN = L("未解析到 %s 的下载地址（缓存与回源均失败）source=%s", "No download URL resolved for %s (cache and re-fetch both failed) source=%s", "未解析到 %s 的下載地址（快取與回源均失敗）source=%s", "未解析到 %s 的下載地址（緩存與回源均失敗）source=%s", "%s のダウンロード URL を解決できませんでした（キャッシュ・回源ともに失敗）source=%s", th = "ไม่พบลิงก์ดาวน์โหลดสำหรับ %s (ล้มเหลวทั้งแคชและการดึงข้อมูลใหม่) source=%s")
    val logSha256FailedN = L("SHA-256 计算失败：%s", "SHA-256 computation failed: %s", "SHA-256 計算失敗：%s", "SHA-256 計算失敗：%s", "SHA-256 の計算に失敗しました：%s", th = "คำนวณค่า SHA-256 ไม่สำเร็จ: %s")
    val apkIncompleteOrCorrupt = L("安装包不完整或已损坏", "The APK is incomplete or corrupted", "安裝包不完整或已損壞", "安裝包不完整或已損壞", "APK が不完全または破損しています", th = "ไฟล์ APK ไม่สมบูรณ์หรือเสียหาย")
    val apkCentralDirDamaged = L("安装包不完整（中央目录损坏）", "The APK is incomplete (central directory damaged)", "安裝包不完整（中央目錄損壞）", "安裝包不完整（中央目錄損壞）", "インストールパッケージが不完全です（セントラルディレクトリが破損）", th = "ไฟล์ APK ไม่สมบูรณ์ (central directory เสียหาย)")
    val logApkParseErrorN = L("解析安装包异常：%s", "Exception while parsing the APK: %s", "解析安裝包異常：%s", "解析安裝包異常：%s", "インストールパッケージの解析中に例外が発生しました：%s", th = "เกิดข้อยกเว้นขณะแยกวิเคราะห์ APK: %s")
    val apkParseFailedN = L("安装包解析失败：%s", "Failed to parse the APK: %s", "安裝包解析失敗：%s", "安裝包解析失敗：%s", "インストールパッケージの解析に失敗しました：%s", th = "แยกวิเคราะห์ APK ไม่สำเร็จ: %s")
    val apkParseFailedCorrupt = L("安装包解析失败：包体损坏", "Failed to parse the APK: package corrupted", "安裝包解析失敗：包體損壞", "安裝包解析失敗：包體損壞", "インストールパッケージの解析に失敗しました：パッケージが破損しています", th = "แยกวิเคราะห์ APK ไม่สำเร็จ: แพ็กเกจเสียหาย")
    val packageNameMismatchN = L("包名不匹配：%s", "Package name mismatch: %s", "包名不匹配：%s", "包名不匹配：%s", "パッケージ名が一致しません：%s", th = "ชื่อแพ็กเกจไม่ตรงกัน: %s")
    val signerMismatch = L("签名与已安装应用不一致", "Signature differs from the installed app", "簽名與已安裝應用不一致", "簽名與已安裝應用不一致", "署名がインストール済みアプリと一致しません", th = "ลายเซ็นไม่ตรงกับแอปที่ติดตั้งอยู่")
    val apkVersionNotNewerNN = L("安装包版本(%d)不高于当前(%d)", "APK version (%d) is not newer than the current one (%d)", "安裝包版本(%d)不高於當前(%d)", "安裝包版本(%d)不高於當前(%d)", "インストールパッケージのバージョン(%d)が現在のもの(%d)より新しくありません", th = "เวอร์ชัน APK (%d) ไม่ใหม่กว่าเวอร์ชันปัจจุบัน (%d)")
    val digestCalcFailed = L("校验值计算失败", "Failed to compute the checksum", "校驗值計算失敗", "校驗值計算失敗", "チェックサムの計算に失敗しました", th = "คำนวณค่าตรวจสอบ (checksum) ไม่สำเร็จ")
    val digestMismatch = L("校验值不匹配，文件可能已损坏", "Checksum mismatch; the file may be corrupted", "校驗值不匹配，檔案可能已損壞", "校驗值不匹配，檔案可能已損壞", "チェックサムが一致しません。ファイルが破損している可能性があります", th = "ค่าตรวจสอบ (checksum) ไม่ตรงกัน ไฟล์อาจเสียหาย")
    val logCleanPartN = L("清理下载中间态：%s", "Cleaned up partial download: %s", "清理下載中間態：%s", "清理下載中間態：%s", "ダウンロードの中途状態をクリア：%s", th = "ล้างไฟล์ดาวน์โหลดที่ค้างไว้แล้ว: %s")
    val logCleanCorruptApkN = L("清理损坏APK: %s 原因=%s", "Cleaned up corrupt APK: %s reason=%s", "清理損壞APK: %s 原因=%s", "清理損壞APK: %s 原因=%s", "破損した APK を削除しました: %s 理由=%s", th = "ล้างไฟล์ APK ที่เสียหายแล้ว: %s สาเหตุ=%s")
    val logCleanedApkN = L("已清理APK: %s complete=%s keepTag=%s", "Cleaned up APK: %s complete=%s keepTag=%s", "已清理APK: %s complete=%s keepTag=%s", "已清理APK: %s complete=%s keepTag=%s", "APK を削除しました: %s complete=%s keepTag=%s", th = "ล้างไฟล์ APK แล้ว: %s complete=%s keepTag=%s")
    val logCleanOldApksFailed = L("清理旧APK失败", "Failed to clean up old APKs", "清理舊APK失敗", "清理舊APK失敗", "古い APK の削除に失敗しました", th = "ล้างไฟล์ APK เก่าไม่สำเร็จ")
    val logLocalApkInvalidN = L("本地APK无效，已删除重下：%s 原因=%s", "Local APK invalid, deleted for re-download: %s reason=%s", "本地APK無效，已刪除重下：%s 原因=%s", "本地APK無效，已刪除重下：%s 原因=%s", "ローカル APK が無効なため削除して再ダウンロードしました: %s 理由=%s", th = "ไฟล์ APK ในเครื่องไม่ถูกต้อง ลบเพื่อดาวน์โหลดใหม่แล้ว: %s สาเหตุ=%s")
    val downloadUrlNotFound = L("未找到下载链接", "Download URL not found", "未找到下載連結", "未找到下載鏈接", "ダウンロードリンクが見つかりません", th = "ไม่พบลิงก์ดาวน์โหลด")
    val apkDownloadIncompleteN = L("APK 下载不完整：%s/%s", "APK download incomplete: %s/%s", "APK 下載不完整：%s/%s", "APK 下載不完整：%s/%s", "APK のダウンロードが不完全です：%s/%s", th = "ดาวน์โหลด APK ไม่สมบูรณ์: %s/%s")
    val logNoContentLengthN = L("服务端未声明长度，改用解析级校验：%s", "Server sent no content length; falling back to parse-level verification: %s", "服務端未宣告長度，改用解析級校驗：%s", "服務端未聲明長度，改用解析級校驗：%s", "サーバーが長さを通知していないため、解析時の検証に切り替えます：%s", th = "เซิร์ฟเวอร์ไม่ได้ระบุขนาดไฟล์ ใช้การตรวจสอบระดับการแยกวิเคราะห์แทน: %s")
    val apkVerifyFailedN = L("APK 校验失败：%s", "APK verification failed: %s", "APK 校驗失敗：%s", "APK 校驗失敗：%s", "APKの検証に失敗しました：%s", th = "ยืนยันความถูกต้องของ APK ไม่สำเร็จ: %s")
    val apkFinalizeFailed = L("APK 落盘失败", "Failed to finalize the APK file", "APK 落盤失敗", "APK 落盤失敗", "APK の書き出しに失敗", th = "บันทึกไฟล์ APK ขั้นสุดท้ายไม่สำเร็จ")
    val logSilentInstallFallbackN = L("静默安装失败，回退系统安装器：%s", "Silent install failed, falling back to the system installer: %s", "靜默安裝失敗，回退系統安裝器：%s", "靜默安裝失敗，回退系統安裝器：%s", "サイレントインストールに失敗したため、システムインストーラーに切り替えました：%s", th = "ติดตั้งแบบเงียบไม่สำเร็จ กำลังสลับไปใช้ตัวติดตั้งของระบบ: %s")
    val silentInstallFallback = L("静默安装失败，已改用系统安装器", "Silent install failed; switched to the system installer", "靜默安裝失敗，已改用系統安裝器", "靜默安裝失敗，已改用系統安裝器", "サイレントインストールに失敗したため、システムのインストーラーに切り替えました", th = "ติดตั้งแบบเงียบไม่สำเร็จ เปลี่ยนไปใช้ตัวติดตั้งของระบบแล้ว")
    val apkMissingReDownload = L("安装包不存在，请重新下载", "The APK file is missing; please download again", "安裝包不存在，請重新下載", "安裝包不存在，請重新下載", "インストールパッケージが見つかりません。再度ダウンロードしてください", th = "ไม่พบไฟล์ APK โปรดดาวน์โหลดใหม่อีกครั้ง")
    val installFailedN = L("安装失败：%s", "Install failed: %s", "安裝失敗：%s", "安裝失敗：%s", "インストールに失敗しました：%s", th = "ติดตั้งไม่สำเร็จ: %s")

    // ---- Shizuku（ShizukuManager）----

    val shizukuUnavailable = L("Shizuku 不可用或未授权", "Shizuku is unavailable or not authorized", "Shizuku 不可用或未授權", "Shizuku 不可用或未授權", "Shizuku が利用できない、または許可されていません", th = "Shizuku ไม่พร้อมใช้งานหรือยังไม่ได้รับอนุญาต")
    val execError = L("执行异常", "Execution error", "執行異常", "執行異常", "実行エラー", th = "เกิดข้อผิดพลาดในการดำเนินการ")
    val apkNotFoundN = L("APK 不存在：%s", "APK not found: %s", "APK 不存在：%s", "APK 不存在：%s", "APK が見つかりません: %s", th = "ไม่พบไฟล์ APK: %s")
    val silentInstallSuccess = L("静默安装成功", "Silent install succeeded", "靜默安裝成功", "靜默安裝成功", "サイレントインストールに成功しました", th = "ติดตั้งแบบเงียบสำเร็จ")

    // ---- 崩溃 / 轨迹日志（CrashLogHelper）----

    val recordingHeader = L("=== Nexio课程表 功能录制 ===", "=== Nexio Schedule feature recording ===", "=== Nexio課程表 功能錄製 ===", "=== Nexio課程表 功能錄製 ===", "=== Nexio時間割 機能録画 ===", th = "=== บันทึกการทำงาน ตารางเรียน Nexio ===")
    val otherCrashesHeader = L("=== 其它崩溃记录 ===", "=== Other crash records ===", "=== 其它崩潰記錄 ===", "=== 其它崩潰記錄 ===", "=== その他のクラッシュ記録 ===", th = "=== บันทึกข้อผิดพลาดร้ายแรงอื่นๆ ===")
    val noneEntry = L("(无)", "(none)", "(無)", "(無)", "(なし)", th = "(ไม่มี)")
    val recordingLogSubject = L("Nexio课程表功能录制日志", "Nexio Schedule feature recording log", "Nexio課程表功能錄製日誌", "Nexio課程表功能錄製日誌", "Nexio時間割 機能録画ログ", th = "บันทึกการทำงาน ตารางเรียน Nexio")
    val fullContentInAttachment = L("…(完整内容见附件)", "… (full content in the attachment)", "…(完整內容見附件)", "…(完整內容見附件)", "…（全文は添付ファイルをご覧ください）", th = "… (ดูเนื้อหาทั้งหมดได้ในไฟล์แนบ)")
    val shareRecordingChooser = L("分享录制日志", "Share Recording Log", "分享錄製日誌", "分享錄製日誌", "録画ログを共有", th = "แชร์บันทึกการทำงาน")
    val crashTraceLogSubject = L("Nexio课程表崩溃/轨迹日志", "Nexio Schedule crash/trace log", "Nexio課程表崩潰/軌跡日誌", "Nexio課程表崩潰/軌跡日誌", "Nexio時間割のクラッシュ／トレースログ", th = "บันทึกข้อผิดพลาด/การติดตาม ตารางเรียน Nexio")
    val exportCrashLogChooser = L("导出崩溃日志", "Export Crash Log", "匯出崩潰日誌", "導出崩潰日誌", "クラッシュログを書き出す", th = "ส่งออกบันทึกข้อผิดพลาด")
    val exportHeader = L("=== Nexio课程表 崩溃/轨迹日志导出 ===", "=== Nexio Schedule crash/trace log export ===", "=== Nexio課程表 崩潰/軌跡日誌匯出 ===", "=== Nexio課程表 崩潰/軌跡日誌導出 ===", "=== Nexio時間割 クラッシュ／トレースログのエクスポート ===", th = "=== ส่งออกบันทึกข้อผิดพลาด/การติดตาม ตารางเรียน Nexio ===")
    val localSessionHeader = L("=== 本机会话 ===", "=== Local session ===", "=== 本機會話 ===", "=== 本機會話 ===", "=== ローカルセッション ===", th = "=== เซสชันในเครื่อง ===")
    val traceWindowHeaderN = L("=== 功能轨迹（最近 %d 分钟） ===", "=== Feature trace (last %d min) ===", "=== 功能軌跡（最近 %d 分鐘） ===", "=== 功能軌跡（最近 %d 分鐘） ===", "=== 機能トレース（直近 %d 分） ===", th = "=== ร่องรอยการทำงาน (%d นาทีล่าสุด) ===")
    val logcatHeader = L("=== Logcat（release 可能受 ROM 限制） ===", "=== Logcat (may be restricted by the ROM on release builds) ===", "=== Logcat（release 可能受 ROM 限制） ===", "=== Logcat（release 可能受 ROM 限制） ===", "=== Logcat（リリース版では ROM により制限される場合があります） ===", th = "=== Logcat (อาจถูกจำกัดโดย ROM ในรุ่น release) ===")
    val noTraceInWindowN = L("(最近 %d 分钟无功能轨迹)", "(no feature trace in the last %d min)", "(最近 %d 分鐘無功能軌跡)", "(最近 %d 分鐘無功能軌跡)", "（直近 %d 分間に機能の痕跡なし）", th = "(ไม่มีร่องรอยการทำงานในช่วง %d นาทีล่าสุด)")
    val capturedCrashesHeaderN = L("=== 已捕获崩溃 (%d) ===", "=== Captured crashes (%d) ===", "=== 已捕獲崩潰 (%d) ===", "=== 已捕獲崩潰 (%d) ===", "=== 捕捉したクラッシュ (%d) ===", th = "=== ข้อผิดพลาดร้ายแรงที่จับได้ (%d) ===")
    val noCrashRecords = L("(尚无 Java/Kotlin 崩溃记录。若为原生崩溃，请附上 logcat / 功能轨迹。)", "(no Java/Kotlin crash records yet. For native crashes, attach logcat / feature trace.)", "(尚無 Java/Kotlin 崩潰記錄。若為原生崩潰，請附上 logcat / 功能軌跡。)", "(尚無 Java/Kotlin 崩潰記錄。若為原生崩潰，請附上 logcat / 功能軌跡。)", "(Java/Kotlin のクラッシュ記録はまだありません。ネイティブクラッシュの場合は logcat / フィーチャートレースを添付してください。)", th = "(ยังไม่มีบันทึกข้อผิดพลาดของ Java/Kotlin หากเป็นข้อผิดพลาดระดับ Native โปรดแนบ logcat / ร่องรอยการทำงาน)")
    val moreCrashesN = L("…另有 %d 条未展开", "…%d more not shown", "…另有 %d 條未展開", "…另有 %d 條未展開", "…他 %d 件は折りたたみ中", th = "…ยังมีอีก %d รายการที่ไม่ได้แสดง")
    val crashReportHeader = L("=== Nexio课程表 崩溃报告 ===", "=== Nexio Schedule crash report ===", "=== Nexio課程表 崩潰報告 ===", "=== Nexio課程表 崩潰報告 ===", "=== Nexio時間割 クラッシュレポート ===", th = "=== รายงานข้อผิดพลาดร้ายแรง ตารางเรียน Nexio ===")

    // ---- Web 教务导入（AndroidWebHost / AndroidBridge / WebCompatDelegate / WebViewRequestInterceptor / WebForwardHosts）----

    val logParseSelectionFailedN = L("解析单选列表失败：%s", "Failed to parse the selection list: %s", "解析單選列表失敗：%s", "解析單選列表失敗：%s", "選択リストの解析に失敗しました: %s", th = "แยกวิเคราะห์รายการตัวเลือกไม่สำเร็จ: %s")
    val selectionDataError = L("选项数据错误", "Invalid option data", "選項資料錯誤", "選項數據錯誤", "選択肢のデータが不正です", th = "ข้อมูลตัวเลือกไม่ถูกต้อง")
    val selectionJsonInvalidN = L("选项列表 JSON 无效：%s", "Invalid option list JSON: %s", "選項列表 JSON 無效：%s", "選項列表 JSON 無效：%s", "選択肢リストの JSON が無効です：%s", th = "JSON รายการตัวเลือกไม่ถูกต้อง: %s")
    val logReceivedCoursesN = L("接收到课程数据，大小：%d KB", "Received course data, size: %d KB", "接收到課程資料，大小：%d KB", "接收到課程數據，大小：%d KB", "授業データを受信しました。サイズ：%d KB", th = "ได้รับข้อมูลรายวิชาแล้ว ขนาด: %d KB")
    val courseImportSuccess = L("课程导入成功", "Courses imported", "課程匯入成功", "課程導入成功", "授業の読み込みに成功しました", th = "นำเข้ารายวิชาสำเร็จ")
    val configImportSuccess = L("课表配置导入成功", "Schedule config imported", "課表配置匯入成功", "課表配置導入成功", "時間割設定のインポートに成功しました", th = "นำเข้าการตั้งค่าตารางเรียนสำเร็จ")
    val timeSlotsImportSuccess = L("时间段导入成功", "Time slots imported", "時間段匯入成功", "時間段導入成功", "時間帯をインポートしました", th = "นำเข้าช่วงเวลาเรียนสำเร็จ")
    val comboImportSuccess = L("组合作息导入成功", "Combo routine imported", "組合作息匯入成功", "組合作息導入成功", "組合せ日課の読み込みに成功しました", th = "นำเข้าตารางเวลาแบบผสมสำเร็จ")
    val logMethodRejectedN = L("%s 被拒绝：%s", "%s rejected: %s", "%s 被拒絕：%s", "%s 被拒絕：%s", "%s が拒否されました：%s", th = "%s ถูกปฏิเสธ: %s")
    val logMethodExceptionN = L("%s 处理异常", "%s failed with an exception", "%s 處理異常", "%s 處理異常", "%s の処理で例外が発生", th = "%s ดำเนินการผิดพลาด")
    val reloadSiteDifferently = L("正在换一种方式重新加载该站点…", "Reloading this site a different way…", "正在換一種方式重新載入該站點…", "正在換一種方式重新加載該站點…", "別の方法でサイトを再読み込み中…", th = "กำลังโหลดเว็บไซต์นี้ใหม่ด้วยวิธีอื่น…")
    val logSslProceedN = L("SSL 错误已放行：%s primaryError=%s", "SSL error proceeded: %s primaryError=%s", "SSL 錯誤已放行：%s primaryError=%s", "SSL 錯誤已放行：%s primaryError=%s", "SSL エラーを許可しました：%s primaryError=%s", th = "ดำเนินการต่อแม้เกิดข้อผิดพลาด SSL: %s primaryError=%s")
    val loadFailedN = L("加载失败：%s", "Load failed: %s", "載入失敗：%s", "加載失敗：%s", "読み込みに失敗：%s", th = "โหลดไม่สำเร็จ: %s")
    val logSubresourceFailedN = L("子资源加载失败[%d]: %s —— %s", "Subresource load failed [%d]: %s — %s", "子資源載入失敗[%d]: %s —— %s", "子資源加載失敗[%d]: %s —— %s", "サブリソースの読み込みに失敗[%d]: %s —— %s", th = "โหลดทรัพยากรย่อยไม่สำเร็จ [%d]: %s — %s")
    val logNoDocStart = L("WebView 不支持 document-start 脚本，回退到 onPageFinished 注入", "WebView does not support document-start scripts; falling back to onPageFinished injection", "WebView 不支援 document-start 指令碼，回退到 onPageFinished 注入", "WebView 不支持 document-start 腳本，回退到 onPageFinished 注入", "WebView は document-start スクリプトに対応していないため、onPageFinished 注入にフォールバックします", th = "WebView ไม่รองรับสคริปต์ document-start กำลังสลับไปฉีดสคริปต์ที่ onPageFinished แทน")
    val logViewportInjectFailed = L("document-start 视口注入失败，回退到 onPageFinished 注入", "document-start viewport injection failed; falling back to onPageFinished injection", "document-start 視口注入失敗，回退到 onPageFinished 注入", "document-start 視口注入失敗，回退到 onPageFinished 注入", "document-start でのビューポート注入に失敗、onPageFinished 注入にフォールバックしました", th = "ฉีด viewport ที่ document-start ไม่สำเร็จ กำลังสลับไปที่ onPageFinished แทน")
    val logForwardN = L("转发 %s dest=%s %s", "Forward %s dest=%s %s", "轉發 %s dest=%s %s", "轉發 %s dest=%s %s", "転送 %s dest=%s %s", th = "ส่งต่อ %s dest=%s %s")
    val logForwardResultN = L("转发结果 %s %s %sB %s", "Forward result %s %s %sB %s", "轉發結果 %s %s %sB %s", "轉發結果 %s %s %sB %s", "転送結果 %s %s %sB %s", th = "ผลลัพธ์การส่งต่อ %s %s %sB %s")
    val logForwardEnabledN = L("已对该站点启用请求转发（剥离 X-Requested-With）：%s", "Request forwarding enabled for this site (strips X-Requested-With): %s", "已對該站點啟用請求轉發（剝離 X-Requested-With）：%s", "已對該站點啓用請求轉發（剝離 X-Requested-With）：%s", "このサイトでリクエスト転送（X-Requested-With を除去）を有効にしました: %s", th = "เปิดใช้การส่งต่อคำขอสำหรับเว็บไซต์นี้แล้ว (ตัด X-Requested-With ออก): %s")

    // ---- 文件导入导出 / 备份 SAF 通道（AndroidScheduleFileController / AndroidBackupFileController）----

    val cannotReadSelectedFile = L("无法读取所选文件", "Cannot read the selected file", "無法讀取所選檔案", "無法讀取所選檔案", "選択したファイルを読み込めません", th = "ไม่สามารถอ่านไฟล์ที่เลือกได้")
    val cannotOpenFilePicker = L("无法唤起文件选择器", "Cannot open the file picker", "無法喚起檔案選擇器", "無法喚起檔案選擇器", "ファイル選択画面を開けません", th = "ไม่สามารถเปิดหน้าต่างเลือกไฟล์ได้")
    val cannotWriteSelectedLocation = L("无法写入所选位置", "Cannot write to the selected location", "無法寫入所選位置", "無法寫入所選位置", "選択した場所に書き込めません", th = "ไม่สามารถเขียนลงในตำแหน่งที่เลือกได้")
    val exportSuccess = L("导出成功", "Export successful", "匯出成功", "導出成功", "エクスポートしました", th = "ส่งออกสำเร็จ")
    val exportFailedN = L("导出失败：%s", "Export failed: %s", "匯出失敗：%s", "導出失敗：%s", "書き出しに失敗しました: %s", th = "ส่งออกไม่สำเร็จ: %s")
    val backupDirNotWritableN = L("备份目录不可写：%s", "Backup directory is not writable: %s", "備份目錄不可寫：%s", "備份目錄不可寫：%s", "バックアップディレクトリに書き込めません：%s", th = "โฟลเดอร์สำรองข้อมูลไม่สามารถเขียนได้: %s")
    val unknownTime = L("未知时间", "Unknown time", "未知時間", "未知時間", "時刻不明", th = "ไม่ทราบเวลา")
    val backupOverSizeLimit = L("备份文件超过8 MB限制", "Backup file exceeds the 8 MB limit", "備份檔案超過8 MB限制", "備份檔案超過8 MB限制", "バックアップファイルが 8 MB の制限を超えています", th = "ไฟล์สำรองข้อมูลมีขนาดเกิน 8 MB")

    // ---- 小组件状态（TodayCoursesProvider）----

    val holidayNoCourses = L("假期中，暂无课程", "On break, no classes", "假期中，暫無課程", "假期中，暫無課程", "休暇中、授業はありません", th = "อยู่ในช่วงปิดเทอม ไม่มีเรียน")
    val semesterNotStartedYet = L("学期暂未开始", "Semester not started yet", "學期暫未開始", "學期暫未開始", "学期はまだ始まっていません", th = "ยังไม่เปิดภาคเรียน")
    val noCoursesTomorrow = L("明日无课", "No classes tomorrow", "明日無課", "明日無課", "明日は授業なし", th = "พรุ่งนี้ไม่มีเรียน")
    val noCoursesToday = L("今日无课", "No classes today", "今日無課", "今日無課", "本日授業なし", th = "วันนี้ไม่มีเรียน")
    val todayCoursesFinished = L("今日课程已上完", "Today's classes are over", "今日課程已上完", "今日課程已上完", "今日の授業はすべて終了", th = "วันนี้เลิกเรียนแล้ว")
    val minutesToEndN = L("%d分钟结束", "Ends in %d min", "%d分鐘結束", "%d分鐘結束", "あと%d分で終了", th = "อีก %d นาทีเลิก")

    // ---- 主页 / 设置注入层（MainActivity / AndroidSettingsScreen / AppRouteContent）----

    val noImageSelected = L("未选择图片", "No image selected", "未選擇圖片", "未選擇圖片", "画像が選択されていません", th = "ไม่ได้เลือกรูปภาพ")
    val processingWallpaperWait = L("正在处理壁纸，请稍候", "Processing wallpaper, please wait", "正在處理桌布，請稍候", "正在處理壁紙，請稍候", "壁紙を処理中です。しばらくお待ちください", th = "กำลังประมวลผลภาพพื้นหลัง โปรดรอสักครู่")
    val processingWallpaper = L("正在处理壁纸…", "Processing wallpaper…", "正在處理桌布…", "正在處理壁紙…", "壁紙を処理中…", th = "กำลังประมวลผลภาพพื้นหลัง…")
    val wallpaperDecodeFailed = L("壁纸解码失败，请换一张图片", "Failed to decode the wallpaper; try another image", "桌布解碼失敗，請換一張圖片", "壁紙解碼失敗，請換一張圖片", "壁紙のデコードに失敗しました。別の画像を選んでください", th = "ถอดรหัสภาพพื้นหลังไม่สำเร็จ โปรดลองใช้รูปภาพอื่น")
    val aiImportClipLabel = L("课表导入提示词", "Schedule import prompt", "課表匯入提示詞", "課表導入提示詞", "時間割インポート用プロンプト", th = "ข้อความคำสั่งนำเข้าตารางเรียน")
    val islandTestSent = L("已发送超级岛测试通知", "Super Island test notification sent", "已傳送超級島測試通知", "已發送超級島測試通知", "スーパーアイランドのテスト通知を送信しました", th = "ส่งการแจ้งเตือนทดสอบ Super Island แล้ว")
    val liveActivityTestSent = L("已发送实时活动测试通知", "Live Activity test notification sent", "已傳送即時活動測試通知", "已發送實時活動測試通知", "ライブアクティビティのテスト通知を送信しました", th = "ส่งการแจ้งเตือนทดสอบ Live Activity แล้ว")
}
