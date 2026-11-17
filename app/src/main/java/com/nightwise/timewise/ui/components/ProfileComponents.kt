package com.nightwise.timewise.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MoodBad
import androidx.compose.material.icons.rounded.Phishing
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.SentimentVeryDissatisfied
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nightwise.timewise.data.profile.UsageProfile
import com.nightwise.timewise.ui.theme.CardBorder
import com.nightwise.timewise.ui.theme.darkLabel
import com.nightwise.timewise.ui.theme.darkWash
import com.nightwise.timewise.ui.theme.isDarkPalette
import androidx.compose.ui.graphics.luminance
import com.nightwise.timewise.ui.theme.CardWhite
import com.nightwise.timewise.ui.theme.Mist
import com.nightwise.timewise.ui.theme.NeutralChip
import com.nightwise.timewise.ui.theme.Slate

/** [light] and [dark] make the level's gradient, [tint] backs chips, [text] is for labels on white. */
data class ProfileStyle(val light: Color, val dark: Color, val tint: Color, val text: Color)

fun profileStyle(profile: UsageProfile): ProfileStyle = lightProfileStyle(profile).let { if (isDarkPalette) it.forDark() else it }

/** Dark mode: a deep wash of the level colour behind chips and cards, and lifted labels. */
private fun ProfileStyle.forDark(): ProfileStyle {
    // Zombie and Braindead are dark already, so lift them more to stay visible.
    val lift = if (light.luminance() < 0.1f) 0.45f else 0.2f
    return copy(tint = darkWash(light, 0.28f), text = darkLabel(light, lift))
}

private fun lightProfileStyle(profile: UsageProfile): ProfileStyle = when (profile) {
    UsageProfile.MONK -> ProfileStyle(Color(0xFF4FAF7F), Color(0xFF1F4E3A), Color(0xFFE4F2E8), Color(0xFF2F6B4F))
    UsageProfile.MINDFUL -> ProfileStyle(Color(0xFFFACC15), Color(0xFFA16207), Color(0xFFFEF9C3), Color(0xFF854D0E))
    UsageProfile.HOOKED -> ProfileStyle(Color(0xFFFB923C), Color(0xFFC2410C), Color(0xFFFFEDD5), Color(0xFFC2410C))
    UsageProfile.ADDICT -> ProfileStyle(Color(0xFFF26B5B), Color(0xFF991B1B), Color(0xFFFDECEC), Color(0xFFB42318))
    UsageProfile.ZOMBIE -> ProfileStyle(Color(0xFF7F1D1D), Color(0xFF1C0A0A), Color(0xFFF3E4E4), Color(0xFF7F1D1D))
    UsageProfile.BRAINDEAD -> ProfileStyle(Color(0xFF3B3B4F), Color(0xFF0B0B12), Color(0xFFE6E6EE), Color(0xFF1F1F2E))
}

/** Background gradient and readable text color for a big card tinted by a usage level. */
data class LevelCardColors(val brush: Brush, val content: Color)

fun levelCardColors(profile: UsageProfile): LevelCardColors = when (profile) {
    UsageProfile.MONK -> LevelCardColors(Brush.linearGradient(listOf(Color(0xFF2F7D57), Color(0xFF1F4E3A))), Color.White)
    UsageProfile.MINDFUL -> LevelCardColors(Brush.linearGradient(listOf(Color(0xFFFDE047), Color(0xFFEAB308))), Color(0xFF3F2A06))
    UsageProfile.HOOKED -> LevelCardColors(Brush.linearGradient(listOf(Color(0xFFF97316), Color(0xFFC2410C))), Color.White)
    UsageProfile.ADDICT -> LevelCardColors(Brush.linearGradient(listOf(Color(0xFFDC2626), Color(0xFF991B1B))), Color.White)
    UsageProfile.ZOMBIE -> LevelCardColors(Brush.linearGradient(listOf(Color(0xFF7F1D1D), Color(0xFF3B0A0A))), Color.White)
    UsageProfile.BRAINDEAD -> LevelCardColors(Brush.linearGradient(listOf(Color(0xFF3B3B4F), Color(0xFF0B0B12))), Color.White)
}

fun profileIcon(profile: UsageProfile): ImageVector = when (profile) {
    UsageProfile.MONK -> Icons.Rounded.SelfImprovement
    UsageProfile.MINDFUL -> Icons.Rounded.Spa
    UsageProfile.HOOKED -> Icons.Rounded.Phishing
    UsageProfile.ADDICT -> Icons.Rounded.Smartphone
    UsageProfile.ZOMBIE -> Icons.Rounded.SentimentVeryDissatisfied
    UsageProfile.BRAINDEAD -> Icons.Rounded.MoodBad
}

/** Round level avatar; grey placeholder while the level is unknown. */
@Composable
fun ProfileAvatar(profile: UsageProfile?, size: Dp, modifier: Modifier = Modifier, dimmed: Boolean = false) {
    val style = profile?.let(::profileStyle)
    val brush = when {
        style == null -> SolidColor(NeutralChip)
        dimmed -> SolidColor(style.tint)
        else -> Brush.linearGradient(listOf(style.light, style.dark))
    }
    Box(
        modifier = modifier
            .size(size)
            .background(brush, CircleShape)
            .border(size / 20, if (dimmed || style == null) CardWhite else Color.White.copy(alpha = if (isDarkPalette) 0.2f else 0.6f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = profile?.let(::profileIcon) ?: Icons.Rounded.Person,
            contentDescription = null,
            tint = when {
                style == null -> Mist
                dimmed -> style.text.copy(alpha = 0.6f)
                else -> Color.White
            },
            modifier = Modifier.size(size * 0.55f)
        )
    }
}

/** Compact "avatar + level" chip for the Home header. */
@Composable
fun ProfilePill(profile: UsageProfile?, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val style = profile?.let(::profileStyle)
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(style?.tint ?: NeutralChip)
            .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(start = 4.dp, end = 10.dp, top = 4.dp, bottom = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileAvatar(profile = profile, size = 26.dp)
        Text(
            text = profile?.title ?: "Profile",
            color = style?.text ?: Slate,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
