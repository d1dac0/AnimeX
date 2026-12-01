package com.anilili.data.remote

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class AniZipEpisodeMetadataTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun `uses anime-local numbers and ignores specials in a split season`() {
        val mappings = json.decodeFromString<AniZipEpisodes>(
            """
            {
                "episodes": {
                    "S1": {"title":{"en":"Special"}},
                    "2": {"episodeNumber":14,"title":{"en":"Second"},"summary":"Anime-local synopsis","overview":"TVDB synopsis"},
                    "1": {
                        "episodeNumber":13,
                        "title":{"en":"First"},
                        "image":"https://example.invalid/episode-1.jpg",
                        "overview":"First episode synopsis"
                    }
                }
            }
            """.trimIndent(),
        )
        val episodes = mappings.toEpisodeMetadata()
        assertEquals(listOf(1.0, 2.0), episodes.map { it.number })
        assertEquals("First", episodes[0].title)
        assertEquals("https://example.invalid/episode-1.jpg", episodes[0].still)
        assertEquals(listOf("First episode synopsis", "Anime-local synopsis"), episodes.map { it.overview })
    }
}
