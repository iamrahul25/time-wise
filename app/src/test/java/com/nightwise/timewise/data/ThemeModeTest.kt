package com.nightwise.timewise.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeModeTest {

    @Test
    fun lightAndDarkIgnoreTheSystemSetting() {
        assertEquals(false, ThemeMode.LIGHT.isDark(systemDark = true))
        assertEquals(false, ThemeMode.LIGHT.isDark(systemDark = false))
        assertEquals(true, ThemeMode.DARK.isDark(systemDark = false))
        assertEquals(true, ThemeMode.DARK.isDark(systemDark = true))
        assertEquals(true, ThemeMode.ABSOLUTE_DARK.isDark(systemDark = false))
    }

    @Test
    fun systemFollowsThePhone() {
        assertEquals(true, ThemeMode.SYSTEM.isDark(systemDark = true))
        assertEquals(false, ThemeMode.SYSTEM.isDark(systemDark = false))
    }

    @Test
    fun defaultFollowsTheSystem() {
        assertEquals(ThemeMode.SYSTEM, FocusSettings().themeMode)
    }
}
