package com.eangly.khmer_calture.data.remote

import com.eangly.khmer_calture.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

interface ItemsApi {
    suspend fun fetchItemsJson(): String?
}

@Singleton
class OkHttpItemsApi @Inject constructor() : ItemsApi {
    private val baseUrl: String = BuildConfig.API_BASE_URL.trimEnd('/')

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
