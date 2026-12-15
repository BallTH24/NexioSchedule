package com.haooz.chedule.i18n

/**
 * 首次启动引导文案。
 *
 * 中文取自小米开机引导（com.android.provision v17）的资源表原文，英文为对应翻译，
 * 保证与 HyperOS 引导页的措辞一致。
 */
object OnboardingStr {

    val back = L("返回", "Back", "返回", "返回", "戻る", th = "ย้อนกลับ")
    val next = L("继续", "Continue", "繼續", "繼續", "続ける", th = "ถัดไป")
    val start = L("开始使用", "Get started", "開始使用", "開始使用", "使い始める", th = "เริ่มต้นใช้งาน")

    // ---- 设置语言 ----
    val languageTitle = L("设置语言", "Set language", "設定語言", "設定語言", "言語を設定", th = "ตั้งค่าภาษา")
    val languageDesc = L("选择您要使用的语言", "Choose the language you want to use", "選擇您要使用的語言", "選擇您要使用的語言", "使用する言語を選択してください", th = "เลือกภาษาที่คุณต้องการใช้งาน")
    // 语言名一律用各自语言的原生写法：界面切到任何语言，这五项的写法都保持不变。
    val chinese = L("简体中文", "简体中文")
    val chineseTraditionalTw = L("繁體中文（台灣）", "繁體中文（台灣）")
    val chineseTraditionalHk = L("繁體中文（香港）", "繁體中文（香港）")
    val japanese = L("日本語", "日本語")
    val english = L("English", "English")
    val thai = L("ไทย", "ไทย")

    // ---- 协议与声明 ----
    val termsTitle = L("协议与声明", "Terms & Statements", "協議與聲明", "協議與聲明", "規約と声明", th = "ข้อตกลงและคำชี้แจง")
    val termsDesc = L(
        "您需要同意《Nexio课程表隐私政策》才可继续使用本应用，" +
            "我们将严格遵守相关法律法规和该政策以保护您的个人信息。",
        "You need to agree to the Nexio Schedule Privacy Policy before continuing. " +
            "We strictly follow applicable laws and this policy to protect your personal information.",
            zhTw = "您需要同意《Nexio課程表隱私權政策》才可繼續使用本應用，我們將嚴格遵守相關法律法規和該政策以保護您的個人資訊。",
            zhHk = "您需要同意《Nexio課程表私隱政策》才可繼續使用本應用，我們將嚴格遵守相關法律法規和該政策以保護您的個人資料。",
            ja = "続行するには『Nexio 時間割プライバシーポリシー』に同意する必要があります。当方は関連法令と本ポリシーを厳守し、お客様の個人情報を保護します。",
            th = "คุณจำเป็นต้องยอมรับนโยบายความเป็นส่วนตัวของ ตารางเรียน Nexio ก่อนใช้งานแอปต่อไป เราปฏิบัติตามกฎหมายที่เกี่ยวข้องและนโยบายนี้อย่างเคร่งครัดเพื่อคุ้มครองข้อมูลส่วนบุคคลของคุณ"
    )
    val agreeTerms = L("我已阅读并同意《Nexio课程表隐私政策》", "I have read and agree to the Nexio Schedule Privacy Policy", "我已閱讀並同意《Nexio課程表隱私權政策》", "我已閱讀並同意《Nexio課程表私隱政策》", "『Nexio 時間割プライバシーポリシー』を読み、同意しました", th = "ฉันได้อ่านและยอมรับนโยบายความเป็นส่วนตัวของ ตารางเรียน Nexio แล้ว")

    // ---- 基础设置 ----
    val basicTitle = L("基础设置", "Basic settings", "基礎設定", "基礎設定", "基本設定", th = "ตั้งค่าพื้นฐาน")
    val basicDesc = L("以下选项会作为应用的初始偏好，之后随时可以在设置里修改。", "The following options are your initial preferences. You can change them anytime in Settings.", "以下選項會作為應用程式的初始偏好，之後隨時可以在設定裡修改。", "以下選項會作為應用程式的初始偏好，之後隨時可以在設定裡修改。", "以下の項目はアプリの初期設定として使用されます。設定からいつでも変更できます。", th = "ตัวเลือกต่อไปนี้จะเป็นค่าเริ่มต้นของแอป และคุณสามารถแก้ไขได้ตลอดเวลาในการตั้งค่า")

    // ---- 完成页 ----
    // 完成页正文只有一句说明：标题位置留给与欢迎页同款的「Nexio课程表」字标，
    // 这条 title 只作为该步骤的语义标题，不参与渲染。
    val finishTitle = L("Nexio课程表", "Nexio Schedule", "Nexio課程表", "Nexio課程表", "Nexio 時間割", th = "ตารางเรียน Nexio")
    val finishDesc = L("设置已完成，开始安排你的课程吧。", "You're all set. Start planning your classes.", "設定已完成，開始安排你的課程吧。", "設定已完成，開始安排你的課程吧。", "設定が完了しました。授業の計画を始めましょう。", th = "ตั้งค่าเรียบร้อยแล้ว เริ่มวางแผนตารางเรียนของคุณได้เลย")
}
