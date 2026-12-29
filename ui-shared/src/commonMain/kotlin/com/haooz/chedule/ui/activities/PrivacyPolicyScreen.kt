/** 应用内隐私政策全文页（内容与官网 https://nexioschedule.icu/privacy.html 保持一致） */
package com.haooz.chedule.ui.activities

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.haooz.chedule.i18n.L
import com.haooz.chedule.i18n.L10n
import com.haooz.chedule.ui.components.pageTopExtra
import com.haooz.chedule.ui.components.text.miuix.Text as Text
import com.haooz.chedule.ui.utils.screenWidthDp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.haooz.chedule.ui.components.HardwareCard as Card
import com.haooz.nexioui.scaffold.Scaffold
import com.haooz.nexioui.topappbar.CollapsibleTopAppBarDefaults
import com.haooz.nexioui.topappbar.SharedScrollBehavior
import com.haooz.nexioui.topappbar.collapsibleTopInset
import com.haooz.nexioui.divider.HorizontalDivider
import com.haooz.nexioui.theme.NexioTheme
import com.haooz.nexioui.scrollhaptic.scrollEndHaptic
import com.haooz.nexioui.scrolledge.scrollEdge

// 权限表第三列的「必需 / 可选」标签：数据与 PolicyTable 的着色判断复用同一实例
private val TAG_REQUIRED = L("必需", "Required", "必需", "必需", "必須", th = "จำเป็น")
private val TAG_OPTIONAL = L("可选", "Optional", "可選", "可選", "任意", th = "ไม่บังคับ")

private val POLICY_SECTIONS: List<PolicySection> = listOf(
    PolicySection(
        title = L("一、引言与适用范围", "1. Introduction and Scope of Application", "一、引言與適用範圍", "一、引言與適用範圍", "1. はじめに・適用範囲", th = "1. บทนำและขอบเขตการบังคับใช้"),
        blocks = listOf(
            PolicyBlock.Para(
                L("感谢您使用 Nexio Schedule（以下简称「本应用」）。我们深知个人信息对您的重要性，并遵循合法、正当、必要和诚信原则处理与保护您的信息。", "Thank you for using Nexio Schedule (hereinafter referred to as “the App”). We respect your privacy and handle information strictly under principles of transparency, data minimization, necessity, and user control.", "感謝您使用 Nexio Schedule（以下簡稱「本應用」）。我們深知個人資訊對您的重要性，並遵循合法、正當、必要和誠信原則處理與保護您的資訊。", "感謝您使用 Nexio Schedule（以下簡稱「本應用」）。我們深知個人資訊對您的重要性，並遵循合法、正當、必要和誠信原則處理與保護您的資訊。", "Nexio Schedule（以下「本アプリ」）をご利用いただきありがとうございます。個人情報の重要性を十分に認識し、透明性・最小限・必要性およびユーザー管理の原則に従って情報を取り扱います。", th = "ขอขอบคุณที่ใช้งาน Nexio Schedule (ต่อไปนี้เรียกว่า \"แอปพลิเคชัน\") เราให้ความสำคัญต่อความเป็นส่วนตัวและข้อมูลส่วนบุคคลของท่าน โดยยึดหลักความโปร่งใส ความจำเป็น การเก็บข้อมูลเท่าที่จำเป็น และความสุจริตในการจัดการข้อมูล")
            ),
            PolicyBlock.Para(
                L("本政策适用于您在 Android 设备上下载、安装及使用本应用（泰国及全球版，开源仓库：github.com/BallTH24/NexioSchedule）的全部场景，用以说明本应用如何处理本地数据与网络请求。", "This policy applies to all scenarios in which you download, install, and use the App (Thai & Global Edition, repository: github.com/BallTH24/NexioSchedule) on Android devices. It explains how local data is kept on your device and when external network requests are made.", "本政策適用於您在 Android 裝置上下載、安裝及使用本應用（泰國及全球版，開源倉庫：github.com/BallTH24/NexioSchedule）的全部場景，用以說明本應用如何處理本地資料與網路請求。", "本政策適用於您在 Android 設備上下載、安裝及使用本應用（泰國及全球版，開源倉庫：github.com/BallTH24/NexioSchedule）的全部場景，用以說明本應用如何處理本地數據與網絡請求。", "本ポリシーは、Android 端末での本アプリ（タイ・グローバル版、リポジトリ：github.com/BallTH24/NexioSchedule）のダウンロード・インストール・利用におけるすべての場面に適用され、ローカルデータと外部通信の取り扱いを説明します。", th = "นโยบายฉบับนี้ใช้บังคับกับการดาวน์โหลด ติดตั้ง และใช้งานแอปพลิเคชันนี้บนอุปกรณ์ Android (เวอร์ชันไทยและสากล คลังโค้ด: github.com/BallTH24/NexioSchedule) เพื่อชี้แจงการจัดเก็บข้อมูลในเครื่อง รวมถึงคำขอเครือข่ายภายนอกและสิทธิ์ของท่านต่อข้อมูลดังกล่าว")
            ),
            PolicyBlock.Note(
                L("特别说明：本应用是本地优先的课程表工具。您的课程表、节次时间、外观设置等核心数据默认仅保存在设备本地；本应用没有账号体系，不要求注册或登录，也不会收集可单独识别您个人身份的信息（如姓名、手机号、身份证号）。", "Special note: the App is a local-first timetable tool. By default, your core data — such as your timetable, class-period times, and appearance settings — is saved only on your device. The App has no account system, requires no registration or login, and does not collect any information that can identify your personal identity on its own (such as your name, phone number, or ID card number).", "特別說明：本應用是本地優先的課程表工具。您的課程表、節次時間、外觀設定等核心資料預設僅儲存在裝置本地；本應用沒有賬號體系，不要求註冊或登入，也不會收集可單獨識別您個人身份的資訊（如姓名、手機號、身份證號）。", "特別說明：本應用是本地優先的課程表工具。您的課程表、節次時間、外觀設定等核心數據預設僅保存在設備本地；本應用沒有賬號體系，不要求註冊或登錄，也不會收集可單獨識別您個人身份的資訊（如姓名、手機號、身份證號）。", "特別なお知らせ：本アプリはローカルファーストの時間割ツールです。時間割、時限の時刻、外観設定などの主要データは、既定ではデバイス内にのみ保存されます。本アプリにはアカウント制度がなく、登録やログインは不要で、氏名・電話番号・身分証番号など、単独で個人を特定できる情報も収集しません。", th = "หมายเหตุพิเศษ: แอปพลิเคชันนี้เป็นเครื่องมือจัดการตารางเรียนที่เน้นการจัดเก็บข้อมูลบนอุปกรณ์เป็นหลัก ข้อมูลสำคัญของท่าน เช่น ตารางเรียน เวลาเรียนแต่ละคาบ และตั้งค่ารูปแบบการแสดงผล จะถูกบันทึกไว้ในอุปกรณ์ของท่านเท่านั้นโดยค่าเริ่มต้น แอปพลิเคชันนี้ไม่มีระบบบัญชีผู้ใช้ ไม่จำเป็นต้องลงทะเบียนหรือเข้าสู่ระบบ และจะไม่เก็บรวบรวมข้อมูลที่สามารถระบุตัวตนของท่านได้โดยลำพัง (เช่น ชื่อ-นามสกุล หมายเลขโทรศัพท์ หรือเลขบัตรประจำตัวประชาชน)")
            ),
        )
    ),
    PolicySection(
        title = L("二、开发者信息与联系方式", "2. Developer Information and Contact Details", "二、開發者資訊與聯絡方式", "二、開發者資訊與聯繫方式", "2. 開発者情報と連絡先", th = "2. ข้อมูลผู้พัฒนาและช่องทางติดต่อ"),
        blocks = listOf(
            PolicyBlock.Bullets(
                listOf(
                    L("应用名称：Nexio Schedule", "App name: Nexio Schedule", "應用名稱：Nexio Schedule", "應用名稱：Nexio Schedule", "アプリ名：Nexio Schedule", th = "ชื่อแอปพลิเคชัน: Nexio Schedule"),
                    L("应用包名：com.haooz.chedule.th", "App package name: com.haooz.chedule.th", "應用包名：com.haooz.chedule.th", "應用包名：com.haooz.chedule.th", "アプリのパッケージ名：com.haooz.chedule.th", th = "ชื่อแพ็กเกจแอปพลิเคชัน: com.haooz.chedule.th"),
                    L("开发者（泰国及全球版）：Chitsanuphong Thongyingmak (BallTH24)", "Maintainer (Thai & Global Edition): Chitsanuphong Thongyingmak (BallTH24)", "開發者（泰國及全球版）：Chitsanuphong Thongyingmak (BallTH24)", "開發者（泰國及全球版）：Chitsanuphong Thongyingmak (BallTH24)", "メンテナー（タイ・グローバル版）：Chitsanuphong Thongyingmak (BallTH24)", th = "ผู้พัฒนา (เวอร์ชันไทยและสากล): Chitsanuphong Thongyingmak (BallTH24)"),
                    L("原作者：HaoZai000 (Core App) / Alittlejelly (Watch App)", "Original authors: HaoZai000 (Core App) / Alittlejelly (Watch App)", "原作者：HaoZai000 (Core App) / Alittlejelly (Watch App)", "原作者：HaoZai000 (Core App) / Alittlejelly (Watch App)", "原作者：HaoZai000 (Core App) / Alittlejelly (Watch App)", th = "ผู้พัฒนาต้นฉบับ: HaoZai000 (Core App) / Alittlejelly (Watch App)"),
                    L("开源仓库：github.com/BallTH24/NexioSchedule", "Repository & Issue Tracker: github.com/BallTH24/NexioSchedule", "開源倉庫：github.com/BallTH24/NexioSchedule", "開源倉庫：github.com/BallTH24/NexioSchedule", "リポジトリ：github.com/BallTH24/NexioSchedule", th = "คลังโค้ดและช่องทางติดต่อ: github.com/BallTH24/NexioSchedule"),
                )
            ),
            PolicyBlock.Para(
                L("如您对本政策或个人信息处理有任何疑问、意见或反馈，可通过上述 GitHub 仓库 Issues 与我们联系，我们将在收到后及时处理并回复。", "If you have any questions, comments, or concerns about this policy or data handling, please open an issue on the GitHub repository above. We will review and respond promptly.", "如您對本政策或個人資訊處理有任何疑問、意見或回饋，可透過上述 GitHub 倉庫 Issues 與我們聯絡，我們將在收到後及時處理並回覆。", "如您對本政策或個人資訊處理有任何疑問、意見或反饋，可通過上述 GitHub 倉庫 Issues 與我們聯繫，我們將在收到後及時處理並回復。", "本ポリシーまたは情報の取り扱いについてご質問・ご意見がある場合は、上記の GitHub リポジトリの Issues よりご連絡ください。確認次第、速やかに対応いたします。", th = "หากท่านมีข้อสงสัย ความคิดเห็น หรือข้อเสนอแนะใดๆ เกี่ยวกับนโยบายฉบับนี้หรือการจัดการข้อมูล สามารถติดต่อเราได้ผ่าน GitHub Issues ของคลังโค้ดข้างต้น เราจะดำเนินการตรวจสอบและตอบกลับโดยเร็ว")
            ),
        )
    ),
    PolicySection(
        title = L("三、我们如何收集和使用信息", "3. How We Collect and Use Information", "三、我們如何收集和使用資訊", "三、我們如何收集和使用資訊", "3. 情報の収集と使用方法", th = "3. วิธีที่เราเก็บรวบรวมและใช้ข้อมูล"),
        blocks = listOf(
            PolicyBlock.Sub(L("1. 本地运行与统计说明", "1. Local-first Operation & Telemetry", "1. 本地執行與統計說明", "1. 本地運行與統計說明", "1. ローカル動作と統計について", th = "1. การทำงานบนเครื่องและข้อมูลสถิติ")),
            PolicyBlock.Para(
                L("本应用（泰国及全球版）以设备本地运行为核心，课表、课程、节次与外观配置全部保存在您的设备本地。如您在系统或网络功能中使用了联网能力（例如天气查询、节假日更新、检查更新或用户自行配置的 WebDAV/AI 服务），仅在相应请求发起时连接目标服务。", "This App (Thai & Global Edition) operates local-first: your timetable, courses, periods, and appearance settings are stored locally on your device. External network requests are made only for features you use or configure, such as Open-Meteo weather queries, holiday updates, GitHub Releases update checks, or your own WebDAV / AI endpoints.", "本應用（泰國及全球版）以裝置本地執行為核心，課表、課程、節次與外觀配置全部儲存在您的裝置本地。如您使用了聯網功能（例如天氣查詢、節假日更新、檢查更新或自行設定的 WebDAV/AI 服務），僅在發起對應請求時連線目標服務。", "本應用（泰國及全球版）以設備本地運行爲核心，課表、課程、節次與外觀配置全部保存在您的設備本地。如您使用了聯網功能（例如天氣查詢、節假日更新、檢查更新或自行配置的 WebDAV/AI 服務），僅在發起對應請求時連接目標服務。", "本アプリ（タイ・グローバル版）はローカルファーストで動作し、時間割・授業・時限・外観設定はすべてお使いの端末内に保存されます。天気照会、祝日更新、GitHub Releases での更新確認、またはご自身で設定した WebDAV / AI サービスなどの通信機能を利用する場合にのみ、対象サービスへ接続します。", th = "แอปพลิเคชันนี้ (เวอร์ชันไทยและสากล) ทำงานโดยยึดการจัดเก็บข้อมูลบนอุปกรณ์เป็นหลัก ตารางเรียน รายวิชา เวลาเรียน และการตั้งค่าความสวยงามทั้งหมดถูกบันทึกไว้ในเครื่องของท่าน การเชื่อมต่อเครือข่ายภายนอกจะเกิดขึ้นเฉพาะเมื่อใช้งานฟีเจอร์ที่ต้องใช้อินเทอร์เน็ต เช่น ดึงสภาพอากาศจาก Open-Meteo อัปเดตวันหยุด ตรวจสอบอัปเดตผ่าน GitHub Releases หรือซิงก์/นำเข้าผ่าน WebDAV และ AI ที่ท่านตั้งค่าเองเท่านั้น")
            ),
            PolicyBlock.Sub(L("2. 位置信息（可选，用于天气）", "2. Location information (optional, for weather)", "2. 位置資訊（可選，用於天氣）", "2. 位置資訊（可選，用於天氣）", "2. 位置情報（任意、天気用）", th = "2. ข้อมูลตำแหน่งที่ตั้ง (ไม่บังคับ ใช้สำหรับสภาพอากาศ)")),
            PolicyBlock.Para(
                L("本应用的「今日」页面提供天气展示。仅当您主动授权定位权限并使用天气功能时，我们才会获取您设备的大致/精确位置坐标，用于向天气服务商查询所在地天气；坐标仅用于该次天气查询，不会上传至开发者服务器用于其他用途。若您拒绝授权，天气卡片会提示需要定位，但不影响课程表等核心功能。您可随时在系统设置中关闭该权限。", "The “Today” page of the App offers a weather display. Only when you proactively grant the location permission and use the weather feature do we obtain your device's approximate/precise location coordinates, and only to query the weather at your location from the weather service provider. The coordinates are used solely for that weather query and are never uploaded to the developer's server for any other purpose. If you deny the permission, the weather card will indicate that location access is needed, but core features such as the timetable remain unaffected. You can turn this permission off in the system settings at any time.", "本應用的「今日」頁面提供天氣展示。僅當您主動授權定位權限並使用天氣功能時，我們才會獲取您裝置的大致/精確位置座標，用於向天氣服務商查詢所在地天氣；座標僅用於該次天氣查詢，不會上傳至開發者伺服器用於其他用途。若您拒絕授權，天氣卡片會提示需要定位，但不影響課程表等核心功能。您可隨時在系統設定中關閉該權限。", "本應用的「今日」頁面提供天氣展示。僅當您主動授權定位權限並使用天氣功能時，我們才會獲取您設備的大致/精確位置座標，用於向天氣服務商查詢所在地天氣；座標僅用於該次天氣查詢，不會上傳至開發者伺服器用於其他用途。若您拒絕授權，天氣卡片會提示需要定位，但不影響課程表等核心功能。您可隨時在系統設定中關閉該權限。", "本アプリの「今日」ページは天気表示を提供します。お客様が自ら位置情報の権限を付与し、天気機能を使用した場合にのみ、端末のおおよそ／正確な位置座標を取得し、気象サービス事業者へ現在地の天気を照会します。座標はその一回の天気照会にのみ使用され、開発者のサーバーへアップロードして他の目的に利用することはありません。権限を拒否された場合、天気カードは位置情報が必要であることを表示しますが、時間割などの主要機能には影響しません。権限はシステム設定からいつでもオフにできます。", th = "หน้า \"วันนี้\" ของแอปพลิเคชันมีฟังก์ชันแสดงสภาพอากาศ เฉพาะเมื่อท่านอนุญาตสิทธิ์ตำแหน่งที่ตั้งด้วยตนเองและใช้งานฟีเจอร์สภาพอากาศเท่านั้น เราจึงจะดึงพิกัดตำแหน่งโดยประมาณ/แม่นยำของอุปกรณ์เพื่อใช้สอบถามสภาพอากาศ ณ ตำแหน่งของท่านจากผู้ให้บริการข้อมูลสภาพอากาศ พิกัดดังกล่าวใช้เพื่อการสอบถามสภาพอากาศในครั้งนั้นเท่านั้น และจะไม่ถูกอัปโหลดไปยังเซิร์ฟเวอร์ของผู้พัฒนาเพื่อวัตถุประสงค์อื่น หากท่านปฏิเสธการอนุญาต การ์ดสภาพอากาศจะแจ้งว่าจำเป็นต้องใช้ตำแหน่งที่ตั้ง แต่จะไม่ส่งผลกระทบต่อฟีเจอร์หลักอย่างตารางเรียน ท่านสามารถปิดสิทธิ์นี้ในตั้งค่าของระบบได้ทุกเมื่อ")
            ),
            PolicyBlock.Sub(L("3. 课表与课程数据（本地存储）", "3. Timetable and course data (stored locally)", "3. 課表與課程資料（本地儲存）", "3. 課表與課程數據（本地存儲）", "3. 時間割と授業データ（ローカル保存）", th = "3. ข้อมูลตารางเรียนและรายวิชา (จัดเก็บในเครื่อง)")),
            PolicyBlock.Para(
                L("您创建、导入或编辑的课程、节次时间、周次、外观配色等数据，默认全部存储在您的设备本地。我们不会主动上传或读取您的课表内容。", "The courses you create, import, or edit, together with class-period times, week numbers, appearance colors, and similar data, are all stored locally on your device by default. We never proactively upload or read your timetable content.", "您建立、匯入或編輯的課程、節次時間、週次、外觀配色等資料，預設全部儲存在您的裝置本地。我們不會主動上傳或讀取您的課表內容。", "您創建、導入或編輯的課程、節次時間、週次、外觀配色等數據，預設全部存儲在您的設備本地。我們不會主動上傳或讀取您的課表內容。", "あなたが作成・インポート・編集した授業、時限の時刻、週、外観の配色などのデータは、既定ではすべてお使いのデバイス内に保存されます。時間割の内容をこちらから積極的にアップロードしたり読み取ったりすることはありません。", th = "รายวิชาที่ท่านสร้าง นำเข้า หรือแก้ไข รวมถึงเวลาเรียนแต่ละคาบ หมายเลขสัปดาห์ สีธีม และข้อมูลที่เกี่ยวข้อง จะถูกบันทึกไว้ในอุปกรณ์ของท่านเท่านั้นโดยค่าเริ่มต้น เราจะไม่อัปโหลดหรืออ่านข้อมูลตารางเรียนของท่านโดยพลการ")
            ),
            PolicyBlock.Sub(L("4. 教务系统导入信息", "4. Academic system import information", "4. 教務系統匯入資訊", "4. 教務系統導入資訊", "4. 教務システムのインポート情報", th = "4. ข้อมูลการนำเข้าจากระบบทะเบียนการศึกษา")),
            PolicyBlock.Para(
                L("当您使用「教务系统导入」时，本应用会在应用内浏览器中打开对应学校的教务系统页面，您输入的账号、密码等登录凭据仅用于当次登录与课程抓取，相关凭据由您所访问的学校教务系统处理，本应用不会将其上传至开发者服务器，也不作长期存储。", "When you use “Academic system import”, the App opens the corresponding school's academic system page in an in-app browser. The login credentials you enter, such as your account and password, are used only for that sign-in and the course extraction that follows; they are processed by the academic system of the school you access. The App neither uploads these credentials to the developer's server nor stores them long-term.", "當您使用「教務系統匯入」時，本應用會在應用內瀏覽器中開啟對應學校的教務系統頁面，您輸入的賬號、密碼等登入憑據僅用於當次登入與課程抓取，相關憑據由您所訪問的學校教務系統處理，本應用不會將其上傳至開發者伺服器，也不作長期儲存。", "當您使用「教務系統導入」時，本應用會在應用內瀏覽器中打開對應學校的教務系統頁面，您輸入的賬號、密碼等登錄憑據僅用於當次登錄與課程抓取，相關憑據由您所訪問的學校教務系統處理，本應用不會將其上傳至開發者伺服器，也不作長期存儲。", "「学務システムからの読み込み」を使用すると、本アプリはアプリ内ブラウザーで対象の学校の学務システムページを開きます。入力されたアカウントやパスワードなどのログイン情報は、その一度のログインと授業情報の取得にのみ使用され、アクセス先の学校の学務システムによって処理されます。本アプリはこれらの情報を開発者のサーバーへアップロードすることも、長期保存することもありません。", th = "เมื่อท่านใช้งาน \"นำเข้าจากระบบทะเบียนการศึกษา\" แอปพลิเคชันจะเปิดหน้าเว็บระบบทะเบียนการศึกษาของสถานศึกษาที่ท่านเลือกผ่านเบราว์เซอร์ภายในแอป ข้อมูลรับรองการเข้าสู่ระบบที่ท่านกรอก เช่น บัญชีผู้ใช้และรหัสผ่าน จะใช้สำหรับการเข้าสู่ระบบและการดึงข้อมูลรายวิชาในครั้งนั้นเท่านั้น โดยระบบทะเบียนการศึกษาของสถานศึกษาที่ท่านเข้าถึงจะเป็นผู้ประมวลผลข้อมูลดังกล่าว แอปพลิเคชันจะไม่อัปโหลดข้อมูลรับรองเหล่านี้ไปยังเซิร์ฟเวอร์ของผู้พัฒนา และไม่จัดเก็บไว้ในระยะยาว")
            ),
            PolicyBlock.Sub(L("5. 云同步（WebDAV，可选）", "5. Cloud sync (WebDAV, optional)", "5. 雲同步（WebDAV，可選）", "5. 雲同步（WebDAV，可選）", "5. クラウド同期（WebDAV、任意）", th = "5. การซิงค์ผ่านคลาวด์ (WebDAV, ไม่บังคับ)")),
            PolicyBlock.Para(
                L("当您主动开启 WebDAV 云同步时，您的课表数据会被上传至您自行填写的 WebDAV 服务器。该服务器地址与账号由您自行配置与控制，数据的存储与安全取决于您所选的服务，我们无法访问您在该服务中的数据。", "When you proactively enable WebDAV cloud sync, your timetable data is uploaded to the WebDAV server you configure yourself. The server address and account are configured and controlled by you; the storage and security of your data depend on the service you choose, and we cannot access your data within that service.", "當您主動開啟 WebDAV 雲同步時，您的課表資料會被上傳至您自行填寫的 WebDAV 伺服器。該伺服器地址與賬號由您自行配置與控制，資料的儲存與安全取決於您所選的服務，我們無法訪問您在該服務中的資料。", "當您主動開啟 WebDAV 雲同步時，您的課表數據會被上傳至您自行填寫的 WebDAV 伺服器。該伺服器地址與賬號由您自行配置與控制，數據的存儲與安全取決於您所選的服務，我們無法訪問您在該服務中的數據。", "WebDAV クラウド同期をあなたが有効にすると、時間割データはご自身で設定した WebDAV サーバーにアップロードされます。サーバーアドレスとアカウントはあなた自身が設定・管理し、データの保存と安全性は選択したサービスに依存します。当方はそのサービス上のデータにアクセスできません。", th = "เมื่อคุณเปิดใช้งานการซิงก์คลาวด์ WebDAV ด้วยตนเอง ข้อมูลตารางเรียนของคุณจะถูกอัปโหลดไปยังเซิร์ฟเวอร์ WebDAV ที่คุณกำหนดค่าเอง ที่อยู่เซิร์ฟเวอร์และบัญชีผู้ใช้ถูกตั้งค่าและควบคุมโดยคุณเอง การจัดเก็บและความปลอดภัยของข้อมูลขึ้นอยู่กับบริการที่คุณเลือก และเราไม่สามารถเข้าถึงข้อมูลของคุณในบริการดังกล่าวได้")
            ),
            PolicyBlock.Sub(L("6. AI 导入与课表识别（可选，用户自配）", "6. AI Timetable Import & OCR (optional, user-configured)", "6. AI 匯入與課表辨識（可選，使用者自設）", "6. AI 導入與課表識別（可選，用戶自配）", "6. AI 時間割インポート・OCR（任意・ユーザー設定）", th = "6. การนำเข้าและสแกนตารางเรียนด้วย AI (ไม่บังคับ, ตั้งค่าเอง)")),
            PolicyBlock.Para(
                L("当您主动使用 AI 识别课表（图片/PDF 或对话导入）时，所选文件或文本仅会发送至您自行配置或选用的模型 API 端点进行处理，不会保留或用于其他用途。", "When you actively use AI timetable import (image/PDF OCR or chat extraction), the selected image/PDF or text is sent only to the AI endpoint you configure or select for parsing and is not stored by us.", "當您主動使用 AI 辨識課表（圖片/PDF 或對話匯入）時，所選檔案或文字僅會傳送至您自行設定的模型 API 端點進行處理，本應用不會另行保存。", "當您主動使用 AI 識別課表（圖片/PDF 或對話導入）時，所選文件或文本僅會發送至您自行配置的模型 API 端點進行處理，本應用不會另行保存。", "AI 時間割インポート（画像/PDF またはチャット取り込み）を自ら使用した場合、選択したファイルやテキストはご自身が設定した AI API エンドポイントにのみ送信され、当方が保存することはありません。", th = "เมื่อคุณเลือกใช้งานการนำเข้าตารางเรียนด้วย AI (สแกนรูปภาพ/PDF หรือช่วยจัดรูปแบบ) ไฟล์หรือข้อความที่เลือกจะถูกส่งไปยังปลายทาง AI API ที่คุณตั้งค่าหรือเลือกใช้เพื่อประมวลผลเท่านั้น โดยแอปพลิเคชันไม่ได้เก็บสำเนาไว้ภายนอกเครื่อง")
            ),
            PolicyBlock.Sub(L("6.1 CalDAV 日历导入（可选）", "6.1 CalDAV calendar import (optional)", "6.1 CalDAV 日曆匯入（可選）", "6.1 CalDAV 日曆導入（可選）", "6.1 CalDAV カレンダーのインポート（任意）", th = "6.1 การนำเข้าปฏิทิน CalDAV (ไม่บังคับ)")),
            PolicyBlock.Para(
                L(
                    "当您使用「CalDAV 导入」时，您填写的服务器地址、账号与密码仅保存在本机，仅用于直连您所填写的 CalDAV 服务器读取日程，不会上传至开发者服务器。",
                    "When you use CalDAV Import, the server URL, username, and app password you enter stay on your device and are used solely to connect directly to your configured CalDAV server — never uploaded to a developer server.",
                    th = "เมื่อคุณใช้ \"นำเข้าปฏิทิน CalDAV\" ที่อยู่เซิร์ฟเวอร์ ชื่อผู้ใช้ และรหัสผ่านแอปจะถูกเก็บไว้ในเครื่องของคุณเท่านั้น และใช้เชื่อมต่อไปยังเซิร์ฟเวอร์ CalDAV ที่คุณตั้งค่าโดยตรง ไม่มีการอัปโหลดไปยังเซิร์ฟเวอร์ผู้พัฒนา",
                )
            ),
            PolicyBlock.Sub(L("6.2 课表分享口令（可选）", "6.2 Timetable share codes (optional)", "6.2 課表分享口令（可選）", "6.2 課表分享口令（可選）", "6.2 時間割の共有コード（任意）", th = "6.2 การแชร์ตารางเรียนด้วยรหัส (ไม่บังคับ)")),
            PolicyBlock.Para(
                L(
                    "当您生成分享口令时，课表数据会经 nexioschedule.icu/api/share 临时中转 30 分钟并在到期后自动删除；若您主动导入 StarLink 口令，应用将直接请求 api.starlinkkb.cn。仅包含课程与时间设置，不含设备标识。",
                    "When you generate a share code, timetable data is temporarily relayed via nexioschedule.icu/api/share for 30 minutes and automatically deleted upon expiry. Explicit StarLink share code imports contact api.starlinkkb.cn directly for that code only. Only courses and time settings are sent — no device identifiers or personal data.",
                    th = "เมื่อคุณกดสร้างรหัสแชร์ ข้อมูลตารางเรียนจะถูกพักชั่วคราวบน nexioschedule.icu/api/share นาน 30 นาทีแล้วลบทิ้งอัตโนมัติ หากคุณเลือกนำเข้าด้วยรหัส StarLink แอปจะติดต่อ api.starlinkkb.cn โดยตรงเฉพาะรหัสนั้นเท่านั้น ส่งเฉพาะรายวิชาและการตั้งค่าเวลา ไม่มีข้อมูลระบุตัวตนหรือข้อมูลอุปกรณ์",
                )
            ),
            PolicyBlock.Sub(L("7. 备份、导入与导出文件", "7. Backup, import, and export files", "7. 備份、匯入與匯出檔案", "7. 備份、導入與導出檔案", "7. バックアップ、ファイルの読み込みと書き出し", th = "7. การสำรองข้อมูล การนำเข้า และการส่งออกไฟล์")),
            PolicyBlock.Para(
                L("当您使用本地备份、课表导出或导入功能时，相关文件会保存至您所选择的位置（如设备存储或系统分享目标）。这些文件由您自行保管，我们不会读取或上传。", "When you use local backup or the timetable export or import features, the relevant files are saved to the location you choose (such as device storage or a system share target). These files are kept under your own care, and we do not read or upload them.", "當您使用本地備份、課表匯出或匯入功能時，相關檔案會儲存至您所選擇的位置（如裝置儲存或系統分享目標）。這些檔案由您自行保管，我們不會讀取或上傳。", "當您使用本地備份、課表導出或導入功能時，相關檔案會保存至您所選擇的位置（如設備存儲或系統分享目標）。這些檔案由您自行保管，我們不會讀取或上傳。", "ローカルバックアップ、時間割の書き出し・読み込み機能を使用すると、関連ファイルはご自身が選択した場所（デバイスのストレージやシステムの共有先など）に保存されます。これらのファイルはご自身で管理され、当アプリが読み取ったりアップロードしたりすることはありません。", th = "เมื่อคุณใช้ฟีเจอร์สำรองข้อมูลในเครื่อง ส่งออก หรือนำเข้าตารางเรียน ไฟล์ที่เกี่ยวข้องจะถูกบันทึกไปยังตำแหน่งที่คุณเลือก (เช่น พื้นที่จัดเก็บของอุปกรณ์หรือเป้าหมายการแชร์ของระบบ) ไฟล์เหล่านี้จะอยู่ภายใต้การดูแลของคุณเอง และเราจะไม่อ่านหรืออัปโหลดไฟล์ดังกล่าว")
            ),
            PolicyBlock.Sub(L("8. 我们不会收集的信息", "8. Information we do not collect", "8. 我們不會收集的資訊", "8. 我們不會收集的資訊", "8. 収集しない情報", th = "8. ข้อมูลที่เราไม่เก็บรวบรวม")),
            PolicyBlock.Bullets(
                listOf(
                    L("姓名、手机号、身份证号等身份信息；", "Identity information such as your name, phone number, and ID card number;", "姓名、手機號、身份證號等身份資訊；", "姓名、手機號、身份證號等身份資訊；", "氏名、電話番号、身分証番号などの身分情報；", th = "ข้อมูลระบุตัวตน เช่น ชื่อ หมายเลขโทรศัพท์ และเลขบัตรประชาชน;"),
                    L("通讯录、短信、通话记录、相册照片与视频；", "Contacts, SMS messages, call logs, and photos or videos in your gallery;", "通訊錄、簡訊、通話記錄、相簿照片與影片；", "通訊錄、短信、通話記錄、相冊照片與視頻；", "連絡先、SMS、通話履歴、写真や動画；", th = "รายชื่อผู้ติดต่อ ข้อความ SMS ประวัติการโทร รวมถึงรูปภาพหรือวิดีโอในอัลบั้ม;"),
                    L("原始硬件唯一标识（IMEI、MAC 地址、设备序列号等）；Android ID 仅在本地用于生成不可逆哈希，服务端不会收到原始值；", "Raw hardware-unique identifiers (IMEI, MAC address, device serial number, etc.); ANDROID_ID is used only locally to derive an irreversible hash, and the server never receives the raw value;", "原始硬體唯一標識（IMEI、MAC 地址、裝置序列號等）；Android ID 僅在本地用於生成不可逆雜湊，服務端不會收到原始值；", "原始硬件唯一標識（IMEI、MAC 地址、設備序列號等）；Android ID 僅在本地用於生成不可逆哈希，服務端不會收到原始值；", "ハードウェア固有の識別子（IMEI、MAC アドレス、デバイスシリアル番号など）の生データ。Android ID はローカルでのみ不可逆ハッシュの生成に使用し、サーバーには元の値を送信しません；", th = "ตัวระบุฮาร์ดแวร์เฉพาะแบบดิบ (เช่น IMEI, ที่อยู่ MAC, หมายเลขซีเรียลของอุปกรณ์ ฯลฯ) โดย ANDROID_ID จะใช้เฉพาะในเครื่องเพื่อสร้างค่าแฮชแบบย้อนกลับไม่ได้เท่านั้น และเซิร์ฟเวอร์จะไม่ได้รับค่าดิบ;"),
                    L("您在其他应用中的使用行为。", "Your usage behavior in other apps.", "您在其他應用中的使用行為。", "您在其他應用中的使用行為。", "他のアプリでの利用状況。", th = "พฤติกรรมการใช้งานของคุณในแอปอื่น"),
                )
            ),
        )
    ),
    PolicySection(
        title = L("四、应用权限清单及使用目的", "4. App Permissions and Their Purposes", "四、應用權限清單及使用目的", "四、應用權限清單及使用目的", "4. アプリの権限一覧と使用目的", th = "4. รายการสิทธิ์ของแอปและวัตถุประสงค์การใช้งาน"),
        blocks = listOf(
            PolicyBlock.Para(
                L("本应用仅在实现具体功能所必需的范围内申请系统权限。所有权限均在您同意本隐私政策之后、于您使用对应功能时按需申请；您可以随时在系统「设置 - 应用 - Nexio 课程表 - 权限」中查看、授权或撤销。", "The App requests system permissions only within the scope necessary to implement specific features. All permissions are requested on demand, after you agree to this privacy policy and when you use the corresponding feature. You can view, grant, or revoke them at any time under the system's “Settings - Apps - Nexio Schedule - Permissions”.", "本應用僅在實現具體功能所必需的範圍內申請系統權限。所有權限均在您同意本隱私政策之後、於您使用對應功能時按需申請；您可以隨時在系統「設定 - 應用 - Nexio 課程表 - 權限」中檢視、授權或撤銷。", "本應用僅在實現具體功能所必需的範圍內申請系統權限。所有權限均在您同意本隱私政策之後、於您使用對應功能時按需申請；您可以隨時在系統「設定 - 應用 - Nexio 課程表 - 權限」中查看、授權或撤銷。", "本アプリは、各機能の実現に必要な範囲でのみシステム権限を要求します。すべての権限は、本プライバシーポリシーに同意いただいた後、該当機能をご利用になる際に必要に応じて要求します。システムの「設定 - アプリ - Nexio 時間割 - 権限」からいつでも確認・許可・取り消しができます。", th = "แอปนี้จะขอสิทธิ์ระบบเฉพาะในขอบเขตที่จำเป็นต่อการทำงานของฟีเจอร์นั้น ๆ เท่านั้น สิทธิ์ทั้งหมดจะถูกขอตามความจำเป็นหลังจากที่คุณยอมรับนโยบายความเป็นส่วนตัวนี้และเมื่อคุณใช้งานฟีเจอร์ที่เกี่ยวข้อง คุณสามารถดู อนุญาต หรือเพิกถอนสิทธิ์ได้ตลอดเวลาที่ \"ตั้งค่า - แอป - Nexio Schedule - สิทธิ์\" ของระบบ")
            ),
            PolicyBlock.Table(
                headers = listOf(
                    L("权限", "Permission", "權限", "權限", "権限", th = "สิทธิ์"),
                    L("使用目的", "Purpose", "使用目的", "使用目的", "利用目的", th = "วัตถุประสงค์การใช้งาน"),
                    L("是否必需", "Required", "是否必需", "是否必需", "必須かどうか", th = "จำเป็นหรือไม่"),
                ),
                rows = listOf(
                    listOf(
                        L("INTERNET", "INTERNET", "INTERNET", "INTERNET", "INTERNET"),
                        L("访问网络。用于天气查询、节假日更新、检查更新、教务系统导入、WebDAV 云同步及 AI 识别功能。", "Network access. Used for weather queries, holiday updates, checking for updates, academic portal import, WebDAV cloud sync, and optional AI features.", "訪問網路。用於天氣查詢、節假日更新、檢查更新、教務系統匯入、WebDAV 雲同步及 AI 辨識功能。", "訪問網絡。用於天氣查詢、節假日更新、檢查更新、教務系統導入、WebDAV 雲同步及 AI 識別功能。", "ネットワークへのアクセス。天気の取得、祝日の更新、更新の確認、ポータル読み込み、WebDAV クラウド同期、AI 機能に使用します。", th = "การเข้าถึงเครือข่าย ใช้สำหรับดึงข้อมูลสภาพอากาศ อัปเดตวันหยุด ตรวจสอบอัปเดต นำเข้าตารางจากเว็บระบบทะเบียน ซิงก์คลาวด์ WebDAV และฟีเจอร์ AI เสริม"),
                        TAG_REQUIRED,
                    ),
                    listOf(
                        L("ACCESS_NETWORK_STATE", "ACCESS_NETWORK_STATE", "ACCESS_NETWORK_STATE", "ACCESS_NETWORK_STATE", "ACCESS_NETWORK_STATE"),
                        L("读取网络连接状态，无网络时避免无效请求并给出提示。", "Reads the network connection state to avoid ineffective requests and show a notice when there is no network.", "讀取網路連線狀態，無網路時避免無效請求並給出提示。", "讀取網絡連接狀態，無網絡時避免無效請求並給出提示。", "ネットワーク接続状態を読み取り、オフライン時は無駄なリクエストを避けて通知します。", th = "อ่านสถานะการเชื่อมต่อเครือข่าย เพื่อหลีกเลี่ยงคำขอที่ไม่จำเป็นและแสดงการแจ้งเตือนเมื่อไม่มีอินเทอร์เน็ต"),
                        TAG_REQUIRED,
                    ),
                    listOf(
                        L("POST_NOTIFICATIONS", "POST_NOTIFICATIONS", "POST_NOTIFICATIONS", "POST_NOTIFICATIONS", "POST_NOTIFICATIONS"),
                        L("发送课前提醒、次日课程提醒、上课中等通知。", "Sends notifications such as pre-class reminders, next-day course reminders, and in-class alerts.", "傳送課前提醒、次日課程提醒、上課中等通知。", "發送課前提醒、次日課程提醒、上課中等通知。", "授業前のリマインダー、翌日の授業通知、授業中などの通知を送信します。", th = "ส่งการแจ้งเตือน เช่น แจ้งเตือนก่อนเข้าเรียน แจ้งเตือนรายวิชาวันพรุ่งนี้ และการแจ้งเตือนระหว่างเรียน"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("VIBRATE", "VIBRATE", "VIBRATE", "VIBRATE", "VIBRATE"),
                        L("课程提醒通知的振动提示。", "Vibration feedback for course reminder notifications.", "課程提醒通知的振動提示。", "課程提醒通知的振動提示。", "授業リマインダー通知のバイブレーション設定です。", th = "การสั่นแจ้งเตือนสำหรับการแจ้งเตือนรายวิชา"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("POST_PROMOTED_NOTIFICATIONS", "POST_PROMOTED_NOTIFICATIONS", "POST_PROMOTED_NOTIFICATIONS", "POST_PROMOTED_NOTIFICATIONS", "POST_PROMOTED_NOTIFICATIONS"),
                        L("Android 16 及以上将「上课中」常驻提醒提升为实时更新通知展示；系统自动授予的普通权限，不涉及个人信息。", "On Android 16 and above, promotes the persistent “in class” reminder to a real-time updating notification. A normal permission granted automatically by the system; involves no personal information.", "Android 16 及以上將「上課中」常駐提醒提升為即時更新通知展示；系統自動授予的普通權限，不涉及個人資訊。", "Android 16 及以上將「上課中」常駐提醒提升為實時更新通知展示；系統自動授予的普通權限，不涉及個人資訊。", "Android 16 以降では、「授業中」の常駐リマインダーをリアルタイム更新通知として表示します。システムにより自動付与される通常の権限で、個人情報は扱いません。", th = "บน Android 16 ขึ้นไป จะยกระดับการแจ้งเตือน \"กำลังเรียน\" แบบค้างหน้าจอให้แสดงเป็นการแจ้งเตือนอัปเดตแบบเรียลไทม์ เป็นสิทธิ์ทั่วไปที่ระบบอนุญาตให้อัตโนมัติ และไม่เกี่ยวข้องกับข้อมูลส่วนบุคคล"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("SCHEDULE_EXACT_ALARM", "SCHEDULE_EXACT_ALARM", "SCHEDULE_EXACT_ALARM", "SCHEDULE_EXACT_ALARM", "SCHEDULE_EXACT_ALARM"),
                        L("按课程开始时间准时触发课前提醒；需在系统「闹钟和提醒」手动授权，未授权时自动降级为非精确提醒。", "Triggers pre-class reminders exactly at each course's scheduled start time. Requires manual authorization under the system's “Alarms & reminders” setting; without it, reminders automatically fall back to inexact alarms.", "按課程開始時間準時觸發課前提醒；需在系統「鬧鐘和提醒」手動授權，未授權時自動降級為非精確提醒。", "按課程開始時間準時觸發課前提醒；需在系統「鬧鐘和提醒」手動授權，未授權時自動降級為非精確提醒。", "各授業の開始時刻に正確に授業前リマインダーを発行します。システムの「アラームと通知」設定での手動許可が必要で、未許可の場合は精度の低いリマインダーに自動的に切り替わります。", th = "ทริกเกอร์การแจ้งเตือนก่อนเข้าเรียนให้ตรงตามเวลาเริ่มเรียนของแต่ละรายวิชา ต้องอนุญาตด้วยตนเองในเมนู \"นาฬิกาปลุกและการแจ้งเตือน\" ของระบบ หากไม่อนุญาต ระบบจะลดระดับไปใช้การแจ้งเตือนแบบไม่ตรงเวลาเป๊ะโดยอัตโนมัติ"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("RECEIVE_BOOT_COMPLETED", "RECEIVE_BOOT_COMPLETED", "RECEIVE_BOOT_COMPLETED", "RECEIVE_BOOT_COMPLETED", "RECEIVE_BOOT_COMPLETED"),
                        L("设备重启后重新注册已设置的课程提醒，避免重启后提醒失效。", "Re-registers the configured course reminders after the device restarts, so that reminders do not stop working after a reboot.", "裝置重啟後重新註冊已設定的課程提醒，避免重啟後提醒失效。", "設備重啟後重新註冊已設定的課程提醒，避免重啟後提醒失效。", "端末再起動後に設定済みの授業リマインダーを再登録し、再起動で通知が効かなくなるのを防ぎます。", th = "ลงทะเบียนการแจ้งเตือนรายวิชาที่ตั้งค่าไว้ใหม่อีกครั้งหลังรีสตาร์ทอุปกรณ์ เพื่อไม่ให้การแจ้งเตือนหยุดทำงานหลังรีบูต"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("ACCESS_NOTIFICATION_POLICY", "ACCESS_NOTIFICATION_POLICY", "ACCESS_NOTIFICATION_POLICY", "ACCESS_NOTIFICATION_POLICY", "ACCESS_NOTIFICATION_POLICY"),
                        L("实现「上课勿扰」，上课期间自动开启系统勿扰；需在系统「免打扰访问权限」单独授权。", "Enables “Do not disturb during class”, which automatically turns on the system Do Not Disturb mode during class. Requires separate authorization under the system's “Do Not Disturb access” setting.", "實現「上課勿擾」，上課期間自動開啟系統勿擾；需在系統「免打擾訪問權限」單獨授權。", "實現「上課勿擾」，上課期間自動開啟系統勿擾；需在系統「免打擾訪問權限」單獨授權。", "「授業中のおやすみモード」を実現します。授業中にシステムのおやすみモードを自動で有効にします。システムの「おやすみモードへのアクセス許可」で個別に許可が必要です。", th = "เปิดใช้งาน \"ห้ามรบกวนระหว่างเรียน\" ซึ่งจะเปิดโหมดห้ามรบกวนของระบบอัตโนมัติระหว่างเวลาเรียน ต้องอนุญาตแยกต่างหากในเมนู \"สิทธิ์เข้าถึงโหมดห้ามรบกวน\" ของระบบ"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_SETTINGS"),
                        L("配合课程提醒通知的声音与静音相关设置。", "Works with the sound and mute related settings of course reminder notifications.", "配合課程提醒通知的聲音與靜音相關設定。", "配合課程提醒通知的聲音與靜音相關設定。", "授業リマインダー通知の音量・ミュート関連の設定と連動します。", th = "ทำงานร่วมกับการตั้งค่าเสียงและการปิดเสียงของการแจ้งเตือนรายวิชา"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("ACCESS_FINE_LOCATION / ACCESS_COARSE_LOCATION", "ACCESS_FINE_LOCATION / ACCESS_COARSE_LOCATION", "ACCESS_FINE_LOCATION / ACCESS_COARSE_LOCATION", "ACCESS_FINE_LOCATION / ACCESS_COARSE_LOCATION", "ACCESS_FINE_LOCATION / ACCESS_COARSE_LOCATION"),
                        L("仅在开启天气功能并授权后获取当前位置查询天气；不使用天气功能则不申请、不获取。", "Obtains the current location to query the weather only after the weather feature is enabled and the permission is granted. Not requested or obtained if the weather feature is not used.", "僅在開啟天氣功能並授權後獲取當前位置查詢天氣；不使用天氣功能則不申請、不獲取。", "僅在開啟天氣功能並授權後獲取當前位置查詢天氣；不使用天氣功能則不申請、不獲取。", "天気機能を有効にして許可した場合にのみ、現在地を取得して天気を検索します。天気機能を使用しない場合は、許可を求めず位置情報も取得しません。", th = "ดึงตำแหน่งปัจจุบันเพื่อสอบถามสภาพอากาศเฉพาะเมื่อเปิดใช้งานฟีเจอร์สภาพอากาศและอนุญาตสิทธิ์แล้วเท่านั้น หากไม่ใช้ฟีเจอร์สภาพอากาศ จะไม่มีการขอหรือดึงข้อมูลตำแหน่ง"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("BLUETOOTH_SCAN / BLUETOOTH_CONNECT（Android 11 及以下为 BLUETOOTH / BLUETOOTH_ADMIN）", "BLUETOOTH_SCAN / BLUETOOTH_CONNECT (BLUETOOTH / BLUETOOTH_ADMIN on Android 11 and below)", "BLUETOOTH_SCAN / BLUETOOTH_CONNECT（Android 11 及以下為 BLUETOOTH / BLUETOOTH_ADMIN）", "BLUETOOTH_SCAN / BLUETOOTH_CONNECT（Android 11 及以下為 BLUETOOTH / BLUETOOTH_ADMIN）", "BLUETOOTH_SCAN / BLUETOOTH_CONNECT（Android 11 以下では BLUETOOTH / BLUETOOTH_ADMIN）", th = "BLUETOOTH_SCAN / BLUETOOTH_CONNECT (BLUETOOTH / BLUETOOTH_ADMIN บน Android 11 และต่ำกว่า)"),
                        L("将课表导出到你的蓝牙设备（如手表、手环）时扫描并连接该设备；扫描已声明不用于推断位置，不导出则不申请。", "Scans for and connects to your Bluetooth device (such as a watch or band) when exporting the timetable to it. The scan is declared not to be used for inferring location, and the permission is not requested unless you export.", "將課表匯出到你的藍牙裝置（如手錶、手環）時掃描並連線該裝置；掃描已聲明不用於推斷位置，不匯出則不申請。", "將課表導出到你的藍牙設備（如手錶、手環）時掃描並連接該設備；掃描已聲明不用於推斷位置，不導出則不申請。", "時間割を Bluetooth 対応端末（スマートウォッチやバンドなど）に書き出す際、その端末をスキャンして接続します。スキャンは位置情報の推定に使用しないと宣言されており、書き出さない場合は権限を要求しません。", th = "สแกนและเชื่อมต่อกับอุปกรณ์ Bluetooth ของคุณ (เช่น นาฬิกาหรือสายรัดข้อมือ) เมื่อส่งออกตารางเรียนไปยังอุปกรณ์นั้น โดยการสแกนระบุชัดเจนว่าไม่ใช้เพื่ออนุมานตำแหน่ง และจะไม่ขอสิทธิ์หากคุณไม่ได้ทำการส่งออก"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("READ_CALENDAR / WRITE_CALENDAR", "READ_CALENDAR / WRITE_CALENDAR", "READ_CALENDAR / WRITE_CALENDAR", "READ_CALENDAR / WRITE_CALENDAR", "READ_CALENDAR / WRITE_CALENDAR"),
                        L("将课程同步到系统日历、并避免重复写入；仅在你主动使用「同步到日历」时申请，可随时在系统设置中撤销。", "Syncs courses into the system calendar and avoids duplicate entries. Requested only when you actively use “Sync to calendar”, and can be revoked in the system settings at any time.", "將課程同步到系統日曆、並避免重複寫入；僅在你主動使用「同步到日曆」時申請，可隨時在系統設定中撤銷。", "將課程同步到系統日曆、並避免重複寫入；僅在你主動使用「同步到日曆」時申請，可隨時在系統設定中撤銷。", "授業をシステムカレンダーに同期し、重複登録を防ぎます。権限は「カレンダーに同期」をあなたが使用したときにのみ要求し、システム設定からいつでも取り消せます。", th = "ซิงก์รายวิชาไปยังปฏิทินของระบบและป้องกันการบันทึกซ้ำ จะขอสิทธิ์เฉพาะเมื่อคุณกดใช้ \"ซิงก์ไปยังปฏิทิน\" ด้วยตนเอง และสามารถเพิกถอนได้ในการตั้งค่าระบบตลอดเวลา"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("FOREGROUND_SERVICE / FOREGROUND_SERVICE_SPECIAL_USE / WAKE_LOCK", "FOREGROUND_SERVICE / FOREGROUND_SERVICE_SPECIAL_USE / WAKE_LOCK", "FOREGROUND_SERVICE / FOREGROUND_SERVICE_SPECIAL_USE / WAKE_LOCK", "FOREGROUND_SERVICE / FOREGROUND_SERVICE_SPECIAL_USE / WAKE_LOCK", "FOREGROUND_SERVICE / FOREGROUND_SERVICE_SPECIAL_USE / WAKE_LOCK"),
                        L("保障课程提醒触发与桌面小组件刷新在后台可靠运行。", "Keeps course reminder triggering and home-screen widget refreshes running reliably in the background.", "保障課程提醒觸發與桌面小工具重新整理在後臺可靠執行。", "保障課程提醒觸發與桌面小工具刷新在後台可靠運行。", "授業リマインダーの発動とホーム画面ウィジェットの更新をバックグラウンドで確実に動作させます。", th = "ช่วยให้การทริกเกอร์แจ้งเตือนรายวิชาและการรีเฟรชวิดเจ็ตบนหน้าจอหลักทำงานในเบื้องหลังได้อย่างเสถียร"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"),
                        L("引导你在系统设置中允许本应用后台运行，避免省电策略导致提醒被延迟或拦截；需你手动确认。", "Guides you to allow the App to run in the background in the system settings, so that battery-saving policies do not delay or block reminders. Requires your manual confirmation.", "引導你在系統設定中允許本應用後臺執行，避免省電策略導致提醒被延遲或攔截；需你手動確認。", "引導你在系統設定中允許本應用後台運行，避免省電策略導致提醒被延遲或攔截；需你手動確認。", "システム設定で本アプリのバックグラウンド動作を許可するよう案内します。省電力設定によるリマインダーの遅延・ブロックを防ぐためです。手動での確認が必要です。", th = "แนะนำให้คุณอนุญาตให้แอปทำงานในเบื้องหลังในการตั้งค่าระบบ เพื่อป้องกันไม่ให้นโยบายประหยัดแบตเตอรี่ทำให้การแจ้งเตือนล่าช้าหรือถูกบล็อก โดยต้องได้รับการยืนยันจากคุณด้วยตนเอง"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("WRITE_EXTERNAL_STORAGE（仅 Android 9 及以下）", "WRITE_EXTERNAL_STORAGE (Android 9 and below only)", "WRITE_EXTERNAL_STORAGE（僅 Android 9 及以下）", "WRITE_EXTERNAL_STORAGE（僅 Android 9 及以下）", "WRITE_EXTERNAL_STORAGE（Android 9 以下のみ）", th = "WRITE_EXTERNAL_STORAGE (เฉพาะ Android 9 และต่ำกว่า)"),
                        L("将课表备份与导出文件写入设备存储；Android 10 及以上无需该权限。", "Writes timetable backups and exported files to device storage. Not needed on Android 10 and above.", "將課表備份與匯出檔案寫入裝置儲存；Android 10 及以上無需該權限。", "將課表備份與導出檔案寫入設備存儲；Android 10 及以上無需該權限。", "時間割のバックアップや書き出しファイルをデバイスのストレージに保存します。Android 10 以降ではこの権限は不要です。", th = "เขียนไฟล์สำรองข้อมูลตารางเรียนและไฟล์ที่ส่งออกลงในพื้นที่จัดเก็บของอุปกรณ์ ไม่จำเป็นต้องใช้สิทธิ์นี้บน Android 10 ขึ้นไป"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("REQUEST_INSTALL_PACKAGES", "REQUEST_INSTALL_PACKAGES", "REQUEST_INSTALL_PACKAGES", "REQUEST_INSTALL_PACKAGES", "REQUEST_INSTALL_PACKAGES"),
                        L("仅当你主动检查并选择更新时，用于下载并安装新版本安装包。", "Used to download and install the new version package only when you actively check for updates and choose to install one.", "僅當你主動檢查並選擇更新時，用於下載並安裝新版本安裝包。", "僅當你主動檢查並選擇更新時，用於下載並安裝新版本安裝包。", "あなたが自ら更新を確認し、インストールを選んだ場合にのみ、新しいバージョンのインストールパッケージをダウンロード・インストールするために使用します。", th = "ใช้สำหรับดาวน์โหลดและติดตั้งแพ็กเกจเวอร์ชันใหม่ เฉพาะเมื่อคุณตรวจสอบอัปเดตและเลือกติดตั้งด้วยตนเองเท่านั้น"),
                        TAG_OPTIONAL,
                    ),
                    listOf(
                        L("Shizuku 授权（非系统权限）", "Shizuku authorization (not a system permission)", "Shizuku 授權（非系統權限）", "Shizuku 授權（非系統權限）", "Shizuku の許可（システム権限ではありません）", th = "การอนุญาต Shizuku (ไม่ใช่สิทธิ์ระบบ)"),
                        L("需你自行安装 Shizuku 并在其中授权，用于超级岛 / 灵动岛通知的进阶展示。", "Requires you to install Shizuku yourself and grant authorization within it; used for the advanced display of Super Island / Dynamic Island notifications.", "需你自行安裝 Shizuku 並在其中授權，用於超級島 / 靈動島通知的進階展示。", "需你自行安裝 Shizuku 並在其中授權，用於超級島 / 靈動島通知的進階展示。", "Shizuku を自分でインストールし、アプリ内で許可する必要があります。スーパーアイランド／ダイナミックアイランド通知の高度な表示に使用します。", th = "คุณต้องติดตั้ง Shizuku ด้วยตนเองและอนุญาตสิทธิ์ภายในแอปดังกล่าว ใช้สำหรับการแสดงผลขั้นสูงของการแจ้งเตือน Super Island / Dynamic Island"),
                        TAG_OPTIONAL,
                    ),
                )
            ),
            PolicyBlock.Para(
                L("标注为「可选」的权限，拒绝授权不影响课程表查看、课程管理等核心功能，仅会导致对应的附加功能不可用。", "For permissions marked “Optional”, declining authorization does not affect core features such as viewing your timetable or managing courses; it only makes the corresponding extra features unavailable.", "標註為「可選」的權限，拒絕授權不影響課程表檢視、課程管理等核心功能，僅會導致對應的附加功能不可用。", "標註為「可選」的權限，拒絕授權不影響課程表查看、課程管理等核心功能，僅會導致對應的附加功能不可用。", "「任意」と表示された権限は、許可しなくても時間割の閲覧や授業管理などの主要機能には影響せず、該当する追加機能のみが利用できなくなります。", th = "สำหรับสิทธิ์ที่ระบุว่า \"ไม่บังคับ\" การปฏิเสธสิทธิ์จะไม่กระทบต่อฟีเจอร์หลัก เช่น การดูตารางเรียนหรือการจัดการรายวิชา เพียงแต่จะทำให้ฟีเจอร์เสริมที่เกี่ยวข้องไม่สามารถใช้งานได้")
            ),
        )
    ),
    PolicySection(
        title = L("五、第三方服务清单", "5. Third-Party Services", "五、第三方服務清單", "五、第三方服務清單", "5. サードパーティサービス一覧", th = "5. รายการบริการของบุคคลที่สาม"),
        blocks = listOf(
            PolicyBlock.Para(
                L("为实现特定功能，本应用在您使用相关功能时会与以下第三方服务通信。这些服务仅接收完成功能所必需的信息，各服务方对其信息处理行为负责，请同时参阅其各自的隐私政策。", "To deliver specific features, the App communicates with the following third-party services when you use the corresponding features. Each service receives only the information necessary to complete the function in question; each provider is responsible for its own information processing, and we encourage you to also review their respective privacy policies.", "為實現特定功能，本應用在您使用相關功能時會與以下第三方服務通訊。這些服務僅接收完成功能所必需的資訊，各服務方對其資訊處理行為負責，請同時參閱其各自的隱私政策。", "為實現特定功能，本應用在您使用相關功能時會與以下第三方服務通信。這些服務僅接收完成功能所必需的資訊，各服務方對其資訊處理行為負責，請同時參閲其各自的隱私政策。", "特定の機能を実現するため、本アプリは該当機能をご利用の際に以下の第三者サービスと通信します。これらのサービスには機能の実行に必要な情報のみが送信され、各サービス提供者が情報の取り扱いに責任を負います。各サービスのプライバシーポリシーも併せてご確認ください。", th = "เพื่อให้บริการฟีเจอร์เฉพาะทาง แอปจะสื่อสารกับบริการของบุคคลที่สามต่อไปนี้เมื่อคุณใช้งานฟีเจอร์ที่เกี่ยวข้อง บริการแต่ละรายจะได้รับเฉพาะข้อมูลที่จำเป็นต่อการทำงานนั้น ๆ โดยผู้ให้บริการแต่ละรายรับผิดชอบการประมวลผลข้อมูลของตนเอง และเราขอแนะนำให้คุณศึกษานโยบายความเป็นส่วนตัวของแต่ละรายควบคู่กันไปด้วย")
            ),
            PolicyBlock.Table(
                headers = listOf(
                    L("服务 / 提供方", "Service / Provider", "服務 / 提供方", "服務 / 提供方", "サービス / 提供元", th = "บริการ / ผู้ให้บริการ"),
                    L("用途", "Purpose", "用途", "用途", "用途", th = "วัตถุประสงค์"),
                    L("涉及的信息", "Information involved", "涉及的資訊", "涉及的資訊", "扱う情報", th = "ข้อมูลที่เกี่ยวข้อง"),
                ),
                rows = listOf(
                    listOf(
                        L("天气服务（Open-Meteo，api.open-meteo.com / air-quality-api.open-meteo.com）", "Weather service (Open-Meteo, api.open-meteo.com / air-quality-api.open-meteo.com)", "天氣服務（Open-Meteo，api.open-meteo.com / air-quality-api.open-meteo.com）", "天氣服務（Open-Meteo，api.open-meteo.com / air-quality-api.open-meteo.com）", "天気サービス（Open-Meteo、api.open-meteo.com / air-quality-api.open-meteo.com）", th = "บริการสภาพอากาศ (Open-Meteo, api.open-meteo.com / air-quality-api.open-meteo.com)"),
                        L("获取所在地天气预报与空气质量数据", "Fetches weather forecast and air quality for your location", "獲取所在地天氣預報與空氣品質資料", "獲取所在地天氣預報與空氣質素數據", "現在地の天気予報と大気質を取得します", th = "ดึงข้อมูลพยากรณ์อากาศและคุณภาพอากาศ ณ ตำแหน่งของคุณ"),
                        L("经纬度坐标（仅在授权定位后用于单次查询）", "Latitude and longitude coordinates (used only when location permission is granted)", "經緯度座標（僅在授權定位後用於單次查詢）", "經緯度座標（僅在授權定位後用於單次查詢）", "緯度・経度の座標（位置情報許可時のみ使用）", th = "พิกัดละติจูดและลองจิจูด (ใช้เฉพาะเมื่อคุณอนุญาตสิทธิ์ตำแหน่ง)"),
                    ),
                    listOf(
                        L("公共节假日接口（Nager.Date，date.nager.at）", "Public holiday API (Nager.Date, date.nager.at)", "公共節假日介面（Nager.Date，date.nager.at）", "公共節假日接口（Nager.Date，date.nager.at）", "祝日 API（Nager.Date、date.nager.at）", th = "API ข้อมูลวันหยุดนักขัตฤกษ์ (Nager.Date, date.nager.at)"),
                        L("获取泰国及全球公共节假日数据", "Fetches Thai and global public holiday schedules", "獲取泰國及全球公共節假日資料", "獲取泰國及全球公共節假日數據", "タイおよび各国の祝日データを取得します", th = "ดึงข้อมูลวันหยุดราชการและวันหยุดสากล (ไทย/Global)"),
                        L("无个人标识，仅请求年份与国家代码", "No personal identifiers; only year and country code are requested", "無個人標識，僅請求年份與國家代碼", "無個人標識，僅請求年份與國家代碼", "個人を特定する情報はなく、年と国コードのみを送信します", th = "ไม่มีตัวระบุส่วนบุคคล ส่งคำขอเฉพาะปีและรหัสประเทศเท่านั้น"),
                    ),
                    listOf(
                        L("GitHub Releases 接口（api.github.com/repos/BallTH24/NexioSchedule）", "GitHub Releases API (api.github.com/repos/BallTH24/NexioSchedule)", "GitHub Releases 介面（api.github.com/repos/BallTH24/NexioSchedule）", "GitHub Releases 接口（api.github.com/repos/BallTH24/NexioSchedule）", "GitHub Releases API（api.github.com/repos/BallTH24/NexioSchedule）", th = "GitHub Releases API (api.github.com/repos/BallTH24/NexioSchedule)"),
                        L("检查本应用新版本与更新日志", "Checks for new app releases and release notes", "檢查本應用新版本與更新日誌", "檢查本應用新版本與更新日誌", "本アプリの新しいバージョンと更新履歴を確認します", th = "ตรวจสอบเวอร์ชันใหม่และบันทึกการเปลี่ยนแปลงของแอป"),
                        L("无个人标识，仅请求公开的发布版本元数据", "No personal identifiers; only public release metadata is requested", "無個人標識，僅請求公開的釋出版本中繼資料", "無個人標識，僅請求公開的發佈版本元數據", "個人識別情報はなく、公開リリースのメタデータのみを取得します", th = "ไม่มีตัวระบุส่วนบุคคล ส่งคำขอเฉพาะข้อมูลเมตาของ Release สาธารณะเท่านั้น"),
                    ),
                    listOf(
                        L("系统定位与地理编码服务（操作系统）", "System location and geocoding services (operating system)", "系統定位與地理編碼服務（作業系統）", "系統定位與地理編碼服務（作業系統）", "システムの位置情報・ジオコーディングサービス（OS）", th = "บริการระบุตำแหน่งและแปลงพิกัดของระบบ (ระบบปฏิบัติการ)"),
                        L("将定位坐标解析为城市名称", "Resolves location coordinates into a city name", "將定位座標解析為城市名稱", "將定位座標解析為城市名稱", "位置座標を都市名に変換します", th = "แปลงพิกัดตำแหน่งเป็นชื่อเมือง"),
                        L("经纬度坐标", "Latitude and longitude coordinates", "經緯度座標", "經緯度座標", "緯度・経度の座標", th = "พิกัดละติจูดและลองจิจูด"),
                    ),
                    listOf(
                        L("用户自行配置的 WebDAV / AI 服务（可选）", "User-configured WebDAV / AI services (optional)", "使用者自行設定的 WebDAV / AI 服務（可選）", "用戶自行配置的 WebDAV / AI 服務（可選）", "ユーザー設定の WebDAV / AI サービス（任意）", th = "บริการ WebDAV / AI ที่ผู้ใช้ตั้งค่าเอง (ไม่บังคับ)"),
                        L("云端备份同步或图片/PDF 课表识别", "Timetable cloud backup/sync or optional AI image/PDF timetable parsing", "雲端備份同步或圖片/PDF 課表辨識", "雲端備份同步或圖片/PDF 課表識別", "クラウドバックアップ同期や画像/PDF 時間割解析", th = "ซิงก์สำรองข้อมูลคลาวด์ หรือสแกนตารางเรียนจากรูปภาพ/PDF ด้วย AI"),
                        L("仅包含您主动上传或发起解析的课表内容及自配凭据", "Only the timetable data you sync or submit for parsing and credentials you enter", "僅包含您主動上傳或發起解析的課表內容及自設憑據", "僅包含您主動上傳或發起解析的課表內容及自配憑據", "ご自身で同期・送信した時間割データと設定した認証情報のみ", th = "เฉพาะข้อมูลตารางเรียนที่คุณสั่งซิงก์/ส่งวิเคราะห์ และข้อมูลเชื่อมต่อที่คุณกรอกเอง"),
                    ),
                )
            ),
            PolicyBlock.Note(
                L("本应用未接入任何广告 SDK、第三方商业统计 SDK 或用户画像服务。发送至 Open-Meteo、Nager.Date 或 GitHub Releases 的请求仅包含查询参数或公开版本信息，不含您的个人身份或课表内容。", "The App integrates no advertising SDK, third-party commercial analytics SDK, or user-profiling service. Requests sent to Open-Meteo, Nager.Date, or GitHub Releases contain only public query parameters or release metadata, never your personal identity or timetable content.", "本應用未接入任何廣告 SDK、第三方商業統計 SDK 或使用者畫像服務。傳送至 Open-Meteo、Nager.Date 或 GitHub Releases 的請求僅包含查詢參數或公開版本資訊，不含您的個人身份或課表內容。", "本應用未接入任何廣告 SDK、第三方商業統計 SDK 或用戶畫像服務。發送至 Open-Meteo、Nager.Date 或 GitHub Releases 的請求僅包含查詢參數或公開版本資訊，不含您的個人身份或課表內容。", "本アプリは広告 SDK、第三者の商用統計 SDK、ユーザープロファイリングサービスを一切使用していません。Open-Meteo、Nager.Date、GitHub Releases への通信には公開クエリやバージョン情報のみが含まれ、個人情報や時間割の内容は含まれません。", th = "แอปนี้ไม่ได้เชื่อมต่อกับ SDK โฆษณา SDK วิเคราะห์ข้อมูลเชิงพาณิชย์ของบุคคลที่สาม หรือบริการสร้างโปรไฟล์ผู้ใช้ใด ๆ คำขอที่ส่งไปยัง Open-Meteo, Nager.Date หรือ GitHub Releases จะมีเพียงพารามิเตอร์สาธารณะหรือข้อมูลเวอร์ชันเท่านั้น โดยไม่มีข้อมูลระบุตัวตนหรือเนื้อหาตารางเรียนของคุณ")
            ),
        )
    ),
    PolicySection(
        title = L("六、信息的存储与保护", "6. Storage and Protection of Information", "六、資訊的儲存與保護", "六、資訊的存儲與保護", "6. 情報の保存と保護", th = "6. การจัดเก็บและการคุ้มครองข้อมูล"),
        blocks = listOf(
            PolicyBlock.Bullets(
                listOf(
                    L("存储地点：本应用的课表、课程、时间段与外观设置全部默认存储于您的设备本地，不上传至开发者服务器。若您主动开启 WebDAV 云同步或使用自定义 AI 接口，相关数据仅按您的配置传输至您指定的服务。", "Storage location: your timetable, courses, period times, and appearance settings are stored locally on your device by default and are not uploaded to any developer-controlled server. If you enable WebDAV cloud sync or use a custom AI endpoint, data is sent only to the destination you configure.", "儲存地點：本應用的課表、課程、時間段與外觀設定全部預設儲存於您的裝置本地，不上傳至開發者伺服器。若您主動開啟 WebDAV 雲同步或使用自訂 AI 介面，相關資料僅依您的設定傳輸至您指定的服務。", "存儲地點：本應用的課表、課程、時間段與外觀設定全部預設存儲於您的設備本地，不上傳至開發者伺服器。若您主動開啟 WebDAV 雲同步或使用自定義 AI 接口，相關數據僅依您的配置傳輸至您指定的服務。", "保存場所：時間割、授業、時限、外観設定などのデータはすべて既定でお使いの端末内に保存され、開発者側のサーバーへは送信されません。WebDAV 同期やカスタム AI エンドポイントを有効にした場合のみ、ご指定の送信先へ送信されます。", th = "สถานที่จัดเก็บ: ข้อมูลตารางเรียน รายวิชา เวลาเรียน และการตั้งค่าความสวยงามทั้งหมดจะถูกจัดเก็บไว้ในอุปกรณ์ของท่านโดยค่าเริ่มต้น และไม่มีการอัปโหลดไปยังเซิร์ฟเวอร์ของผู้พัฒนา หากท่านเปิดใช้ซิงก์คลาวด์ WebDAV หรือตั้งค่า AI API ด้วยตนเอง ข้อมูลจะถูกส่งไปยังปลายทางที่ท่านกำหนดเท่านั้น"),
                    L("存储期限：课表等核心数据存储于您的设备本地，由您自行控制与删除；位置坐标仅用于单次 Open-Meteo 天气查询并在本地缓存天气快照。", "Retention period: core data such as your timetable is stored locally on your device and remains under your control to edit or delete; location coordinates are used only for on-demand Open-Meteo weather queries while weather snapshots are cached locally.", "儲存期限：課表等核心資料儲存於您的裝置本地，由您自行控制與刪除；位置座標僅用於單次 Open-Meteo 天氣查詢並在本地快取天氣快照。", "存儲期限：課表等核心數據存儲於您的設備本地，由您自行控制與刪除；位置座標僅用於單次 Open-Meteo 天氣查詢並在本地緩存天氣快照。", "保存期間：時間割などのコアデータはお使いの端末内に保存され、お客様自身が編集・削除できます。位置座標は都度の Open-Meteo 天気照会にのみ使用され、天気スナップショットのみ端末内にキャッシュされます。", th = "ระยะเวลาการจัดเก็บ: ข้อมูลหลัก เช่น ตารางเรียนของท่านจะถูกจัดเก็บไว้ในอุปกรณ์และอยู่ภายใต้การควบคุมของท่านในการแก้ไขหรือลบ ส่วนพิกัดตำแหน่งใช้สำหรับสอบถามสภาพอากาศจาก Open-Meteo ตามคำขอ และแคชผลสภาพอากาศไว้ในเครื่องเท่านั้น"),
                    L("安全措施：我们采用访问控制、传输与存储加密（在支持的链路上）等合理可行的安全措施保护信息安全，并限制内部人员对数据的访问。但请您理解，任何技术手段都无法保证绝对安全，请妥善保管您的设备与账户信息。", "Security measures: we adopt reasonably practicable security measures — such as access control and encryption of transmission and storage (on supported links) — to protect information security, and we restrict internal personnel's access to data. Please understand, however, that no technical measure can guarantee absolute security, so please keep your device and account information safe.", "安全措施：我們採用訪問控制、傳輸與儲存加密（在支援的鏈路上）等合理可行的安全措施保護資訊安全，並限制內部人員對資料的訪問。但請您理解，任何技術手段都無法保證絕對安全，請妥善保管您的裝置與賬戶資訊。", "安全措施：我們採用訪問控制、傳輸與存儲加密（在支持的鏈路上）等合理可行的安全措施保護資訊安全，並限制內部人員對數據的訪問。但請您理解，任何技術手段都無法保證絕對安全，請妥善保管您的設備與賬户資訊。", "セキュリティ対策：アクセス制御、通信・保存時の暗号化（対応している経路に限る）など、合理的に実行可能な対策を講じて情報の安全性を守り、社内担当者のデータアクセスを制限しています。ただし、いかなる技術的手段でも絶対的な安全を保証することはできませんので、デバイスとアカウント情報は大切に管理してください。", th = "มาตรการความปลอดภัย: เราใช้มาตรการความปลอดภัยที่เหมาะสมและปฏิบัติได้จริง เช่น การควบคุมการเข้าถึง และการเข้ารหัสการรับส่งและการจัดเก็บ (บนลิงก์ที่รองรับ) เพื่อปกป้องความปลอดภัยของข้อมูล รวมถึงจำกัดการเข้าถึงข้อมูลของบุคลากรภายใน อย่างไรก็ตาม โปรดเข้าใจว่าไม่มีมาตรการทางเทคนิคใดที่รับประกันความปลอดภัยได้สมบูรณ์ 100% โปรดเก็บรักษาอุปกรณ์และข้อมูลบัญชีของคุณให้ปลอดภัย"),
                )
            ),
        )
    ),
    PolicySection(
        title = L("七、信息的共享、转让与公开披露", "7. Sharing, Transfer, and Public Disclosure of Information", "七、資訊的共享、轉讓與公開披露", "七、資訊的共享、轉讓與公開披露", "7. 情報の共有・譲渡・公表", th = "7. การแบ่งปัน การโอนย้าย และการเปิดเผยข้อมูลต่อสาธารณะ"),
        blocks = listOf(
            PolicyBlock.Bullets(
                listOf(
                    L("共享：除为实现本政策所述功能所必需（如天气查询向天气服务商发送坐标、云同步向您指定的 WebDAV 服务上传数据）外，我们不会向任何第三方共享您的信息。", "Sharing: except where necessary to deliver the features described in this policy (for example, sending coordinates to the weather service provider for weather queries, or uploading data to the WebDAV service you designate for cloud sync), we do not share your information with any third party.", "共享：除為實現本政策所述功能所必需（如天氣查詢向天氣服務商傳送座標、雲同步向您指定的 WebDAV 服務上傳資料）外，我們不會向任何第三方共享您的資訊。", "共享：除為實現本政策所述功能所必需（如天氣查詢向天氣服務商發送座標、雲同步向您指定的 WebDAV 服務上傳數據）外，我們不會向任何第三方共享您的資訊。", "共有：本ポリシーに記載された機能を実現するために必要な場合（例：天気検索のために気象サービス事業者へ座標を送信する、クラウド同期のためにご指定の WebDAV サービスへデータをアップロードする）を除き、お客様の情報を第三者と共有することはありません。", th = "การแบ่งปัน: ยกเว้นกรณีที่จำเป็นต่อการให้บริการฟีเจอร์ตามที่ระบุในนโยบายนี้ (เช่น การส่งพิกัดไปยังผู้ให้บริการสภาพอากาศเพื่อสอบถามสภาพอากาศ หรือการอัปโหลดข้อมูลไปยังบริการ WebDAV ที่คุณกำหนดเพื่อซิงก์คลาวด์) เราจะไม่แบ่งปันข้อมูลของคุณกับบุคคลที่สามใด ๆ"),
                    L("转让：我们不会将您的信息转让给任何公司、组织或个人。", "Transfer: we do not transfer your information to any company, organization, or individual.", "轉讓：我們不會將您的資訊轉讓給任何公司、組織或個人。", "轉讓：我們不會將您的資訊轉讓給任何公司、組織或個人。", "譲渡：お客様の情報をいかなる企業、組織、個人にも譲渡しません。", th = "การโอนย้าย: เราจะไม่โอนย้ายข้อมูลของคุณให้แก่บริษัท องค์กร หรือบุคคลใด ๆ"),
                    L("公开披露：我们不会公开披露您的信息。仅在法律法规要求、司法机关或行政机关依法提出要求时，我们才可能依法提供必要的信息。", "Public disclosure: we do not publicly disclose your information. Only where laws and regulations so require, or where judicial or administrative authorities make a lawful request, may we provide the necessary information in accordance with the law.", "公開披露：我們不會公開披露您的資訊。僅在法律法規要求、司法機關或行政機關依法提出要求時，我們才可能依法提供必要的資訊。", "公開披露：我們不會公開披露您的資訊。僅在法律法規要求、司法機關或行政機關依法提出要求時，我們才可能依法提供必要的資訊。", "公表：当社はお客様の情報を公表しません。法令の定めがある場合、または司法機関・行政機関から法に基づく要請があった場合に限り、必要な情報を法に従って提供することがあります。", th = "การเปิดเผยต่อสาธารณะ: เราจะไม่เปิดเผยข้อมูลของคุณต่อสาธารณะ เราอาจให้ข้อมูลที่จำเป็นตามกฎหมายเฉพาะในกรณีที่กฎหมายและข้อบังคับกำหนด หรือเมื่อหน่วยงานตุลาการหรือหน่วยงานปกครองมีคำร้องขอโดยชอบด้วยกฎหมายเท่านั้น"),
                )
            ),
        )
    ),
    PolicySection(
        title = L("八、您的权利", "8. Your Rights", "八、您的權利", "八、您的權利", "8. あなたの権利", th = "8. สิทธิของคุณ"),
        blocks = listOf(
            PolicyBlock.Para(
                L("在个人信息处理活动中，您依法享有以下权利，我们为您提供了实现途径：", "In personal information processing activities, you enjoy the following rights under the law, and we provide the means for you to exercise them:", "在個人資訊處理活動中，您依法享有以下權利，我們為您提供了實現途徑：", "在個人資訊處理活動中，您依法享有以下權利，我們為您提供了實現途徑：", "個人情報の取り扱いにおいて、法令に基づき以下の権利を有しており、その行使方法をご用意しています：", th = "ในการดำเนินกิจกรรมประมวลผลข้อมูลส่วนบุคคล คุณมีสิทธิตามกฎหมายดังต่อไปนี้ และเราได้จัดเตรียมช่องทางให้คุณใช้สิทธิไว้แล้ว:")
            ),
            PolicyBlock.Bullets(
                listOf(
                    L("查阅与更正：您的课程表等数据均可在本应用内直接查看、编辑和修改。", "Access and correction: your timetable and other data can be viewed, edited, and modified directly within the App.", "查閱與更正：您的課程表等資料均可在本應用內直接檢視、編輯和修改。", "查閲與更正：您的課程表等數據均可在本應用內直接查看、編輯和修改。", "閲覧と訂正：お客様の時間割などのデータは、本アプリ内で直接閲覧・編集・修正できます。", th = "การเข้าถึงและแก้ไข: คุณสามารถดู แก้ไข และปรับปรุงตารางเรียนและข้อมูลอื่น ๆ ของคุณได้โดยตรงภายในแอป"),
                    L("删除：您可在应用内删除课程、课表及本地备份数据；卸载本应用将删除设备本地存储的全部数据，但 iOS 系统钥匙串中的设备标识可能保留。", "Deletion: you can delete courses, timetables, and local backup data within the App; uninstalling the App deletes all data stored locally on the device, but the device identifier in the iOS system Keychain may remain.", "刪除：您可在應用內刪除課程、課表及本地備份資料；解除安裝本應用將刪除裝置本地儲存的全部資料，但 iOS 系統鑰匙串中的裝置標識可能保留。", "刪除：您可在應用內刪除課程、課表及本地備份數據；卸載本應用將刪除設備本地存儲的全部數據，但 iOS 系統鑰匙串中的設備標識可能保留。", "削除について：アプリ内で授業、時間割、ローカルバックアップデータを削除できます。アプリをアンインストールすると、端末内のローカルストレージに保存されたすべてのデータが削除されますが、iOS システムのキーチェーンに保存された端末識別子は残る場合があります。", th = "การลบ: คุณสามารถลบรายวิชา ตารางเรียน และข้อมูลสำรองในเครื่องได้ภายในแอป การถอนการติดตั้งแอปจะลบข้อมูลทั้งหมดที่จัดเก็บไว้ในเครื่อง แต่ตัวระบุอุปกรณ์ใน Keychain ของระบบ iOS อาจยังคงอยู่"),
                    L("撤回授权：您可随时在系统「设置 - 应用 - Nexio 课程表 - 权限」中关闭定位、通知等权限，或在应用内关闭天气、云同步等功能；也可在「关于」页点击「撤回同意」。", "Withdrawal of consent: you can turn off permissions such as location and notifications at any time under the system's “Settings - Apps - Nexio Schedule - Permissions”, or disable features such as weather and cloud sync within the App; you can also tap “Withdraw consent” on the “About” page.", "撤回授權：您可隨時在系統「設定 - 應用 - Nexio 課程表 - 權限」中關閉定位、通知等權限，或在應用內關閉天氣、雲同步等功能；也可在「關於」頁點選「撤回同意」。", "撤回授權：您可隨時在系統「設定 - 應用 - Nexio 課程表 - 權限」中關閉定位、通知等權限，或在應用內關閉天氣、雲同步等功能；也可在「關於」頁點擊「撤回同意」。", "同意の撤回：位置情報や通知などの権限は、システムの「設定 - アプリ - Nexio 時間割 - 権限」でいつでもオフにできます。アプリ内で天気やクラウド同期などの機能をオフにすることもできます。「概要」ページの「同意を撤回する」をタップしても構いません。", th = "การถอนความยินยอม: คุณสามารถปิดสิทธิ์ เช่น ตำแหน่งและการแจ้งเตือนได้ตลอดเวลาที่ \"ตั้งค่า - แอป - Nexio Schedule - สิทธิ์\" ของระบบ หรือปิดฟีเจอร์ เช่น สภาพอากาศและซิงก์คลาวด์ภายในแอป อีกทั้งยังสามารถแตะ \"ถอนความยินยอม\" ได้ที่หน้า \"เกี่ยวกับ\""),
                    L("本地数据清理：本应用无账号体系，所有课表与设置数据均保存在设备本地，您随时可以在应用内删除或卸载应用以清除全部本地数据。", "Local data removal: the App has no account system, and all timetable and settings data remain on your device. You can delete them in the App or uninstall the App at any time to remove all local data.", "本地資料清理：本應用無賬號體系，所有課表與設定資料均儲存在裝置本地，您隨時可在應用內刪除或解除安裝應用以清除全部本地資料。", "本地數據清理：本應用無賬户體系，所有課表與設置數據均保存在設備本地，您隨時可以在應用內刪除或卸載應用以清除全部本地數據。", "ローカルデータの削除：本アプリにはアカウント制度がなく、すべての時間割と設定データは端末内に保存されています。アプリ内で削除するか、アプリをアンインストールすることでいつでも削除できます。", th = "การลบข้อมูลในเครื่อง: แอปนี้ไม่มีระบบบัญชีผู้ใช้ ข้อมูลตารางเรียนและการตั้งค่าทั้งหมดถูกจัดเก็บไว้ในอุปกรณ์ของท่าน ท่านสามารถลบข้อมูลในแอป หรือถอนการติดตั้งแอปได้ทุกเมื่อเพื่อล้างข้อมูลทั้งหมดออกจากเครื่อง"),
                )
            ),
        )
    ),
    PolicySection(
        title = L("九、未成年人保护", "9. Protection of Minors", "九、未成年人保護", "九、未成年人保護", "9. 未成年者の保護", th = "9. การคุ้มครองผู้เยาว์"),
        blocks = listOf(
            PolicyBlock.Para(
                L("本应用主要面向高校学生等用户群体。若您是未满 14 周岁的未成年人，请务必在您的父母或其他监护人的指导下阅读本政策并决定是否使用本应用；若您是未成年人的监护人，请在未成年人使用本应用前向其说明本政策内容。我们不会主动收集未成年人的个人信息，如发现相关情况，我们将及时删除。", "The App is primarily intended for users such as college and university students. If you are a minor under the age of 14, please be sure to read this policy and decide whether to use the App under the guidance of your parents or other guardian; if you are the guardian of a minor, please explain this policy to them before they use the App. We do not proactively collect personal information from minors, and if we become aware of any such case, we will delete it promptly.", "本應用主要面向高校學生等使用者群體。若您是未滿 14 週歲的未成年人，請務必在您的父母或其他監護人的指導下閱讀本政策並決定是否使用本應用；若您是未成年人的監護人，請在未成年人使用本應用前向其說明本政策內容。我們不會主動收集未成年人的個人資訊，如發現相關情況，我們將及時刪除。", "本應用主要面向高校學生等用戶群體。若您是未滿 14 週歲的未成年人，請務必在您的父母或其他監護人的指導下閲讀本政策並決定是否使用本應用；若您是未成年人的監護人，請在未成年人使用本應用前向其說明本政策內容。我們不會主動收集未成年人的個人資訊，如發現相關情況，我們將及時刪除。", "本アプリは主に大学生などのユーザーを対象としています。14 歳未満の未成年の方は、必ず保護者または他の後見人の指導のもとで本ポリシーを読み、本アプリの利用可否を判断してください。未成年の保護者の方は、未成年の方が本アプリを使用する前に、本ポリシーの内容を説明してください。私たちは未成年の個人情報を積極的に収集することはありません。該当情報を発見した場合は、速やかに削除します。", th = "แอปนี้มุ่งเน้นสำหรับผู้ใช้งาน เช่น นักเรียนและนักศึกษาเป็นหลัก หากคุณเป็นผู้เยาว์ที่มีอายุต่ำกว่า 14 ปี โปรดอ่านนโยบายนี้และตัดสินใจว่าจะใช้แอปนี้หรือไม่ภายใต้การดูแลของผู้ปกครองหรือผู้ดูแลตามกฎหมาย หากคุณเป็นผู้ปกครองของผู้เยาว์ โปรดอธิบายเนื้อหาของนโยบายนี้ให้ผู้เยาว์ทราบก่อนเริ่มใช้งาน เราไม่เก็บรวบรวมข้อมูลส่วนบุคคลจากผู้เยาว์โดยเจตนา และหากพบกรณีดังกล่าว เราจะดำเนินการลบทันที")
            ),
        )
    ),
    PolicySection(
        title = L("十、本政策的更新", "10. Updates to This Policy", "十、本政策的更新", "十、本政策的更新", "10. 本ポリシーの更新", th = "10. การอัปเดตนโยบายนี้"),
        blocks = listOf(
            PolicyBlock.Para(
                L("我们可能会根据法律法规变化或业务调整适时更新本政策。更新后，我们会在本页面发布最新版本并更新「更新日期」。发生重大变更（收集范围、权限、第三方服务等实质变化）时，我们会在您下次启动时重新展示隐私政策同意页面，需您明确同意后方可继续使用；若您不同意，请停止使用并卸载本应用。", "We may update this policy from time to time in response to changes in laws and regulations or adjustments to our operations. After each update, we will publish the latest version on this page and refresh the “Last updated” date. In the event of material changes (substantive changes to what we collect, the permissions we request, or the third-party services we use), we will present the privacy consent screen again the next time you launch the App, and you must give explicit consent before continuing to use it; if you do not agree, please stop using and uninstall the App.", "我們可能會根據法律法規變化或業務調整適時更新本政策。更新後，我們會在本頁面釋出最新版本並更新「更新日期」。發生重大變更（收集範圍、權限、第三方服務等實質變化）時，我們會在您下次啟動時重新展示隱私政策同意頁面，需您明確同意後方可繼續使用；若您不同意，請停止使用並解除安裝本應用。", "我們可能會根據法律法規變化或業務調整適時更新本政策。更新後，我們會在本頁面發佈最新版本並更新「更新日期」。發生重大變更（收集範圍、權限、第三方服務等實質變化）時，我們會在您下次啟動時重新展示隱私政策同意頁面，需您明確同意後方可繼續使用；若您不同意，請停止使用並卸載本應用。", "法令や運用方針の変更などに伴い、本ポリシーを随時更新する場合があります。更新後は最新版を本ページに掲載し、「更新日」を改定します。重大な変更（収集範囲、権限、第三者サービスなどの実質的な変更）があった場合、次回起動時にプライバシー政策への同意画面を再表示し、明示的な同意をいただいたうえでご利用継続となります。同意いただけない場合は、ご利用を中止しアプリをアンインストールしてください。", th = "เราอาจปรับปรุงนโยบายนี้เป็นระยะตามการเปลี่ยนแปลงของกฎหมายและข้อบังคับ หรือการปรับเปลี่ยนการดำเนินงาน หลังจากอัปเดตแล้ว เราจะเผยแพร่เวอร์ชันล่าสุดในหน้านี้พร้อมปรับปรุงวันที่ \"อัปเดตล่าสุด\" หากมีการเปลี่ยนแปลงที่เป็นสาระสำคัญ (การเปลี่ยนแปลงสำคัญในขอบเขตข้อมูลที่เก็บ สิทธิ์ที่ขอ หรือบริการของบุคคลที่สาม) เราจะแสดงหน้าจอขอความยินยอมนโยบายความเป็นส่วนตัวอีกครั้งเมื่อคุณเปิดแอปครั้งถัดไป และคุณต้องให้ความยินยอมอย่างชัดแจ้งก่อนจึงจะใช้งานต่อได้ หากคุณไม่เห็นด้วย โปรดหยุดใช้งานและถอนการติดตั้งแอป")
            ),
            PolicyBlock.Sub(L("本次更新（泰国及全球版 v2.1.1-th）", "Changes in this edition (Thai & Global v2.1.1-th)", "本次更新（泰國及全球版 v2.1.1-th）", "本次更新（泰國及全球版 v2.1.1-th）", "今回の更新（タイ・グローバル版 v2.1.1-th）", th = "การเปลี่ยนแปลงในเวอร์ชันนี้ (เวอร์ชันไทยและสากล v2.1.1-th)")),
            PolicyBlock.Bullets(
                listOf(
                    L("移除中国大陆专属后端与数据源，全面切换为本地存储优先架构；", "Removed China-specific backends and data services in favor of a local-first Thai & Global architecture;", "移除中國大陸專屬後端與資料服務，全面切換為本地儲存優先架構；", "移除中國大陸專屬後端與數據服務，全面切換為本地存儲優先架構；", "中国本土向け専用バックエンドとデータソースを削除し、ローカルファーストな構成へ全面移行しました；", th = "นำแบ็กเอนด์และแหล่งข้อมูลเฉพาะของจีนออกทั้งหมด และปรับสถาปัตยกรรมให้เน้นจัดเก็บข้อมูลในอุปกรณ์เป็นหลัก;"),
                    L("天气与空气质量数据源统一为 Open-Meteo，公共节假日数据采用 Nager.Date（泰国及全球）；", "Unified weather & air quality on Open-Meteo and public holidays on Nager.Date (Thai & Global);", "天氣與空氣品質資料來源統一為 Open-Meteo，公共節假日資料採用 Nager.Date（泰國及全球）；", "天氣與空氣質素數據源統一為 Open-Meteo，公共節假日數據採用 Nager.Date（泰國及全球）；", "天気・大気質は Open-Meteo、祝日は Nager.Date（タイ・グローバル）へ統一しました；", th = "ปรับแหล่งข้อมูลสภาพอากาศและคุณภาพอากาศเป็น Open-Meteo และวันหยุดนักขัตฤกษ์เป็น Nager.Date (ไทยและสากล);"),
                    L("应用更新检测指向 GitHub Releases（BallTH24/NexioSchedule），包名调整为 com.haooz.chedule.th。", "Updated the release checker to GitHub Releases (BallTH24/NexioSchedule) with package ID com.haooz.chedule.th.", "應用更新檢測指向 GitHub Releases（BallTH24/NexioSchedule），包名調整為 com.haooz.chedule.th。", "應用更新檢測指向 GitHub Releases（BallTH24/NexioSchedule），包名調整為 com.haooz.chedule.th。", "アプリ更新チェック先を GitHub Releases（BallTH24/NexioSchedule）に変更し、パッケージ名を com.haooz.chedule.th としました。", th = "เปลี่ยนปลายทางตรวจสอบอัปเดตเป็น GitHub Releases (BallTH24/NexioSchedule) และใช้รหัสแพ็กเกจ com.haooz.chedule.th"),
                )
            ),
        )
    ),
    PolicySection(
        title = L("十一、联系我们", "11. Contact Us", "十一、聯絡我們", "十一、聯繫我們", "11. お問い合わせ", th = "11. ติดต่อเรา"),
        blocks = listOf(
            PolicyBlock.Para(
                L("如您对本政策有任何疑问、意见、建议或投诉，可通过以下方式与我们联系，我们将在收到后尽快处理：", "If you have any questions, comments, suggestions, or complaints about this policy, please contact us through the channels below, and we will handle your message as soon as possible after receiving it:", "如您對本政策有任何疑問、意見、建議或投訴，可通過以下方式與我們聯絡，我們將在收到後儘快處理：", "如您對本政策有任何疑問、意見、建議或投訴，可通過以下方式與我們聯繫，我們將在收到後儘快處理：", "本ポリシーについてご質問、ご意見、ご提案、ご苦情がある場合は、以下の方法でお問い合わせください。受け取り次第、できるだけ早く対応いたします。", th = "หากคุณมีคำถาม ความคิดเห็น ข้อเสนอแนะ หรือข้อร้องเรียนเกี่ยวกับนโยบายนี้ โปรดติดต่อเราผ่านช่องทางด้านล่าง และเราจะดำเนินการตอบกลับโดยเร็วที่สุดหลังจากได้รับข้อความของคุณ:")
            ),
            PolicyBlock.Bullets(
                listOf(
                    L("维护者：Chitsanuphong Thongyingmak (BallTH24)", "Maintainer: Chitsanuphong Thongyingmak (BallTH24)", "維護者：Chitsanuphong Thongyingmak (BallTH24)", "維護者：Chitsanuphong Thongyingmak (BallTH24)", "メンテナー：Chitsanuphong Thongyingmak (BallTH24)", th = "ผู้ดูแลเวอร์ชันไทยและสากล: Chitsanuphong Thongyingmak (BallTH24)"),
                    L("开源仓库与反馈：github.com/BallTH24/NexioSchedule", "Open-source repository & Issues: github.com/BallTH24/NexioSchedule", "開源倉庫與回饋：github.com/BallTH24/NexioSchedule", "開源倉庫與反饋：github.com/BallTH24/NexioSchedule", "オープンソースリポジトリ：github.com/BallTH24/NexioSchedule", th = "คลังซอร์สโค้ดโอเพนซอร์สและแจ้งปัญหา: github.com/BallTH24/NexioSchedule"),
                    L("Instagram：@ball_dev_", "Instagram: @ball_dev_", "Instagram：@ball_dev_", "Instagram：@ball_dev_", "Instagram：@ball_dev_", th = "Instagram: @ball_dev_"),
                )
            ),
        )
    ),
)

@Composable
fun PrivacyPolicyScreen(
    scrollBehavior: SharedScrollBehavior? = null,
) {

    val listState = rememberLazyListState()
    val isTablet = screenWidthDp() >= 600
    // 平板按屏宽在 20~128dp 间线性放大：600dp 屏=20dp，1200dp 及以上封顶 128dp
    val tabletHorizontalPadding = if (isTablet) {
        val widthDp = screenWidthDp()
        ((widthDp - 600).coerceIn(0, 600) / 600f * 108 + 20).dp
    } else 16.dp

    Scaffold(
        topBar = {}
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .scrollEdge(listState, scrollBehavior)
                    .scrollEndHaptic(
                        hapticFeedbackType = HapticFeedbackType.TextHandleMove
                    )
                    .collapsibleTopInset(scrollBehavior)
                    .then(
                        scrollBehavior?.let { Modifier.nestedScroll(it.nestedScrollConnection) }
                            ?: Modifier
                    ),
                contentPadding = PaddingValues(
                    start = tabletHorizontalPadding,
                    end = tabletHorizontalPadding,
                    top = paddingValues.calculateTopPadding() +
                        CollapsibleTopAppBarDefaults.CollapsedHeight +
                        pageTopExtra(isTablet, hasSmallTitle = false),
                    bottom = 60.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Column(modifier = Modifier.fillMaxWidth().padding(start = 14.dp, bottom = 8.dp)) {
                        Text(
                            text = L("Nexio 课程表 隐私政策", "Nexio Schedule Privacy Policy", "Nexio 課程表 隱私政策", "Nexio 課程表 隱私政策", "Nexio 時間割 プライバシーポリシー", th = "นโยบายความเป็นส่วนตัว Nexio Schedule")(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NexioTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = L("生效日期：2026 年 10 月 2 日\n更新日期：2026 年 11 月 16 日", "Effective date: October 2, 2026\nLast updated: November 16, 2026", "生效日期：2026 年 10 月 2 日\n更新日期：2026 年 11 月 16 日", "生效日期：2026 年 10 月 2 日\n更新日期：2026 年 11 月 16 日", "施行日：2026 年 10 月 2 日\n更新日：2026 年 11 月 16 日", th = "วันที่มีผลบังคับใช้: 2 ตุลาคม 2026\nอัปเดตล่าสุด: 16 พฤศจิกายน 2026")(),
                            fontSize = 13.sp,
                            color = NexioTheme.colorScheme.onSurfaceVariantActions
                        )
                    }
                }

                itemsIndexed(POLICY_SECTIONS, key = { index, _ -> "policy_section_$index" }) { _, section ->
                    PolicySectionCard(section)
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = L("本政策自 2026 年 10 月 2 日起生效，最近更新于 2026 年 11 月 15 日 · Nexio 课程表", "This policy is effective as of October 2, 2026 and was last updated on November 15, 2026 · Nexio Schedule", "本政策自 2026 年 10 月 2 日起生效，最近更新於 2026 年 11 月 15 日 · Nexio 課程表", "本政策自 2026 年 10 月 2 日起生效，最近更新於 2026 年 11 月 15 日 · Nexio 課程表", "本ポリシーは2026年10月2日から施行され、最終更新日は2026年11月15日です · Nexio 時間割", th = "นโยบายนี้มีผลบังคับใช้ตั้งแต่วันที่ 2 ตุลาคม 2026 และอัปเดตล่าสุดเมื่อวันที่ 15 พฤศจิกายน 2026 · Nexio Schedule")(),
                            fontSize = 12.sp,
                            color = NexioTheme.colorScheme.onSurfaceVariantActions,
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun PolicySectionCard(section: PolicySection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        insideMargin = PaddingValues(0.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 10.dp)) {
            Text(
                text = section.title(),
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexioTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(17.dp))
            section.blocks.forEach { block ->
                PolicyBlockView(block)
            }
        }
    }
}

@Composable
internal fun PolicyBlockView(block: PolicyBlock) {
    when (block) {
        is PolicyBlock.Para -> {
            Text(
                text = block.text(),
                fontSize = 14.sp,
                lineHeight = 23.sp,
                color = NexioTheme.colorScheme.onSurfaceVariantActions
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        is PolicyBlock.Sub -> {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = block.text(),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = NexioTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        is PolicyBlock.Bullets -> {
            block.items.forEach { item ->
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
                    Box(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .width(5.dp)
                            .height(5.dp)
                            .background(
                                NexioTheme.colorScheme.primary,
                                RoundedCornerShape(2.5f.dp)
                            )
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = item(),
                        fontSize = 14.sp,
                        lineHeight = 23.sp,
                        color = NexioTheme.colorScheme.onSurfaceVariantActions
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        is PolicyBlock.Note -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        NexioTheme.colorScheme.primary.copy(alpha = 0.08f),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = block.text(),
                    fontSize = 13.sp,
                    lineHeight = 22.sp,
                    color = NexioTheme.colorScheme.onSurfaceVariantActions
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        is PolicyBlock.Table -> {
            PolicyTable(block.rows)
        }

        is PolicyBlock.Code -> {
            Text(
                text = block.text,
                fontSize = 12.sp,
                lineHeight = 20.sp,
                fontFamily = FontFamily.Monospace,
                color = NexioTheme.colorScheme.onSurfaceVariantActions,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        NexioTheme.colorScheme.primary.copy(alpha = 0.08f),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(14.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        is PolicyBlock.Raw -> {
            Text(
                text = block.text,
                fontSize = 14.sp,
                lineHeight = 23.sp,
                color = NexioTheme.colorScheme.onSurfaceVariantActions
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun PolicyTable(rows: List<List<L10n>>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        rows.forEachIndexed { index, row ->
            if (index > 0) {
                Spacer(modifier = Modifier.height(16.dp))
            } else {
                Spacer(modifier = Modifier.height(4.dp))
            }
            Column(modifier = Modifier.fillMaxWidth()) {
                // 第一列：权限 / 服务名
                Text(
                    text = row.getOrNull(0)?.invoke() ?: "",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = NexioTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                // 第二列：用途说明
                Text(
                    text = row.getOrNull(1)?.invoke() ?: "",
                    fontSize = 13.sp,
                    lineHeight = 21.sp,
                    color = NexioTheme.colorScheme.onSurfaceVariantActions
                )
                // 第三列：必需 / 可选（权限表）
                val third = row.getOrNull(2)
                if (third === TAG_REQUIRED || third === TAG_OPTIONAL) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = third.invoke(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (third === TAG_REQUIRED) NexioTheme.colorScheme.primary
                        else NexioTheme.colorScheme.onSurfaceVariantActions
                    )
                }
            }
            if (index < rows.lastIndex) {
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}