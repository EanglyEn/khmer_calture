package com.eangly.khmer_calture.data.music

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/** Reads YouTube Data API v3 `search.list` responses. Pure Kotlin, so it is easy to test. */
object YouTubeSearch {

    private val json = Json { ignoreUnknownKeys = true }

    /** Songs in a successful search response. Videos without an id are skipped. */
    fun parseSongs(body: String): List<Song> {
        val items = json.parseToJsonElement(body).jsonObject["items"]?.jsonArray ?: return emptyList()
        return items.mapNotNull { element ->
            val item = element.jsonObject
            val videoId = item["id"]?.jsonObject?.get("videoId")?.jsonPrimitive?.contentOrNull ?: return@mapNotNull null
            val snippet = item["snippet"]?.jsonObject ?: return@mapNotNull null
            Song(
                videoId = videoId,
                title = decodeEntities(snippet.string("title").orEmpty()),
                channel = decodeEntities(snippet.string("channelTitle").orEmpty()),
                thumbnailUrl = snippet["thumbnails"]?.jsonObject?.let { thumbs ->
                    listOf("high", "medium", "default").firstNotNullOfOrNull { size ->
                        thumbs[size]?.jsonObject?.string("url")
                    }
                },
            )
        }
    }

    /** True when an error response says the daily quota is used up. */
    fun isQuotaError(body: String): Boolean = runCatching {
        json.parseToJsonElement(body).jsonObject["error"]?.jsonObject?.get("errors")?.jsonArray
            ?.any { it.jsonObject.string("reason") in setOf("quotaExceeded", "dailyLimitExceeded", "rateLimitExceeded") }
            ?: false
    }.getOrDefault(false)

    /** YouTube returns titles HTML-escaped ("Sinn Sisamouth &amp; Ros Sereysothea", "&#39;"). */
    fun decodeEntities(text: String): String =
        Regex("&(#\\d+|#x[0-9a-fA-F]+|amp|lt|gt|quot|apos);").replace(text) { match ->
            when (val name = match.groupValues[1]) {
                "amp" -> "&"
                "lt" -> "<"
                "gt" -> ">"
                "quot" -> "\""
                "apos" -> "'"
                else -> {
                    val code = if (name.startsWith("#x")) name.drop(2).toInt(16) else name.drop(1).toInt()
                    String(Character.toChars(code))
                }
            }
        }

    private fun JsonObject.string(key: String): String? = this[key]?.jsonPrimitive?.contentOrNull
}
