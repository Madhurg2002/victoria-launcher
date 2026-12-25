// SPDX-License-Identifier: GPL-3.0-or-later
package dev.victorialauncher.data

import dev.victorialauncher.ui.theme.ThemePreset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Pins every default: Vica's chosen features on, the rest as upstream behaves. */
class FeatureDefaultsTest {
    @Test
    fun `added features start off`() {
        assertFalse(FeatureDefaults.DOTS_MODE)
        assertFalse(FeatureDefaults.NOTIFICATION_DIGEST)
        assertFalse(FeatureDefaults.FAVORITE_SWIPE_ACTIONS)
        assertFalse(FeatureDefaults.LIMIT_WIDGETS)
        assertFalse(FeatureDefaults.SUGGESTED_APPS)
        assertFalse(FeatureDefaults.USAGE_BREAKER_ENABLED)
        assertFalse(FeatureDefaults.CLOCK_GLANCE_LINE)
        assertFalse(FeatureDefaults.FOCUS_HOURS)
    }

    @Test
    fun `added choices keep their starting value`() {
        assertEquals(RecentAppsSource.ANYWHERE, FeatureDefaults.RECENTS_IN_SEARCH_SOURCE)
        assertEquals(ThemePreset.SYSTEM, FeatureDefaults.THEME_PRESET)
        assertEquals(30, FeatureDefaults.USAGE_BREAKER_LIMIT_MIN)
    }

    @Test
    fun `Vica turns on the features it uses`() {
        assertTrue(FeatureDefaults.TAGS_ENABLED)
        assertTrue(FeatureDefaults.TAG_ROWS_ENABLED)
        assertTrue(FeatureDefaults.TAG_SUGGESTIONS_ENABLED)
        assertTrue(FeatureDefaults.SEARCH_BOX_ONLY)
        assertTrue(FeatureDefaults.VOICE_SONG_BUTTONS)
        assertTrue(FeatureDefaults.RECENTS_IN_SEARCH)
        assertTrue(FeatureDefaults.POPUP_SHOW_NOTIFICATIONS)
        assertTrue(FeatureDefaults.POPUP_SHOW_ACTIONS)
        assertTrue(FeatureDefaults.NOTIFICATION_LINE_REPLY)
        assertTrue(FeatureDefaults.NOW_PLAYING_ONLY_LIVE)
        assertTrue(FeatureDefaults.FOLDER_SWIPE_MENU)
        assertTrue(FeatureDefaults.MUSIC_SUGGEST_ENABLED)
        assertTrue(FeatureDefaults.RELEASE_TO_LAUNCH)
        assertTrue(FeatureDefaults.NOW_PLAYING_ENABLED)
        assertTrue(FeatureDefaults.SWIPE_UP_OPENS_LIST)
        assertTrue(FeatureDefaults.SWIPE_UP_OPENS_SEARCH)
        assertTrue(FeatureDefaults.APPLIST_SEARCH_ENABLED)
    }
}
