package com.tk.quicksearch.shared.ui.theme

import com.tk.quicksearch.search.core.HomeTextColor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class HomeTextColorTest {
    private fun imageIsDark(
        bitmap: Boolean? = null,
        unreadable: Boolean = false,
        system: Boolean? = null,
        theme: Boolean = false,
        tint: Float = 0.5f,
    ) = resolveImageBackgroundIsDark(bitmap, unreadable, system, theme, tint)

    @Test
    fun `a readable image decides by itself`() {
        assertEquals(true, imageIsDark(bitmap = true, unreadable = true, system = false))
        assertEquals(false, imageIsDark(bitmap = false, unreadable = true, system = true, theme = true))
    }

    @Test
    fun `an unreadable system wallpaper follows its system colours, not the theme`() {
        assertEquals(true, imageIsDark(unreadable = true, system = true, theme = false))
        assertEquals(false, imageIsDark(unreadable = true, system = false, theme = true))
    }

    @Test
    fun `an unreadable system wallpaper without colours follows the theme`() {
        assertEquals(true, imageIsDark(unreadable = true, theme = true))
        assertEquals(false, imageIsDark(unreadable = true, theme = false))
    }

    @Test
    fun `a strong tint over an unreadable wallpaper follows the theme`() {
        assertEquals(false, imageIsDark(unreadable = true, system = true, theme = false, tint = 0.8f))
        assertEquals(true, imageIsDark(unreadable = true, system = false, theme = true, tint = 1f))
    }

    @Test
    fun `no image background stays null`() {
        assertNull(imageIsDark(system = true, theme = true))
        assertNull(resolveHomeBackgroundIsDark(null, HomeTextColor.WHITE))
    }

    @Test
    fun `the chosen text colour wins over the background`() {
        assertEquals(true, resolveHomeBackgroundIsDark(false, HomeTextColor.WHITE))
        assertEquals(false, resolveHomeBackgroundIsDark(true, HomeTextColor.BLACK))
        assertEquals(true, resolveHomeBackgroundIsDark(true, null))
        assertEquals(false, resolveHomeBackgroundIsDark(false, null))
    }

    @Test
    fun `the chosen text colour applies when the wallpaper cannot be read`() {
        val unknownWallpaper = imageIsDark(unreadable = true, theme = false)
        assertEquals(true, resolveHomeBackgroundIsDark(unknownWallpaper, HomeTextColor.WHITE))
    }
}
