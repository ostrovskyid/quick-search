package com.tk.quicksearch.settings.appearanceSettings

import com.tk.quicksearch.shared.ui.theme.DesignTokens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import com.tk.quicksearch.shared.ui.icons.MaterialSymbols
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.tk.quicksearch.R
import com.tk.quicksearch.app.MainActivity
import com.tk.quicksearch.search.core.BackgroundSource
import com.tk.quicksearch.search.core.HomeTextColor
import com.tk.quicksearch.search.searchScreen.searchScreenLayout.glance.rememberResumeRefreshKey
import com.tk.quicksearch.shared.ui.components.ChoiceOption
import com.tk.quicksearch.shared.ui.components.ConnectedChoiceGroup
import com.tk.quicksearch.shared.ui.theme.LocalAppIsDarkTheme
import com.tk.quicksearch.shared.ui.theme.resolveImageBackgroundIsDark
import com.tk.quicksearch.shared.util.WallpaperUtils
import com.tk.quicksearch.shared.util.rememberSystemWallpaperIsDark

@Composable
fun HomeTextColorOptions(
        selectedColor: HomeTextColor?,
        onColorSelected: (HomeTextColor) -> Unit,
        backgroundSource: BackgroundSource,
        customImageUri: String?,
        wallpaperBackgroundAlpha: Float,
        compactLayoutEnabled: Boolean = false,
        modifier: Modifier = Modifier,
) {
    val effectiveSelectedColor = selectedColor ?: rememberDefaultHomeTextColor(backgroundSource, customImageUri, wallpaperBackgroundAlpha)
    Column(
            modifier = modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(DesignTokens.SpacingMedium),
    ) {
            Column(verticalArrangement = Arrangement.spacedBy(DesignTokens.TextColumnSpacing)) {
                Text(
                        text = stringResource(homeTextColorTitleRes(compactLayoutEnabled)),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = DesignTokens.SpacingXSmall),
                )
                if (!compactLayoutEnabled) {
                    Text(
                            text = stringResource(R.string.settings_home_text_color_desc),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = DesignTokens.SpacingXSmall),
                    )
                }
            }
            ConnectedChoiceGroup(
                    options =
                            listOf(
                                    ChoiceOption(
                                            value = HomeTextColor.WHITE,
                                            label = stringResource(R.string.widget_text_icon_color_white),
                                            icon = MaterialSymbols.LightMode,
                                    ),
                                    ChoiceOption(
                                            value = HomeTextColor.BLACK,
                                            label = stringResource(R.string.widget_text_icon_color_black),
                                            icon = MaterialSymbols.DarkMode,
                                    ),
                            ),
                    selected = effectiveSelectedColor,
                    onSelect = { color -> if (color != effectiveSelectedColor) onColorSelected(color) },
            )
    }
}

/**
 * The Home text colour used while the user hasn't chosen one. Decided the same way as on Home, and
 * rechecked on resume because the wallpaper or file access can change while the app is away.
 */
@Composable
internal fun rememberDefaultHomeTextColor(
        backgroundSource: BackgroundSource,
        customImageUri: String?,
        wallpaperBackgroundAlpha: Float,
): HomeTextColor {
    val context = LocalContext.current
    val themeIsDark = LocalAppIsDarkTheme.current
    val resumeKey = rememberResumeRefreshKey()
    val imageIsDark by produceState<Boolean?>(
            initialValue = null,
            backgroundSource,
            customImageUri,
            resumeKey,
    ) {
        value = WallpaperUtils.getBackgroundAppearance(context, backgroundSource, customImageUri)?.isDark
    }
    val systemWallpaperShown =
            backgroundSource == BackgroundSource.SYSTEM_WALLPAPER &&
                    (context as? MainActivity)?.canShowSystemWallpaperBackdrop == true
    val isDark =
            resolveImageBackgroundIsDark(
                    bitmapIsDark = imageIsDark,
                    unreadableSystemWallpaperShown = systemWallpaperShown,
                    systemWallpaperIsDark = rememberSystemWallpaperIsDark(systemWallpaperShown),
                    themeIsDark = themeIsDark,
                    wallpaperTintAlpha = wallpaperBackgroundAlpha,
            ) ?: themeIsDark
    return if (isDark) HomeTextColor.WHITE else HomeTextColor.BLACK
}

/** Compact layout applies the Home text colour to search results too, so its title says so. */
internal fun homeTextColorTitleRes(compactLayoutEnabled: Boolean): Int =
        if (compactLayoutEnabled) {
            R.string.settings_home_text_color_title_compact
        } else {
            R.string.settings_home_text_color_title
        }
