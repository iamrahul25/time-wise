package com.nightwise.timewise.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

/**
 * Which palette the tokens below currently resolve to. [TimeWiseTheme] sets it on every
 * composition. Reading it inside composition makes those screens recompose when the mode changes.
 */
internal object PaletteMode {
    var isDark by mutableStateOf(false)
    /** Pure-black variant of dark mode, for OLED screens. Only meaningful while [isDark] is true. */
    var isAbsolute by mutableStateOf(false)
}

private fun pick(light: Long, dark: Long, absolute: Long = dark): Color =
    Color(if (!PaletteMode.isDark) light else if (PaletteMode.isAbsolute) absolute else dark)

// TimeWise palette (from the Figma design). Light values are the original design;
// dark values follow the MotionX look: true black, bold white type, vivid accents.
val Cream: Color get() = pick(0xFFFAF7F0, 0xFF000000)
val Ink: Color get() = pick(0xFF1E2A23, 0xFFFFFFFF)
val Slate: Color get() = pick(0xFF6B7280, 0xFFA1A1A6)
val Mist: Color get() = pick(0xFF9CA3AF, 0xFF6C6C70, 0xFF6C6C70)
val CardBorder: Color get() = pick(0xFFECEAE4, 0xFF2E2E32, 0xFF26262A)
val CardWhite: Color get() = pick(0xFFFFFFFF, 0xFF161618, 0xFF000000)

val Forest: Color get() = pick(0xFF2F6B4F, 0xFF3A9A6E)
/** Deep green behind hero cards; stays deep in dark mode so white text reads on it. */
val ForestDeep: Color get() = pick(0xFF1F4E3A, 0xFF0F3122, 0xFF07211A)
/** Brand green for text such as the TimeWise wordmark and labels on [Mint]. */
val ForestText: Color get() = pick(0xFF1F4E3A, 0xFF9FE3BF)
val ToggleOn: Color get() = pick(0xFF3A7D5C, 0xFF3A9A6E)
val ToggleOff: Color get() = pick(0xFFD6D3CB, 0xFF3A3A3F, 0xFF2A2A2D)

val Mint: Color get() = pick(0xFFE4F2E8, 0xFF1A3327, 0xFF0B1F16)
val MintSoft: Color get() = pick(0xFFEEF5EF, 0xFF142219, 0xFF07130D)
val StepperBg: Color get() = pick(0xFFF7F6F2, 0xFF1C1C1F, 0xFF0F0F10)
val NeutralChip: Color get() = pick(0xFFF1EFEA, 0xFF232326, 0xFF141416)

val BlueTint: Color get() = pick(0xFFE8F0FE, 0xFF14263D, 0xFF0A1626)
val Blue: Color get() = pick(0xFF3B82F6, 0xFF64A8FF)
val PurpleTint: Color get() = pick(0xFFEFE9FD, 0xFF261F40, 0xFF16122A)
val Purple: Color get() = pick(0xFF7C5CE0, 0xFFA78BFA)

val AmberTint: Color get() = pick(0xFFFDF3E1, 0xFF3A2B12, 0xFF241A0A)
val Amber: Color get() = pick(0xFFB45309, 0xFFFFB347)
val RedTint: Color get() = pick(0xFFFDECEC, 0xFF3D1C1C, 0xFF271010)
val Red: Color get() = pick(0xFFB42318, 0xFFFF6B61)

/** Whether the dark palette is showing. */
val isDarkPalette: Boolean get() = PaletteMode.isDark

private val DarkCard: Color get() = if (PaletteMode.isAbsolute) Color.Black else Color(0xFF161618)

/** Dark-mode chip or card background washed with [accent], in place of a pale pastel tint. */
fun darkWash(accent: Color, amount: Float = 0.24f): Color = lerp(DarkCard, accent, amount)

/** Dark-mode label colour for [accent], lifted so it reads on near-black. */
fun darkLabel(accent: Color, lift: Float = 0.35f): Color = lerp(accent, Color.White, lift)
