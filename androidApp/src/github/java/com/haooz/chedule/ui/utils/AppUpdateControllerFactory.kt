package com.haooz.chedule.ui.utils

import android.content.Context
import com.haooz.chedule.data.platform.UpdateController

/** GitHub flavor: full self-update flow via GitHub Releases (check, download, verify, install APK). */
internal fun createAppUpdateController(context: Context): UpdateController =
    AndroidUpdateController(context)
