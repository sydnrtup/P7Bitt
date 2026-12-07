@file:Suppress("FunctionName", "ktlint:standard:no-wildcard-imports")

package com.metrolist.shared.ui.settings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.metrolist.shared.settings.PlayerBackgroundStyle
import com.metrolist.shared.settings.Settings
import com.metrolist.shared.settings.SliderStyle
import com.metrolist.shared.settings.ThemeMode
import com.metrolist.shared.settings.ThemePaletteStyle
import com.metrolist.shared.ui.haptics.rememberMetrolistHaptics
import com.metrolist.shared.ui.icons.MetrolistIcons
import com.metrolist.shared.ui.theme.parseThemeSeedColor
import com.metrolist.shared.ui.theme.themeColorScheme

private data class P7BittThemePreset(
    val id: String,
    val name: String,
    val tag: String,
    val seedColor: Color,
    val themeMode: ThemeMode,
    val paletteStyle: ThemePaletteStyle,
    val playerBg: PlayerBackgroundStyle,
    val sliderStyle: SliderStyle,
    val dynamicCover: Boolean = false,
)

private val P7BittPresets =
    listOf(
        P7BittThemePreset(
            id = "p7bitt_signature",
            name = "P7Bitt Ember",
            tag = "AMOLED • Liquid",
            seedColor = Color(0xFFFF3B1F),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.LIQUID,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "cyberpunk_neon",
            name = "Cyber Neon",
            tag = "AMOLED • Glow",
            seedColor = Color(0xFF00E5FF),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.EXPRESSIVE,
            playerBg = PlayerBackgroundStyle.ANIMATED_GRADIENT,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "tokyo_synth",
            name = "Tokyo Synth",
            tag = "Dark • Liquid",
            seedColor = Color(0xFFFF2A85),
            themeMode = ThemeMode.DARK,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.LIQUID,
            sliderStyle = SliderStyle.SQUIGGLY,
        ),
        P7BittThemePreset(
            id = "catppuccin_mocha",
            name = "Mocha Mauve",
            tag = "Dark • Blur",
            seedColor = Color(0xFFCBA6F7),
            themeMode = ThemeMode.DARK,
            paletteStyle = ThemePaletteStyle.TONAL_SPOT,
            playerBg = PlayerBackgroundStyle.BLURRED_ARTWORK,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "nordic_frost",
            name = "Nordic Frost",
            tag = "Dark • Calm",
            seedColor = Color(0xFF88C0D0),
            themeMode = ThemeMode.DARK,
            paletteStyle = ThemePaletteStyle.CONTENT,
            playerBg = PlayerBackgroundStyle.GRADIENT,
            sliderStyle = SliderStyle.LINEAR,
        ),
        P7BittThemePreset(
            id = "emerald_matrix",
            name = "Matrix Green",
            tag = "AMOLED • Glow",
            seedColor = Color(0xFF00E676),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.ANIMATED_GRADIENT,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "royal_gold",
            name = "Royal Gold",
            tag = "AMOLED • Luxe",
            seedColor = Color(0xFFFFB300),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.EXPRESSIVE,
            playerBg = PlayerBackgroundStyle.GRADIENT,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "monochrome_pro",
            name = "Mono Studio",
            tag = "AMOLED • Clean",
            seedColor = Color(0xFFD0D0D0),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.MONOCHROME,
            playerBg = PlayerBackgroundStyle.SOLID,
            sliderStyle = SliderStyle.LINEAR,
        ),
        P7BittThemePreset(
            id = "sakura_light",
            name = "Sakura Day",
            tag = "Light • Soft",
            seedColor = Color(0xFFE91E63),
            themeMode = ThemeMode.LIGHT,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.BLURRED_ARTWORK,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "dynamic_cover",
            name = "Dynamic Art",
            tag = "Auto • Cover",
            seedColor = Color(0xFF6750A4),
            themeMode = ThemeMode.AUTO,
            paletteStyle = ThemePaletteStyle.EXPRESSIVE,
            playerBg = PlayerBackgroundStyle.LIQUID,
            sliderStyle = SliderStyle.LINEAR_WAVY,
            dynamicCover = true,
        ),
    )

@Composable
internal fun P7BittThemeStudio(host: SharedSettingsHost) {
    val settings = Settings.shared
    val haptics = rememberMetrolistHaptics()
    val currentSeed = parseThemeSeedColor(settings.selectedThemeColor)

    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(modifier = Modifier.padding(horizontal = 18.dp)) {
            Text(
                text = "P7Bitt Theme Studio",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Tap 1x buat ganti seluruh warna, mode gelap, dan efek player sekaligus.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(P7BittPresets, key = { it.id }) { preset ->
                val isSelected =
                    if (preset.dynamicCover) {
                        settings.materialYouEnabled && settings.dynamicTheme
                    } else {
                        !settings.materialYouEnabled &&
                            settings.themeMode == preset.themeMode &&
                            settings.themePaletteStyle == preset.paletteStyle &&
                            currentSeed == preset.seedColor
                    }

                P7BittThemeCard(
                    preset = preset,
                    selected = isSelected,
                    onClick = {
                        haptics.toggle(true)
                        settings.themeMode = preset.themeMode
                        settings.themePaletteStyle = preset.paletteStyle
                        settings.playerBackgroundStyle = preset.playerBg
                        settings.sliderStyle = preset.sliderStyle
                        settings.uiEnhancements = true
                        if (preset.dynamicCover) {
                            settings.materialYouEnabled = true
                            settings.dynamicTheme = true
                        } else {
                            settings.materialYouEnabled = false
                            settings.dynamicTheme = false
                            val seedLong = preset.seedColor.value.toLong()
                            settings.selectedThemeColor = seedLong
                            host.onSeedColorSelected(seedLong)
                        }
                    },
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                val liquidOn = settings.playerBackgroundStyle == PlayerBackgroundStyle.LIQUID
                FilterChip(
                    selected = liquidOn,
                    onClick = {
                        haptics.toggle(!liquidOn)
                        settings.playerBackgroundStyle =
                            if (liquidOn) PlayerBackgroundStyle.BLURRED_ARTWORK else PlayerBackgroundStyle.LIQUID
                    },
                    label = { Text("Liquid Player") },
                )
            }
            item {
                val wavyOn = settings.sliderStyle == SliderStyle.LINEAR_WAVY || settings.sliderStyle == SliderStyle.WAVY
                FilterChip(
                    selected = wavyOn,
                    onClick = {
                        haptics.toggle(!wavyOn)
                        settings.sliderStyle = if (wavyOn) SliderStyle.LINEAR else SliderStyle.LINEAR_WAVY
                    },
                    label = { Text("Wavy Bar") },
                )
            }
            item {
                val floatOn = settings.floatingNavBar && settings.floatingTopBar
                FilterChip(
                    selected = floatOn,
                    onClick = {
                        haptics.toggle(!floatOn)
                        settings.floatingNavBar = !floatOn
                        settings.floatingTopBar = !floatOn
                        settings.uiEnhancements = true
                    },
                    label = { Text("Floating UI") },
                )
            }
        }
    }
}

@Composable
private fun P7BittThemeCard(
    preset: P7BittThemePreset,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val isDarkPreview = preset.themeMode != ThemeMode.LIGHT
    val scheme =
        remember(preset.seedColor, isDarkPreview, preset.paletteStyle) {
            themeColorScheme(preset.seedColor, isDarkPreview, preset.paletteStyle)
        }
    val cardBg = if (preset.themeMode == ThemeMode.PURE_BLACK) Color(0xFF0A0A0C) else scheme.surfaceContainerHigh
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.04f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "presetScale",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) scheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
        label = "presetBorder",
    )
    val shape = RoundedCornerShape(18.dp)

    Surface(
        modifier =
            Modifier
                .width(136.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }.clip(shape)
                .border(width = if (selected) 2.5.dp else 1.dp, color = borderColor, shape = shape)
                .clickable(onClick = onClick),
        shape = shape,
        color = cardBg,
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(scheme.primary, scheme.tertiary, scheme.secondary),
                            ),
                        ),
                contentAlignment = Alignment.TopEnd,
            ) {
                if (selected) {
                    Box(
                        modifier =
                            Modifier
                                .padding(6.dp)
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(cardBg.copy(alpha = 0.85f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = MetrolistIcons.Filled.Check,
                            contentDescription = "Aktif",
                            tint = scheme.primary,
                            modifier = Modifier.size(14.dp),
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = preset.name,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (preset.themeMode == ThemeMode.PURE_BLACK) Color.White else scheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = preset.tag,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (preset.themeMode == ThemeMode.PURE_BLACK) Color(0xFFB0B0B8) else scheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}@file:Suppress("FunctionName", "ktlint:standard:no-wildcard-imports")

package com.metrolist.shared.ui.settings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.metrolist.shared.settings.PlayerBackgroundStyle
import com.metrolist.shared.settings.Settings
import com.metrolist.shared.settings.SliderStyle
import com.metrolist.shared.settings.ThemeMode
import com.metrolist.shared.settings.ThemePaletteStyle
import com.metrolist.shared.ui.haptics.rememberMetrolistHaptics
import com.metrolist.shared.ui.icons.MetrolistIcons
import com.metrolist.shared.ui.theme.parseThemeSeedColor
import com.metrolist.shared.ui.theme.themeColorScheme

private data class P7BittThemePreset(
    val id: String,
    val name: String,
    val tag: String,
    val seedColor: Color,
    val themeMode: ThemeMode,
    val paletteStyle: ThemePaletteStyle,
    val playerBg: PlayerBackgroundStyle,
    val sliderStyle: SliderStyle,
    val dynamicCover: Boolean = false,
)

private val P7BittPresets =
    listOf(
        P7BittThemePreset(
            id = "p7bitt_signature",
            name = "P7Bitt Ember",
            tag = "AMOLED • Liquid",
            seedColor = Color(0xFFFF3B1F),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.LIQUID,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "cyberpunk_neon",
            name = "Cyber Neon",
            tag = "AMOLED • Glow",
            seedColor = Color(0xFF00E5FF),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.EXPRESSIVE,
            playerBg = PlayerBackgroundStyle.ANIMATED_GRADIENT,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "tokyo_synth",
            name = "Tokyo Synth",
            tag = "Dark • Liquid",
            seedColor = Color(0xFFFF2A85),
            themeMode = ThemeMode.DARK,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.LIQUID,
            sliderStyle = SliderStyle.SQUIGGLY,
        ),
        P7BittThemePreset(
            id = "catppuccin_mocha",
            name = "Mocha Mauve",
            tag = "Dark • Blur",
            seedColor = Color(0xFFCBA6F7),
            themeMode = ThemeMode.DARK,
            paletteStyle = ThemePaletteStyle.TONAL_SPOT,
            playerBg = PlayerBackgroundStyle.BLURRED_ARTWORK,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "nordic_frost",
            name = "Nordic Frost",
            tag = "Dark • Calm",
            seedColor = Color(0xFF88C0D0),
            themeMode = ThemeMode.DARK,
            paletteStyle = ThemePaletteStyle.CONTENT,
            playerBg = PlayerBackgroundStyle.GRADIENT,
            sliderStyle = SliderStyle.LINEAR,
        ),
        P7BittThemePreset(
            id = "emerald_matrix",
            name = "Matrix Green",
            tag = "AMOLED • Glow",
            seedColor = Color(0xFF00E676),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.ANIMATED_GRADIENT,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "royal_gold",
            name = "Royal Gold",
            tag = "AMOLED • Luxe",
            seedColor = Color(0xFFFFB300),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.EXPRESSIVE,
            playerBg = PlayerBackgroundStyle.GRADIENT,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "monochrome_pro",
            name = "Mono Studio",
            tag = "AMOLED • Clean",
            seedColor = Color(0xFFD0D0D0),
            themeMode = ThemeMode.PURE_BLACK,
            paletteStyle = ThemePaletteStyle.MONOCHROME,
            playerBg = PlayerBackgroundStyle.SOLID,
            sliderStyle = SliderStyle.LINEAR,
        ),
        P7BittThemePreset(
            id = "sakura_light",
            name = "Sakura Day",
            tag = "Light • Soft",
            seedColor = Color(0xFFE91E63),
            themeMode = ThemeMode.LIGHT,
            paletteStyle = ThemePaletteStyle.VIBRANT,
            playerBg = PlayerBackgroundStyle.BLURRED_ARTWORK,
            sliderStyle = SliderStyle.LINEAR_WAVY,
        ),
        P7BittThemePreset(
            id = "dynamic_cover",
            name = "Dynamic Art",
            tag = "Auto • Cover",
            seedColor = Color(0xFF6750A4),
            themeMode = ThemeMode.AUTO,
            paletteStyle = ThemePaletteStyle.EXPRESSIVE,
            playerBg = PlayerBackgroundStyle.LIQUID,
            sliderStyle = SliderStyle.LINEAR_WAVY,
            dynamicCover = true,
        ),
    )

@Composable
internal fun P7BittThemeStudio(host: SharedSettingsHost) {
    val settings = Settings.shared
    val haptics = rememberMetrolistHaptics()
    val currentSeed = parseThemeSeedColor(settings.selectedThemeColor)

    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(modifier = Modifier.padding(horizontal = 18.dp)) {
            Text(
                text = "P7Bitt Theme Studio",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Tap 1x buat ganti seluruh warna, mode gelap, dan efek player sekaligus.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(P7BittPresets, key = { it.id }) { preset ->
                val isSelected =
                    if (preset.dynamicCover) {
                        settings.materialYouEnabled && settings.dynamicTheme
                    } else {
                        !settings.materialYouEnabled &&
                            settings.themeMode == preset.themeMode &&
                            settings.themePaletteStyle == preset.paletteStyle &&
                            currentSeed == preset.seedColor
                    }

                P7BittThemeCard(
                    preset = preset,
                    selected = isSelected,
                    onClick = {
                        haptics.toggle(true)
                        settings.themeMode = preset.themeMode
                        settings.themePaletteStyle = preset.paletteStyle
                        settings.playerBackgroundStyle = preset.playerBg
                        settings.sliderStyle = preset.sliderStyle
                        settings.uiEnhancements = true
                        if (preset.dynamicCover) {
                            settings.materialYouEnabled = true
                            settings.dynamicTheme = true
                        } else {
                            settings.materialYouEnabled = false
                            settings.dynamicTheme = false
                            val seedLong = preset.seedColor.value.toLong()
                            settings.selectedThemeColor = seedLong
                            host.onSeedColorSelected(seedLong)
                        }
                    },
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                val liquidOn = settings.playerBackgroundStyle == PlayerBackgroundStyle.LIQUID
                FilterChip(
                    selected = liquidOn,
                    onClick = {
                        haptics.toggle(!liquidOn)
                        settings.playerBackgroundStyle =
                            if (liquidOn) PlayerBackgroundStyle.BLURRED_ARTWORK else PlayerBackgroundStyle.LIQUID
                    },
                    label = { Text("Liquid Player") },
                )
            }
            item {
                val wavyOn = settings.sliderStyle == SliderStyle.LINEAR_WAVY || settings.sliderStyle == SliderStyle.WAVY
                FilterChip(
                    selected = wavyOn,
                    onClick = {
                        haptics.toggle(!wavyOn)
                        settings.sliderStyle = if (wavyOn) SliderStyle.LINEAR else SliderStyle.LINEAR_WAVY
                    },
                    label = { Text("Wavy Bar") },
                )
            }
            item {
                val floatOn = settings.floatingNavBar && settings.floatingTopBar
                FilterChip(
                    selected = floatOn,
                    onClick = {
                        haptics.toggle(!floatOn)
                        settings.floatingNavBar = !floatOn
                        settings.floatingTopBar = !floatOn
                        settings.uiEnhancements = true
                    },
                    label = { Text("Floating UI") },
                )
            }
        }
    }
}

@Composable
private fun P7BittThemeCard(
    preset: P7BittThemePreset,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val isDarkPreview = preset.themeMode != ThemeMode.LIGHT
    val scheme =
        remember(preset.seedColor, isDarkPreview, preset.paletteStyle) {
            themeColorScheme(preset.seedColor, isDarkPreview, preset.paletteStyle)
        }
    val cardBg = if (preset.themeMode == ThemeMode.PURE_BLACK) Color(0xFF0A0A0C) else scheme.surfaceContainerHigh
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.04f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "presetScale",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) scheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
        label = "presetBorder",
    )
    val shape = RoundedCornerShape(18.dp)

    Surface(
        modifier =
            Modifier
                .width(136.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }.clip(shape)
                .border(width = if (selected) 2.5.dp else 1.dp, color = borderColor, shape = shape)
                .clickable(onClick = onClick),
        shape = shape,
        color = cardBg,
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(scheme.primary, scheme.tertiary, scheme.secondary),
                            ),
                        ),
                contentAlignment = Alignment.TopEnd,
            ) {
                if (selected) {
                    Box(
                        modifier =
                            Modifier
                                .padding(6.dp)
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(cardBg.copy(alpha = 0.85f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = MetrolistIcons.Filled.Check,
                            contentDescription = "Aktif",
                            tint = scheme.primary,
                            modifier = Modifier.size(14.dp),
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = preset.name,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (preset.themeMode == ThemeMode.PURE_BLACK) Color.White else scheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = preset.tag,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (preset.themeMode == ThemeMode.PURE_BLACK) Color(0xFFB0B0B8) else scheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
