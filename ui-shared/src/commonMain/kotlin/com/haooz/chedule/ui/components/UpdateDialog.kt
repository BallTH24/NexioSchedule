package com.haooz.chedule.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.haooz.chedule.data.platform.NexioLog
import com.haooz.chedule.data.platform.NoopUpdateController
import com.haooz.chedule.data.platform.UpdateCheckResult
import com.haooz.chedule.data.platform.UpdateController
import com.haooz.chedule.data.platform.applyUpdateCheckResult
import com.haooz.chedule.data.platform.ioDispatcher
import com.haooz.chedule.data.platform.isNewerVersion
import com.haooz.chedule.data.platform.shouldAutoCheckUpdate
import com.haooz.chedule.data.storage.AppStorage
import kotlin.time.Clock
import com.haooz.chedule.i18n.AboutStr
import com.haooz.chedule.ui.components.text.miuix.Text as Text
import com.haooz.chedule.ui.utils.isAppDarkTheme
import com.haooz.nexioui.button.Button
import com.haooz.nexioui.button.ButtonDefaults
import com.haooz.nexioui.button.FlatTextButton
import com.haooz.nexioui.overlaydialog.OverlayDialog
import com.haooz.nexioui.theme.NexioTheme
import com.haooz.softglass.shape.ContinuousRoundedRectangle
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

/**
 * 启动时的更新提示：每天检查一次，有新版本就弹一次窗。
 *
 * 弹窗只负责「要不要去更新」：左侧「忽略本次」记住该版本不再打扰，右侧「前往更新」跳到更新页，
 * 下载、进度与安装全部交给更新页底部的悬浮按钮，这里不再带货。
 */
@Composable
/** @param updateController 更新能力；桌面/iOS 用 [NoopUpdateController] */
fun UpdateDialog(
    updateController: UpdateController = NoopUpdateController,
    liquidGlassBackdrop: com.haooz.softglass.backdrop.GlassBackdrop? = null,
    /** Disabled entirely on store distribution builds (e.g. Xiaomi GetApps). */
    enabled: Boolean = true,
    /** Gate checks & dialog display until privacy consent and onboarding are completed. */
    canCheckAndShow: Boolean = true,
    /**
     * 显隐回传：主界面据此决定要不要挂顶栏/底栏那两层采样层（本弹窗自己管 show，
     * 外面读不到）。晚一帧无所谓——弹窗是淡入的，第一帧采样层还没就位看不出来。
     */
    onShowChanged: ((Boolean) -> Unit)? = null,
    /** 「前往更新」：路由到更新页。 */
    onGoToUpdate: () -> Unit = {},
) {
    val hapticFeedback = LocalHapticFeedback.current

    val updatePrefs = remember { AppStorage.store("update_settings") }
    var showUpdateDialog by remember { mutableStateOf(false) }
    LaunchedEffect(showUpdateDialog) { onShowChanged?.invoke(showUpdateDialog) }
    var updateTagName by remember { mutableStateOf("") }
    var updateBody by remember { mutableStateOf("") }

    fun updateChannel(): String = updatePrefs.getString("update_channel", "stable")

    fun downloadSource(): String = "github"

    val lifecycleOwner = LocalLifecycleOwner.current
    var startTick by remember { mutableIntStateOf(0) }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_START) startTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(enabled, canCheckAndShow, startTick) {
        if (!enabled || !canCheckAndShow) {
            showUpdateDialog = false
            return@LaunchedEffect
        }

        val autoCheck = updatePrefs.getBoolean("auto_check_update", true)
        val updateReminder = updatePrefs.getBoolean("update_reminder", true)
        val nowMs = Clock.System.now().toEpochMilliseconds()
        val lastCheckTs = updatePrefs.getLong("last_check_ts", 0L)

        if (autoCheck && shouldAutoCheckUpdate(lastCheckTs, nowMs)) {
            val channel = updateChannel()
            val source = downloadSource()
            val result = withContext(ioDispatcher) {
                try {
                    updateController.checkForUpdateResult(source, channel)
                } catch (e: Exception) {
                    NexioLog.e("UpdateDialog", AboutStr.checkUpdateFailed(), e)
                    UpdateCheckResult.Error(e.message)
                }
            }
            applyUpdateCheckResult(updatePrefs, result, nowMs)

            if (result is UpdateCheckResult.UpdateAvailable) {
                val release = result.release
                updateController.persistRelease(release)
                updateController.rememberApkDigest(release.tagName, release.apkSha256, release.apkSize)
                updateController.cleanOldApks(release.tagName)
            }
        }

        delay(1400.milliseconds)

        val hasUpdate = updatePrefs.getBoolean("has_update", false)
        val tag = updatePrefs.getString("latest_tag", "")
        val body = updatePrefs.getString("latest_body", "")

        val currentVersion = updateController.currentVersion
        val localVersion = currentVersion.removePrefix("v")
        val remoteVersion = tag.removePrefix("v")

        val actuallyHasUpdate = hasUpdate && tag.isNotBlank() && isNewerVersion(remoteVersion, localVersion)
        if (hasUpdate && !actuallyHasUpdate) {
            updatePrefs.edit { putBoolean("has_update", false) }
        }

        // 「忽略本次」记住的是这个版本的 tag：之后进入应用不再为它弹窗，出现更新的版本会重新提示。
        val ignoredTag = updatePrefs.getString("ignored_version", "")
        val ignored = ignoredTag.isNotBlank() && ignoredTag == tag

        // 忽略或关掉提醒只是「不再弹窗」：has_update 保持为真，更新页照样能更新这个版本。
        if (actuallyHasUpdate && updateReminder && !ignored) {
            updateTagName = tag
            updateBody = releaseNotes(body).joinToString("\n")
            delay(800.milliseconds)
            showUpdateDialog = true
        }
    }

    val isDark = isAppDarkTheme()
    val dialogBg = if (isDark) Color(0xFF1F2127) else NexioTheme.colorScheme.surfaceContainerHigh
    val dialogSummaryColor = if (isDark) Color(0xFFD2D6DE) else NexioTheme.colorScheme.onSurfaceVariantSummary

    OverlayDialog(
        title = AboutStr.newVersionFound(),
        summary = AboutStr.latestVersionN(updateTagName),
        titleColor = NexioTheme.colorScheme.onSurface,
        summaryColor = dialogSummaryColor,
        backgroundColor = dialogBg,
        show = showUpdateDialog,
        liquidGlassBackdrop = liquidGlassBackdrop,
        modifier = if (isDark) {
            Modifier.border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.14f),
                shape = ContinuousRoundedRectangle(28.dp),
            )
        } else {
            Modifier
        },
        onDismissRequest = { showUpdateDialog = false }
    ) {
        UpdatePromptContent(
            updateBody = updateBody,
            onIgnore = {
                // 记住该版本：之后启动不再提示它，出现更新的版本会重新提示。
                val tag = updateTagName
                if (tag.isNotBlank()) {
                    updatePrefs.edit { putString("ignored_version", tag) }
                }
                showUpdateDialog = false
            },
            onGoToUpdate = {
                showUpdateDialog = false
                onGoToUpdate()
            },
        )
    }
}

/** 弹窗正文：说明 + 「忽略本次 / 前往更新」两个按钮。 */
@Composable
internal fun UpdatePromptContent(
    updateBody: String,
    onIgnore: () -> Unit,
    onGoToUpdate: () -> Unit,
) {
    val hapticFeedback = LocalHapticFeedback.current
    val isDark = isAppDarkTheme()
    val bodyColor = if (isDark) {
        Color(0xFFECEFF4)
    } else {
        NexioTheme.colorScheme.onSurface.copy(alpha = 0.88f)
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 360.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (updateBody.isNotBlank()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .padding(bottom = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = updateBody,
                    fontSize = 14.sp,
                    lineHeight = 22.sp,
                    color = bodyColor,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        } else {
            Spacer(modifier = Modifier.height(8.dp))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FlatTextButton(
                text = AboutStr.ignoreThisVersion(),
                onClick = {
                    hapticFeedback.performHapticFeedback(HapticFeedbackType.Confirm)
                    onIgnore()
                },
                modifier = Modifier.weight(1f)
            )
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    hapticFeedback.performHapticFeedback(HapticFeedbackType.Confirm)
                    onGoToUpdate()
                },
                colors = ButtonDefaults.buttonColorsPrimary()
            ) {
                Text(
                    text = AboutStr.goToUpdate(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = Color.White
                )
            }
        }
    }
}

/**
 * Release 正文拆行：Gitee 的 body 是纯文本、行间用 `\r\n` 分隔，GitHub 常见 Markdown 列表。
 *
 * 两种格式都收：先按任意换行拆，再逐行去掉列表符号 / 粗体 / 行内代码，丢掉空行与「更新日志」这类小标题。
 */
internal fun releaseNotes(raw: String): List<String> {
    if (raw.isBlank()) return emptyList()
    val bullet = Regex("^([-*•·]|\\d+[.、)])\\s*")
    return raw
        .replace("\r\n", "\n")
        .replace("\r", "\n")
        .replace("<br>", "\n", ignoreCase = true)
        .lineSequence()
        .map { line ->
            line.trim()
                .trimStart('#')
                .trim()
                .replace(bullet, "")
                .replace("**", "")
                .replace("`", "")
                .trim()
        }
        .filter { it.isNotEmpty() }
        .filterNot { line ->
            // 小标题不是条目：更新日志 / 更新说明 / Changelog / Release Notes
            val bare = line.lowercase()
            bare == "更新日志" || bare == "更新说明" || bare == "更新内容" ||
                bare == "changelog" || bare == "release notes"
        }
        .toList()
}
