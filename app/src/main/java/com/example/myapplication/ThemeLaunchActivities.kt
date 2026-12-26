package com.example.myapplication

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import com.example.myapplication.ui.theme.AppTheme

class ObsidianLaunchActivity : MainActivity()
class BlueLaunchActivity : MainActivity()
class PinkLaunchActivity : MainActivity()

internal fun Context.updateLauncherForTheme(theme: AppTheme) {
    val launchers = mapOf(
        AppTheme.OBSIDIAN to ObsidianLaunchActivity::class.java,
        AppTheme.BLUE to BlueLaunchActivity::class.java,
        AppTheme.PINK to PinkLaunchActivity::class.java
    )
    val selected = launchers.getValue(theme)
    val manager = packageManager
    val keepRunning = PackageManager.DONT_KILL_APP
    val selectedComponent = ComponentName(this, selected)
    if (manager.getComponentEnabledSetting(selectedComponent) != PackageManager.COMPONENT_ENABLED_STATE_ENABLED) {
        manager.setComponentEnabledSetting(selectedComponent, PackageManager.COMPONENT_ENABLED_STATE_ENABLED, keepRunning)
    }
    launchers.values.filter { it != selected }.forEach { activity ->
        val component = ComponentName(this, activity)
        if (manager.getComponentEnabledSetting(component) != PackageManager.COMPONENT_ENABLED_STATE_DISABLED) {
            manager.setComponentEnabledSetting(component, PackageManager.COMPONENT_ENABLED_STATE_DISABLED, keepRunning)
        }
    }
}
