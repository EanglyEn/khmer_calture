package com.eangly.khmer_calture.data.music

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import com.eangly.khmer_calture.BuildConfig
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import java.security.MessageDigest
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Searches YouTube (Data API v3, `search.list`) for embeddable videos. Each search costs 100 of
 * the free 10,000 daily quota units, so results are cached for the app session: searching the
 * same words again, or tapping a suggestion twice, costs nothing.
 *
 * Requests carry the app's package name and signing-certificate fingerprint, so the API key can
 * be restricted to this app in Google Cloud console (a key copied out of the APK is then useless).
 */
@Singleton
class YouTubeMusicRepository @Inject constructor(
    @ApplicationContext private val context: Context,
) : MusicRepository {

    private val apiKey: String = BuildConfig.YOUTUBE_API_KEY

    override val isAvailable: Boolean = apiKey.isNotBlank()

    private val client by lazy { OkHttpClient() }
    private val cache = object : LinkedHashMap<String, List<Song>>(32, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, List<Song>>) = size > 50
    }

    override suspend fun search(query: String): SongSearchResult {
        if (!isAvailable) return SongSearchResult.NotConfigured
        val key = query.trim().lowercase()
        if (key.isEmpty()) return SongSearchResult.Success(emptyList())
        synchronized(cache) { cache[key] }?.let { return SongSearchResult.Success(it) }

        return withContext(Dispatchers.IO) {
            val url = "https://www.googleapis.com/youtube/v3/search".toHttpUrl().newBuilder()
                .addQueryParameter("part", "snippet")
                .addQueryParameter("type", "video")
                // Only videos that may be played inside other apps.
                .addQueryParameter("videoEmbeddable", "true")
                .addQueryParameter("maxResults", "25")
                .addQueryParameter("regionCode", "KH")
                .addQueryParameter("relevanceLanguage", "km")
                .addQueryParameter("safeSearch", "strict")
                .addQueryParameter("q", query.trim())
                .addQueryParameter("key", apiKey)
                .build()
            val request = Request.Builder()
                .url(url)
                .header("X-Android-Package", context.packageName)
                .apply { signingCertSha1()?.let { header("X-Android-Cert", it) } }
                .build()
            try {
                client.newCall(request).execute().use { response ->
                    val body = response.body.string()
                    when {
                        response.isSuccessful -> {
                            val songs = YouTubeSearch.parseSongs(body)
                            synchronized(cache) { cache[key] = songs }
                            SongSearchResult.Success(songs)
                        }
                        YouTubeSearch.isQuotaError(body) -> SongSearchResult.QuotaExceeded
                        else -> SongSearchResult.Failed("HTTP ${response.code}")
                    }
                }
            } catch (e: Exception) {
                SongSearchResult.Failed(e.message)
            }
        }
    }

    /** SHA-1 of the app's signing certificate, as Google APIs expect for Android-restricted keys. */
    @Suppress("DEPRECATION")
    private fun signingCertSha1(): String? = runCatching {
        val pm = context.packageManager
        val signature = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            pm.getPackageInfo(context.packageName, PackageManager.GET_SIGNING_CERTIFICATES)
                .signingInfo?.apkContentsSigners?.firstOrNull()
        } else {
            pm.getPackageInfo(context.packageName, PackageManager.GET_SIGNATURES).signatures?.firstOrNull()
        } ?: return null
        MessageDigest.getInstance("SHA-1").digest(signature.toByteArray())
            .joinToString("") { "%02X".format(it) }
    }.getOrNull()
}
