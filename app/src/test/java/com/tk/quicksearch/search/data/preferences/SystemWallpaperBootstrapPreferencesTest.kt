package com.tk.quicksearch.search.data.preferences

import android.content.Context
import android.content.ContextWrapper
import android.content.SharedPreferences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SystemWallpaperBootstrapPreferencesTest {
    private val stored = InMemorySharedPreferences()
    private val context =
        object : ContextWrapper(null) {
            override fun getApplicationContext(): Context = this

            override fun getSharedPreferences(
                name: String?,
                mode: Int,
            ): SharedPreferences = stored
        }

    @Test
    fun isUnknownUntilRecorded() {
        assertNull(BootstrapPreferences.getSystemWallpaperIsDark(context))
    }

    @Test
    fun returnsTheLastRecordedValue() {
        BootstrapPreferences.setSystemWallpaperIsDark(context, true)
        assertEquals(true, BootstrapPreferences.getSystemWallpaperIsDark(context))

        BootstrapPreferences.setSystemWallpaperIsDark(context, false)
        assertEquals(false, BootstrapPreferences.getSystemWallpaperIsDark(context))
    }
}
