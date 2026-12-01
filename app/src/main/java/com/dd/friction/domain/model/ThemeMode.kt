package com.dd.friction.domain.model

/** Which palette the launcher uses. Both stay black and white; only the background flips. */
enum class ThemeMode {
    /** Follows the phone's dark theme setting. */
    System,

    /** Black text on white. */
    Light,

    /** White text on black. */
    Dark,
    ;

    fun isDark(systemIsDark: Boolean): Boolean = when (this) {
        System -> systemIsDark
        Light -> false
        Dark -> true
    }

    companion object {
        val DEFAULT = System
    }
}
