package dev.bagja.gzmanager.utils

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

enum class GzAppIcon(val aliasName: String, val label: String) {
    JIZE_RIBBON(".LauncherJizeRibbon", "Jize Ribbon"),
    JIZE_METAL(".LauncherJizeMetal", "Dual-Pane Metal")
}

fun switchAppIcon(context: Context, selected: GzAppIcon) {
    val pm = context.packageManager
    val packageName = context.packageName

    GzAppIcon.entries.forEach { icon ->
        val component = ComponentName(packageName, "$packageName${icon.aliasName}")
        val newState = if (icon == selected) {
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED
        } else {
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED
        }
        pm.setComponentEnabledSetting(
            component,
            newState,
            PackageManager.DONT_KILL_APP
        )
    }
}
