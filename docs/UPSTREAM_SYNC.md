# การซิงก์ Upstream และจัดการชั้นภาษา (i18n Overlay Architecture)

Fork นี้แยกข้อความแปลภาษาไทยออกจากไฟล์ `*Str.kt` ต้นฉบับของ `HaoZai000/NexioSchedule` เพื่อให้ `git merge upstream/master` เกิด Conflict น้อยที่สุด

## โครงสร้างชั้นภาษา (i18n Layer)

- **ข้อความต้นฉบับ (`upstream`):** `ui-shared/.../i18n/*Str.kt`, `androidApp/.../i18n/*Str.kt`, `desktopApp/.../i18n/*Str.kt` คงรูปตรงกับต้นทาง (มีเฉพาะส่วนเพิ่มภาษาไทยขนาดเล็กใน `CommonStr.kt`, `OnboardingStr.kt`, `AgendaStr.kt`)
- **ตารางคำแปลภาษาไทยแบบแยกชั้น:** [ThaiCatalog.kt](file:///Volumes/UGREEN%20M.2/Dev/NexioSchedule/ui-shared/src/commonMain/kotlin/com/haooz/chedule/i18n/th/ThaiCatalog.kt) และ `ThaiCatalogPart1..4.kt` เก็บคู่ `(zh, en) -> th` ทั้งหมด
- **ตัวดึงข้อความกลาง:** [L10n.kt](file:///Volumes/UGREEN%20M.2/Dev/NexioSchedule/ui-shared/src/commonMain/kotlin/com/haooz/chedule/i18n/L10n.kt) ใช้ `explicitTh` หากระบุไว้ มิฉะนั้นจะเปิดดูจาก `ThaiCatalog.lookup(zh, en)` และ fallback เป็น `en` อัตโนมัติ

## ขั้นตอนดึงอัปเดตจาก Upstream (`HaoZai000/NexioSchedule`)

```bash
git fetch upstream
git merge upstream/master
```

หลัง merge เสร็จ ให้รันสคริปต์ตรวจคำแปลขาดตกและ Placeholder (`%s`, `%d`):

```bash
python3 tools/check_i18n_sync.py --strict
```

หาก upstream เพิ่มสตริงใหม่หรือแก้ข้อความเดิม สคริปต์จะพิมพ์บรรทัด `MISSING [...]` ออกมา ให้นำไปเติมใน `ui-shared/src/commonMain/kotlin/com/haooz/chedule/i18n/th/ThaiCatalogPart4.kt`

## ทดสอบและสร้าง APK คู่ขนาน (`com.haooz.chedule.th`)

```bash
JAVA_HOME="/opt/homebrew/opt/openjdk/libexec/openjdk.jdk/Contents/Home" \
GRADLE_USER_HOME="/Volumes/UGREEN M.2/Dev/.gradle" \
ANDROID_HOME="/Volumes/UGREEN M.2/Dev/android-sdk" \
./gradlew :core:jvmTest :ui-shared:jvmTest :androidApp:testDebugUnitTest :androidApp:assembleRelease --no-daemon
```
