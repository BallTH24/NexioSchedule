package com.haooz.chedule.ui.utils

import android.content.Context
import com.haooz.chedule.data.platform.UpdateCheckResult
import com.haooz.chedule.data.platform.UpdateController
import com.haooz.chedule.data.platform.UpdateRelease
import com.haooz.chedule.data.storage.AppStorage
import com.haooz.chedule.i18n.CommonStr

/** Store flavor (Xiaomi GetApps): disables GitHub update checks and APK download/install; opens app store instead. */
internal fun createAppUpdateController(context: Context): UpdateController =
    StoreOnlyUpdateController(context)

private class StoreOnlyUpdateController(private val context: Context) : UpdateController {

    init {
        // Prevent any stale cached GitHub update flag from popping an update dialog on store builds.
        AppStorage.store("update_settings").edit {
            putBoolean("has_update", false)
        }
    }

    override val currentVersion: String
        get() = try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: CommonStr.unknown()
        } catch (_: Exception) {
            CommonStr.unknown()
        }

    override fun checkForUpdate(source: String, channel: String): Pair<Boolean, UpdateRelease?> =
        Pair(false, null)

    override fun checkForUpdateResult(source: String, channel: String): UpdateCheckResult =
        UpdateCheckResult.Error("disabled_in_store_build")

    override fun persistRelease(release: UpdateRelease) {}

    override fun rememberApkDigest(tag: String, sha256: String?, sizeBytes: Long?) {}

    override fun rememberedApkSha256(tag: String): String? = null

    override fun rememberedApkSize(tag: String): Long? = null

    override fun hasValidApk(tag: String): Boolean = false

    override fun localApkPath(tag: String): String = ""

    override fun cleanOldApks(keepTag: String?) {}

    override fun resolveApkUrl(tag: String, source: String, channel: String): String? = null

    override suspend fun downloadApk(
        apkUrl: String,
        tag: String,
        onProgress: suspend (Float) -> Unit,
    ): String {
        throw UnsupportedOperationException("Updates are managed through the app store.")
    }

    override fun installApk(
        apkPath: String,
        onInstallingChanged: (Boolean) -> Unit,
        onFinished: (() -> Unit)?,
    ) {
        onInstallingChanged(false)
        onFinished?.invoke()
    }

    override val canOpenAppStore: Boolean get() = true

    override fun openAppStore(): Boolean = StoreOpener.open(context, allowBrowserFallback = false)
}
