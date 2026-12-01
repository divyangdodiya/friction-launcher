package com.dd.friction.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ThemeModeTest {

    @Test
    fun `system follows the phone`() {
        assertTrue(ThemeMode.System.isDark(systemIsDark = true))
        assertFalse(ThemeMode.System.isDark(systemIsDark = false))
    }

    @Test
    fun `light and dark ignore the phone`() {
        assertFalse(ThemeMode.Light.isDark(systemIsDark = true))
        assertTrue(ThemeMode.Dark.isDark(systemIsDark = false))
    }

    @Test
    fun `system is the default`() {
        assertEquals(ThemeMode.System, FrictionSettings().themeMode)
    }

    @Test
    fun `changing the theme never needs the unlock phrase`() {
        ThemeMode.entries.forEach { current ->
            val settings = FrictionSettings(themeMode = current)
            ThemeMode.entries.forEach { target ->
                assertFalse(SettingChange.Theme(target).reducesFriction(settings))
            }
        }
    }

    @Test
    fun `theme change applies to settings`() {
        val updated = FrictionSettings().withChange(SettingChange.Theme(ThemeMode.Light))
        assertEquals(ThemeMode.Light, updated.themeMode)
    }
}
