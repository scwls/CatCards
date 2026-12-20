package com.example.myapplication

import com.example.myapplication.ui.theme.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeTest {
    @Test fun savedChoiceOverridesLegacyPreference() {
        for (theme in AppTheme.entries) {
            assertEquals(theme, AppTheme.restore(theme.name, true))
            assertEquals(theme, AppTheme.restore(theme.name, false))
        }
    }

    @Test fun legacyAndUnknownValuesHaveSafeDefaults() {
        assertEquals(AppTheme.OBSIDIAN, AppTheme.restore(null, true))
        assertEquals(AppTheme.OBSIDIAN, AppTheme.restore(null, false))
        assertEquals(AppTheme.OBSIDIAN, AppTheme.restore("unknown", false))
    }
}
