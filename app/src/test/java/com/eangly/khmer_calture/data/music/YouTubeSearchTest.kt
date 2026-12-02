package com.eangly.khmer_calture.data.music

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class YouTubeSearchTest {

    private val response = """
        {
          "kind": "youtube#searchListResponse",
          "items": [
            {
              "id": { "kind": "youtube#video", "videoId": "abc123" },
              "snippet": {
                "title": "Sinn Sisamouth &amp; Ros Sereysothea - Champa Battambang",
                "channelTitle": "Khmer Oldies",
                "thumbnails": {
                  "default": { "url": "https://i.ytimg.com/vi/abc123/default.jpg" },
                  "high": { "url": "https://i.ytimg.com/vi/abc123/hqdefault.jpg" }
                }
              }
            },
            {
              "id": { "kind": "youtube#channel", "channelId": "UC123" },
              "snippet": { "title": "A channel, not a video", "channelTitle": "X" }
            },
            {
              "id": { "kind": "youtube#video", "videoId": "def456" },
              "snippet": { "title": "Pinpeat &#39;Sathukar&#39;", "channelTitle": "Royal Ballet", "thumbnails": {} }
            }
          ]
        }
    """.trimIndent()

    @Test
    fun parsesVideos_skipsNonVideos_andDecodesTitles() {
        val songs = YouTubeSearch.parseSongs(response)

        assertEquals(listOf("abc123", "def456"), songs.map { it.videoId })
        assertEquals("Sinn Sisamouth & Ros Sereysothea - Champa Battambang", songs[0].title)
        assertEquals("Khmer Oldies", songs[0].channel)
        assertEquals("https://i.ytimg.com/vi/abc123/hqdefault.jpg", songs[0].thumbnailUrl)
        assertEquals("Pinpeat 'Sathukar'", songs[1].title)
        assertEquals(null, songs[1].thumbnailUrl)
    }

    @Test
    fun emptyOrMissingItems_giveNoSongs() {
        assertTrue(YouTubeSearch.parseSongs("""{"items": []}""").isEmpty())
        assertTrue(YouTubeSearch.parseSongs("""{"kind": "youtube#searchListResponse"}""").isEmpty())
    }

    @Test
    fun recognisesQuotaErrors() {
        val quota = """{"error": {"code": 403, "errors": [{"reason": "quotaExceeded", "domain": "youtube.quota"}]}}"""
        val badKey = """{"error": {"code": 400, "errors": [{"reason": "badRequest"}]}}"""
        assertTrue(YouTubeSearch.isQuotaError(quota))
        assertFalse(YouTubeSearch.isQuotaError(badKey))
        assertFalse(YouTubeSearch.isQuotaError("not json"))
    }

    @Test
    fun decodesHtmlEntities() {
        assertEquals("Tom & Jerry <3 \"hi\" it's ខ", YouTubeSearch.decodeEntities("Tom &amp; Jerry &lt;3 &quot;hi&quot; it&#39;s &#x1781;"))
    }
}
