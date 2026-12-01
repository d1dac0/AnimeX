package com.anilili.data.remote

import com.anilili.data.cache.AppCache
import com.anilili.data.model.EpisodeMetadata
import com.anilili.diagnostics.DiagnosticsLog
import com.anilili.ui.rethrowIfCancellation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request

@Serializable
internal data class AniZipImage(val coverType: String? = null, val url: String? = null)

@Serializable
internal data class AniZipMappings(val images: List<AniZipImage> = emptyList())

@Serializable
internal data class AniZipEpisodes(val episodes: Map<String, AniZipEpisode> = emptyMap())

@Serializable
internal data class AniZipEpisode(
    val title: Map<String, String?>? = null,
    val image: String? = null,
    val overview: String? = null,
    val summary: String? = null,
    val airDate: String? = null,
    val runtime: Int? = null,
)

internal fun AniZipEpisodes.toEpisodeMetadata(): List<EpisodeMetadata> =
    episodes.mapNotNull { (key, episode) ->
        // The map uses anime-local numbering. TVDB episodeNumber can continue across split cours.
        val number = key.toDoubleOrNull()?.takeIf { it.isFinite() && it > 0 } ?: return@mapNotNull null
        EpisodeMetadata(
            number = number,
            title = episode.title?.get("en")?.takeIf(String::isNotBlank),
            still = episode.image?.takeIf(String::isNotBlank),
            // The AniDB summary follows the anime's order even when TVDB's order differs.
            overview = episode.summary?.takeIf(String::isNotBlank) ?: episode.overview?.takeIf(String::isNotBlank),
            airDate = episode.airDate,
            runtime = episode.runtime?.takeIf { it > 0 },
        )
    }.sortedBy { it.number }

/** AniZip supplies artwork and episode metadata by AniList ID. */
class AniZipClient(
    private val client: OkHttpClient,
    private val json: Json,
    private val cache: AppCache,
) {
    /** TheTVDB's wide backdrop(s) for [anilistId], or empty. */
    suspend fun fanart(anilistId: Int): List<String> = withContext(Dispatchers.IO) {
        runCatching {
            cache.getOrFetch(
                key = "anizipfanart:v1:$anilistId",
                serializer = ListSerializer(String.serializer()),
                ttlMs = FANART_TTL_MS,
            ) { fetchFanart(anilistId) }
        }
            .onFailure { DiagnosticsLog.throwable("AniZip fanart failed id=$anilistId", it) }
            .getOrDefault(emptyList())
    }

    suspend fun episodes(anilistId: Int): List<EpisodeMetadata> = withContext(Dispatchers.IO) {
        runCatching {
            cache.getOrFetch(
                key = "anizip-episode-metadata:v1:$anilistId",
                serializer = ListSerializer(EpisodeMetadata.serializer()),
                ttlMs = EPISODES_TTL_MS,
            ) {
                fetchMapping(anilistId)?.let { json.decodeFromString<AniZipEpisodes>(it).toEpisodeMetadata() }
                    .orEmpty()
            }
        }
            .onFailure {
                it.rethrowIfCancellation()
                DiagnosticsLog.throwable("AniZip episodes failed id=$anilistId", it)
            }
            .getOrDefault(emptyList())
    }

    private fun fetchFanart(anilistId: Int): List<String> =
        fetchMapping(anilistId)?.let { json.decodeFromString<AniZipMappings>(it) }
            ?.images.orEmpty()
            .filter { it.coverType.equals("Fanart", ignoreCase = true) }
            .mapNotNull { it.url?.takeIf(String::isNotBlank) }
            .distinct()

    private fun fetchMapping(anilistId: Int): String? {
        val request = Request.Builder()
            .url("$API_BASE/mappings?anilist_id=$anilistId")
            .header("Accept", "application/json")
            .build()
        return client.newCall(request).execute().use { response ->
            when {
                response.code == 404 -> null
                !response.isSuccessful -> error("AniZip HTTP ${response.code}")
                else -> response.body?.string()
            }
        }
    }

    private companion object {
        const val API_BASE = "https://api.ani.zip"
        const val EPISODES_TTL_MS = 6L * 60 * 60 * 1000
        const val FANART_TTL_MS = 7L * 24 * 60 * 60 * 1000
    }
}
