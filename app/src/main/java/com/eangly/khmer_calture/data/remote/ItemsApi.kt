package com.eangly.khmer_calture.data.remote

import com.eangly.khmer_calture.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/** Fetches the cultural items from the Khmer Culture API (khmer_calture_backend). */
interface ItemsApi {
    /** The `/api/v1/items` JSON, or null when no API is set up or it can't be reached. */
    suspend fun fetchItemsJson(): String?
}

/**
 * Calls the API at [BuildConfig.API_BASE_URL]: the backend on this computer for debug builds
 * (10.0.2.2 is the computer as seen from the emulator), none for release builds.
 */
@Singleton
class OkHttpItemsApi @Inject constructor() : ItemsApi {

    private val baseUrl: String = BuildConfig.API_BASE_URL.trimEnd('/')

    // Short timeouts: when the server is off, the app keeps its built-in items quickly.
    private val client by lazy {
        OkHttpClient.Builder()
            .connectTimeout(3, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .build()
    }

    override suspend fun fetchItemsJson(): String? {
        if (baseUrl.isBlank()) return null
        return withContext(Dispatchers.IO) {
            try {
                val request = Request.Builder().url("$baseUrl/api/v1/items").build()
                client.newCall(request).execute().use { response ->
                    if (response.isSuccessful) response.body.string() else null
                }
            } catch (e: Exception) {
                null
            }
        }
    }
}
