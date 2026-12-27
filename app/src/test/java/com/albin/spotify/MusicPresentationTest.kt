package com.albin.spotify

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class MusicPresentationTest {
    private val song = Music("42", "Example", "<unknown>", 180000, "/Music/test", "content://art")

    @Test fun missingArtistIsFormattedOnlyForDisplay() {
        assertEquals("Unknown artist", song.artistLabel)
        assertEquals("Unknown artist", song.copy(singer = " ").artistLabel)
        assertEquals("Artist", song.copy(singer = "Artist").artistLabel)
        assertEquals("<unknown>", song.singer)
    }

    @Test fun savedTracksKeepTheirOriginalFieldsAndCover() {
        val gson = Gson()
        val saved = gson.toJson(song)
        assertFalse(saved.contains("artistLabel"))
        assertFalse(saved.contains("fallbackCover"))
        val restored = gson.fromJson(saved, Music::class.java)
        assertEquals(song, restored)
        assertEquals(song.fallbackCover, restored.fallbackCover)
    }
}
