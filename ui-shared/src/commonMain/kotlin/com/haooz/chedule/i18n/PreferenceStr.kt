package com.haooz.chedule.i18n

/** 偏好设置页面文案 */
object PreferenceStr {

    // 定位摘要（天气数据源 summary）
    val currentLocationS = L("当前定位：%s", "Current location: %s", "當前定位：%s", "當前定位：%s", "現在地：%s", th = "ตำแหน่งปัจจุบัน: %s")
    val currentLocationNone = L("当前定位：未获取", "Current location: not acquired", "當前定位：未獲取", "當前定位：未獲取", "現在の位置情報：未取得", th = "ตำแหน่งปัจจุบัน: ยังไม่ได้รับข้อมูล")
    val lastLocationS = L("上次定位：%s", "Last location: %s", "上次定位：%s", "上次定位：%s", "前回の位置情報：%s", th = "ตำแหน่งล่าสุด: %s")
    val weatherNeedsLocation =
        L("未获取定位，开启定位权限后显示天气", "Location unavailable. Enable location permission to show weather", "未獲取定位，開啟定位權限後顯示天氣", "未獲取定位，開啟定位權限後顯示天氣", "位置情報を取得できません。位置情報権限を有効にすると天気が表示されます", th = "ไม่สามารถรับตำแหน่งได้ โปรดเปิดสิทธิ์ตำแหน่งเพื่อแสดงสภาพอากาศ")

    // 外观
    val lightMode = L("浅色模式", "Light Mode", "淺色模式", "淺色模式", "ライトモード", th = "โหมดสว่าง")
    val darkMode = L("深色模式", "Dark Mode", "深色模式", "深色模式", "ダークモード", th = "โหมดมืด")
    val autoDarkMode = L("自动切换深色模式", "Auto Dark Mode", "自動切換深色模式", "自動切換深色模式", "ダークモードを自動切り替え", th = "โหมดมืดอัตโนมัติ")
    val monetColor = L("莫奈取色", "Monet Colors", "莫奈取色", "莫奈取色", "モネカラー", th = "สีตามธีม Monet")
    val monetColorSummary = L("跟随系统壁纸对应用进行配色", "Color the app based on the system wallpaper", "跟隨系統桌布對應用進行配色", "跟隨系統壁紙對應用進行配色", "システムの壁紙に合わせてアプリの配色を変更します", th = "ปรับสีของแอปตามวอลเปเปอร์ระบบ")
    val monetColorUnavailable = L("需要 Android 12 及以上版本", "Requires Android 12 or later", "需要 Android 12 及以上版本", "需要 Android 12 及以上版本", "Android 12 以降が必要です", th = "ต้องใช้ Android 12 ขึ้นไป")
    val appMaterialEffect = L("应用材质效果", "App Material Effects", "應用材質效果", "應用材質效果", "アプリのマテリアル効果", th = "เอฟเฟกต์พื้นผิวแอป")
    val materialLockedSummary =
        L("当前系统版本不支持其他效果", "Other effects are not supported on this system version", "當前系統版本不支援其他效果", "當前系統版本不支持其他效果", "この OS バージョンでは他の効果はサポートされていません", th = "ระบบเวอร์ชันนี้ไม่รองรับเอฟเฟกต์อื่น")
    // 只有清透磨砂可用（Android 12 / 12L：有 RenderEffect 模糊，没有 AGSL 着色）
    val materialFrostedOnlySummary =
        L("当前系统版本仅支持清透磨砂", "Only Frosted Glass is supported on this system version", "當前系統版本僅支援清透磨砂", "當前系統版本僅支持清透磨砂", "この OS バージョンではクリアなフロストのみ利用できます", th = "ระบบเวอร์ชันนี้รองรับเฉพาะกระจกฝ้าใสเท่านั้น")
    // 玻璃两档（柔光 / 液态）共用的二级菜单标题
    val glassTexture = L("玻璃质感", "Glass", "玻璃質感", "玻璃質感", "ガラス", th = "กระจก")
    // 顶栏渐进模糊的两种实现：默认样式走 AGSL 逐像素渐变，COUI 样式走两遍可变半径高斯
    val progressiveBlurStyle = L("渐进模糊样式", "Progressive Blur Style", "漸進模糊樣式", "漸進模糊樣式", "段階的ぼかしスタイル", th = "รูปแบบการเบลอแบบไล่ระดับ")
    val progressiveBlurStyleDefault = L("默认样式", "Default", "預設樣式", "預設樣式", "デフォルトのスタイル", th = "ค่าเริ่มต้น")
    val progressiveBlurStyleCoui = L("COUI 样式", "COUI Style", "COUI 樣式", "COUI 樣式", "COUI スタイル", th = "สไตล์ COUI")
    val progressiveBlurStyleDisabled = L("无材质档下不可用", "Unavailable with No Material", "無材質模式下不可用", "無材質模式下不可用", "マテリアル効果がオフの場合は使用できません", th = "ไม่สามารถใช้ได้เมื่อเลือกไม่มีพื้นผิว")
    val superIslandGlow = L("小米超级岛光效", "Xiaomi Super Island Glow", "小米超級島光效", "小米超級島光效", "Xiaomi スーパーアイランドの光効果", th = "เอฟเฟกต์แสง Xiaomi Super Island")
    val superIslandGlowSummary =
        L("在小米超级岛展开态显示流动光效", "Show a flowing glow when Xiaomi Super Island is expanded", "在小米超級島展開態顯示流動光效", "在小米超級島展開態顯示流動光效", "Xiaomi スーパーアイランド展開時に流れる光効果を表示", th = "แสดงเอฟเฟกต์แสงไหลเมื่อขยาย Xiaomi Super Island")

    // 应用设置
    val appSettings = L("应用设置", "App Settings", "應用設定", "應用設定", "アプリ設定", th = "ตั้งค่าแอป")
    val schedule = L("课程表", "Schedule", "課程表", "課程表", "時間割", th = "ตารางเรียน")
    val mainUiStyle = L("主界面风格", "Main UI Style", "主介面風格", "主介面風格", "メイン画面スタイル", th = "รูปแบบหน้าหลัก")
    val mainUiStyleSummary =
        L("沉浸模式隐藏底部导航", "Immersive hides the bottom bar", "沉浸模式隱藏底部導覽，設定入口移到右上角選單", "沉浸模式隱藏底部導航", "イマーシブは下部ナビを隠し", th = "โหมดเต็มจอจะซ่อนแถบด้านล่าง")
    val mainUiStyleDefault = L("默认模式", "Default", "預設模式", "預設模式", "デフォルト", th = "ค่าเริ่มต้น")
    val mainUiStyleImmersive = L("沉浸模式", "Immersive", "沉浸模式", "沉浸模式", "イマーシブ", th = "เต็มจอ")
    val defaultHomepage = L("默认首页", "Default Homepage", "預設首頁", "預設首頁", "デフォルトのホームページ", th = "หน้าแรกเริ่มต้น")
    val defaultHomepageSummary =
        L("首次启动时默认显示的页面", "The page shown by default on first launch", "首次啟動時預設顯示的頁面", "首次啟動時預設顯示的頁面", "初回起動時にデフォルトで表示されるページ", th = "หน้าที่จะแสดงเป็นค่าเริ่มต้นเมื่อเปิดแอปครั้งแรก")
    val predictiveBack = L("预测性返回动画", "Predictive Back Animation", "預測性返回動畫", "預測性返回動畫", "予測型戻るアニメーション", th = "แอนิเมชันย้อนกลับแบบคาดการณ์")
    val predictiveBackSummary =
        L("返回进度实时跟随手指的动画", "The animation that follows your finger during the back gesture", "返回進度即時跟隨手指的動畫", "返回進度實時跟隨手指的動畫", "戻る進捗が指にリアルタイムで追従するアニメーション", th = "แอนิเมชันที่เคลื่อนไหวตามนิ้วของคุณขณะปัดย้อนกลับ")
    val hapticFeedback = L("应用触感反馈", "Haptic Feedback", "應用觸感反饋", "應用觸感反饋", "触覚フィードバック", th = "การตอบสนองแบบสั่น")
    val hapticFeedbackSummary =
        L("点击、滑动、底栏切换等操作的震动反馈", "Vibration feedback for taps, swipes, and bottom bar switching", "點選、滑動、底欄切換等操作的震動反饋", "點擊、滑動、底欄切換等操作的震動反饋", "タップ・スワイプ・下部バーの切り替えなどの操作に対する振動フィードバック", th = "สั่นตอบสนองเมื่อแตะ ปัด หรือสลับแถบด้านล่าง")
    val hideFromRecents = L("隐藏后台", "Hide from Recents", "隱藏後臺", "隱藏後台", "最近のアプリ一覧に表示しない", th = "ซ่อนจากแอปล่าสุด")
    val hideFromRecentsSummary =
        L("返回桌面时，隐藏应用的最近任务卡片", "Hide the app's recent tasks card when returning to the home screen", "返回桌面時，隱藏應用的最近任務卡片", "返回桌面時，隱藏應用的最近任務卡片", "ホーム画面に戻るとき、アプリの最近使用タスクカードを非表示にします", th = "ซ่อนการ์ดแอปจากรายการงานล่าสุดเมื่อกลับไปหน้าหลัก")
    val showWeather = L("显示天气", "Show Weather", "顯示天氣", "顯示天氣", "天気を表示", th = "แสดงสภาพอากาศ")
    val showWeatherSummary =
        L("今日页与课表顶栏的天气显示", "Weather display on the Today page and the timetable top bar", "今日頁與課表頂欄的天氣顯示", "今日頁與課表頂欄的天氣顯示", "今日ページと時間割の上部バーでの天気表示", th = "แสดงสภาพอากาศในหน้าวันนี้และแถบด้านบนของตารางเรียน")

    // 数据源
    val dataSources = L("数据源", "Data Sources", "資料來源", "數據源", "データソース", th = "แหล่งข้อมูล")
    val eduRepoSource = L("教务数据仓库源", "Academic Data Repo Source", "教務資料倉庫源", "教務數據倉庫源", "学務データリポジトリのソース", th = "แหล่งคลังข้อมูลทะเบียนการศึกษา")
    val eduRepoSourceSummary =
        L("更新教务系统数据源的仓库", "Repository for updating the academic system data source", "更新教務系統資料來源的倉庫", "更新教務系統數據源的倉庫", "学務システムのデータソースを更新するリポジトリ", th = "คลังข้อมูลสำหรับอัปเดตแหล่งข้อมูลระบบทะเบียนการศึกษา")
    val weatherDataSource = L("天气数据源", "Weather Data Source", "天氣資料來源", "天氣數據源", "天気データソース", th = "แหล่งข้อมูลสภาพอากาศ")
    val stateCouncil = L("国务院", "State Council", "國務院", "國務院", "国務院", th = "คณะรัฐมนตรี (จีน)")
    val holidayDataSource = L("节假日数据源", "Holiday Data Source", "節假日資料來源", "節假日數據源", "休日データソース", th = "แหล่งข้อมูลวันหยุด")
    val holidayDataSourceSummary =
        L("假期与调休安排的获取来源", "Source for holiday and adjusted workday arrangements", "假期與調休安排的獲取來源", "假期與調休安排的獲取來源", "休日・振替出勤日の情報取得元", th = "แหล่งที่มาสำหรับข้อมูลวันหยุดและวันชดเชย")
}
