package com.abdou.livenav

import androidx.compose.ui.graphics.Color

/** كل الألوان المستخرجة من التصميم، لكل مظهر. */
data class NavTheme(
    val name: String,
    val mapBg: Color,
    val road: Color,
    val park: Color,
    val river: Color,
    val route: Color,
    val marker: Color,
    val panel: Color,
    val title: Color,
    val subtitle: Color,
    val chip: Color,
    val scrim: Color,
)

object Themes {
    val Dark = NavTheme(
        name = "dark",
        mapBg = Color(0xFF17181B), road = Color(0xFF3A3B3F),
        park = Color(0xFF0B4A35), river = Color(0xFF2A2260),
        route = Color(0xFF1DE9A0), marker = Color(0xFF6C5CE7),
        panel = Color(0xFF121316), title = Color(0xFFFFFFFF),
        subtitle = Color(0xFFA0A3AB), chip = Color(0xFF6C5CE7),
        scrim = Color(0xE6121316),
    )
    val Light = NavTheme(
        name = "light",
        mapBg = Color(0xFFE9EEF1), road = Color(0xFFADB3BC),
        park = Color(0xFFB8E8CF), river = Color(0xFFB8C4F0),
        route = Color(0xFF0DB77C), marker = Color(0xFF6B5BDB),
        panel = Color(0xFFFFFFFF), title = Color(0xFF171C26),
        subtitle = Color(0xFF6B7280), chip = Color(0xFF6B5BDB),
        scrim = Color(0xE6FFFFFF),
    )
    val Glass = NavTheme(
        name = "glass",
        mapBg = Color(0xFF17181B), road = Color(0xFF4A4B50),
        park = Color(0xFF0B4A35), river = Color(0xFF2A2260),
        route = Color(0xFF3DF0A8), marker = Color(0xFF8B7BFF),
        panel = Color(0xCC25262B), title = Color(0xFFFFFFFF),
        subtitle = Color(0xFFC8CAD0), chip = Color(0xFF8B7BFF),
        scrim = Color(0xB325262B),
    )

    fun byName(name: String): NavTheme = when (name) {
        "light" -> Light
        "glass" -> Glass
        else -> Dark
    }
}
