package com.tk.quicksearch.shared.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import com.tk.quicksearch.search.core.HomeTextColor

val LocalHomeTextColorOverride = staticCompositionLocalOf<HomeTextColor?> { null }

/**
 * Whether the wallpaper or image behind Home and search content reads as dark, with the user's
 * Home text colour taking precedence over the detected value. Null without an image background.
 */
@Composable
fun homeBackgroundIsDark(): Boolean? =
    resolveHomeBackgroundIsDark(LocalImageBackgroundIsDark.current, LocalHomeTextColorOverride.current)

internal fun resolveHomeBackgroundIsDark(
    imageBackgroundIsDark: Boolean?,
    override: HomeTextColor?,
): Boolean? {
    if (imageBackgroundIsDark == null) return null
    return when (override) {
        HomeTextColor.WHITE -> true
        HomeTextColor.BLACK -> false
        null -> imageBackgroundIsDark
    }
}

/** Above this the wallpaper tint, white or black by theme, decides how the background reads. */
private const val DominantWallpaperTintAlpha = 0.5f

/**
 * The value for [LocalImageBackgroundIsDark]. When Android draws the system wallpaper behind the
 * window and the app has no copy to analyse (no file access), its system colours decide, then the
 * theme. The theme also decides when [wallpaperTintAlpha] is strong enough to hide the wallpaper. That case must not be null: null means there is no image background, which would also
 * drop the user's Home text colour.
 */
internal fun resolveImageBackgroundIsDark(
    bitmapIsDark: Boolean?,
    unreadableSystemWallpaperShown: Boolean,
    systemWallpaperIsDark: Boolean?,
    themeIsDark: Boolean,
    wallpaperTintAlpha: Float,
): Boolean? =
    when {
        bitmapIsDark != null -> bitmapIsDark
        !unreadableSystemWallpaperShown -> null
        wallpaperTintAlpha > DominantWallpaperTintAlpha -> themeIsDark
        else -> systemWallpaperIsDark ?: themeIsDark
    }

/** Uses the wallpaper-derived foreground unless the user chose a Home text colour. */
@Composable
fun homeTextColor(): Color =
        when (LocalHomeTextColorOverride.current) {
            HomeTextColor.WHITE -> Color.White
            HomeTextColor.BLACK -> Color.Black
            null ->
                when (LocalImageBackgroundIsDark.current) {
                    true -> Color.White
                    false -> Color.Black
                    null -> MaterialTheme.colorScheme.onSurface
                }
        }
