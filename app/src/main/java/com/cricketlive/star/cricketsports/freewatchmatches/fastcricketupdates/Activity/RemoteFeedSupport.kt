package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity

import android.content.Context
import android.os.Handler
import android.os.Looper
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.CopyOnWriteArrayList

internal const val EXTRA_REMOTE_MATCH_ID = "remote_match_id"
private const val REMOTE_FEED_URL = "https://kologorako.online/cricketboloko.json"

private data class FeedStreamPayload(
    val name: String,
    val url: String,
)

private data class FeedMatchPayload(
    val id: String,
    val tournament: String,
    val matchName: String,
    val image: String,
    val streams: List<FeedStreamPayload>,
)

internal object RemoteFeedStore {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val pendingCallbacks = CopyOnWriteArrayList<(Result<List<MatchCard>>) -> Unit>()

    @Volatile
    private var cachedMatches: List<MatchCard> = emptyList()

    @Volatile
    private var isLoading = false

    fun peekMatches(): List<MatchCard> = cachedMatches

    fun findMatch(matchId: Int): MatchCard? = cachedMatches.firstOrNull { it.id == matchId }

    fun loadMatches(
        forceRefresh: Boolean = false,
        onResult: (Result<List<MatchCard>>) -> Unit,
    ) {
        val snapshot = cachedMatches
        if (snapshot.isNotEmpty() && !forceRefresh) {
            mainHandler.post { onResult(Result.success(snapshot)) }
            return
        }

        pendingCallbacks += onResult
        if (isLoading) return
        isLoading = true

        Thread {
            val result = runCatching {
                fetchFeed()
            }
            result.onSuccess { matches ->
                cachedMatches = matches
            }
            val callbacks = pendingCallbacks.toList()
            pendingCallbacks.clear()
            isLoading = false
            mainHandler.post {
                callbacks.forEach { callback -> callback(result) }
            }
        }.start()
    }

    private fun fetchFeed(): List<MatchCard> {
        val connection = (URL(REMOTE_FEED_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 15_000
            readTimeout = 15_000
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val responseCode = connection.responseCode
            if (responseCode !in 200..299) {
                throw IllegalStateException("Feed request failed with HTTP $responseCode")
            }
            val body = connection.inputStream.use { stream ->
                BufferedReader(InputStreamReader(stream)).use { reader ->
                    buildString {
                        var line: String? = reader.readLine()
                        while (line != null) {
                            append(line)
                            line = reader.readLine()
                        }
                    }
                }
            }
            parseFeed(body)
        } finally {
            connection.disconnect()
        }
    }

    private fun parseFeed(body: String): List<MatchCard> {
        val root = JSONObject(body)
        val matchesArray = root.optJSONArray("matches") ?: JSONArray()
        return buildList {
            for (index in 0 until matchesArray.length()) {
                val item = matchesArray.optJSONObject(index) ?: continue
                val payload = FeedMatchPayload(
                    id = item.optString("id").ifBlank { "match_$index" },
                    tournament = item.optString("tournament").ifBlank { "Live Cricket" },
                    matchName = item.optString("matchName").ifBlank { "Match ${index + 1}" },
                    image = item.optString("image"),
                    streams = parseStreams(item.optJSONArray("streams")),
                )
                add(payload.toMatchCard(index))
            }
        }
    }

    private fun parseStreams(streamsArray: JSONArray?): List<FeedStreamPayload> = buildList {
        if (streamsArray == null) return@buildList
        for (index in 0 until streamsArray.length()) {
            val item = streamsArray.optJSONObject(index) ?: continue
            val url = item.optString("url")
            if (url.isBlank()) continue
            add(
                FeedStreamPayload(
                    name = item.optString("name").ifBlank { "Link ${index + 1}" },
                    url = url,
                ),
            )
        }
    }

    private fun FeedMatchPayload.toMatchCard(index: Int): MatchCard {
        val (homeTeam, awayTeam) = splitTeams(matchName)
        return MatchCard(
            id = stableMatchId(id, matchName, index),
            title = matchName,
            series = tournament,
            venue = "Live streaming feed",
            dateLabel = "",
            timeLabel = "",
            status = if (streams.isEmpty()) {
                "Streaming links not yet available"
            } else {
                "${streams.size} streaming links available"
            },
            mode = MatchMode.LIVE,
            home = TeamLine(homeTeam, "", ""),
            away = TeamLine(awayTeam, "", ""),
            venueName = tournament,
            streams = streams.map { StreamOption(it.name, it.url) },
            isRemoteFeed = true,
        )
    }

    private fun splitTeams(matchName: String): Pair<String, String> {
        val separators = listOf(" vs ", " VS ", " Vs ", " v ", " V ", " versus ")
        val separator = separators.firstOrNull { matchName.contains(it) }
        return if (separator == null) {
            matchName to "Streaming"
        } else {
            val pieces = matchName.split(separator, limit = 2)
            pieces.first().trim() to pieces.getOrElse(1) { "Streaming" }.trim()
        }
    }

    private fun stableMatchId(rawId: String, matchName: String, index: Int): Int {
        val candidate = "$rawId|$matchName|$index".hashCode()
        return if (candidate == Int.MIN_VALUE) index + 1 else kotlin.math.abs(candidate)
    }
}

internal data class ParsedStreamSource(
    val playbackUrl: String,
    val tokenApi: String = "",
    val drmScheme: String = "",
    val drmLicense: String = "",
    val headers: Map<String, String> = emptyMap(),
)

internal fun parseStreamSource(rawUrl: String): ParsedStreamSource {
    if (rawUrl.isBlank()) return ParsedStreamSource(playbackUrl = "")

    val recognizedKeys = setOf(
        "drmscheme",
        "drmlicense",
        "tokenapi",
        "user-agent",
        "referer",
        "origin",
        "cookie",
        "authorization",
        "accept",
    )
    val multiPartKeys = setOf("drmlicense", "tokenapi")
    val baseParts = mutableListOf<String>()
    val values = linkedMapOf<String, String>()
    var activeKey: String? = null

    rawUrl.split("&").forEach { part ->
        val separatorIndex = part.indexOf('=')
        if (separatorIndex <= 0) {
            val key = activeKey
            if (key != null && key in multiPartKeys) {
                values[key] = values[key].orEmpty() + "&" + part
            } else if (part.isNotBlank()) {
                baseParts += part
            }
            return@forEach
        }

        val key = part.substring(0, separatorIndex).trim().lowercase()
        val value = part.substring(separatorIndex + 1).trim()
        if (key in recognizedKeys) {
            activeKey = key
            values[key] = value
        } else {
            if (activeKey in multiPartKeys) {
                values[activeKey!!] = values[activeKey].orEmpty() + "&" + part
            } else {
                activeKey = null
                baseParts += part
            }
        }
    }

    val playbackUrl = baseParts.joinToString("&").trim('&')
    val headers = buildMap {
        values["user-agent"]?.takeIf { it.isNotBlank() }?.let { put("User-Agent", it) }
        values["referer"]?.takeIf { it.isNotBlank() }?.let { put("Referer", it) }
        values["origin"]?.takeIf { it.isNotBlank() }?.let { put("Origin", it) }
        values["cookie"]?.takeIf { it.isNotBlank() }?.let { put("Cookie", it) }
        values["authorization"]?.takeIf { it.isNotBlank() }?.let { put("Authorization", it) }
        values["accept"]?.takeIf { it.isNotBlank() }?.let { put("Accept", it) }
    }

    return ParsedStreamSource(
        playbackUrl = playbackUrl.ifBlank { rawUrl },
        tokenApi = values["tokenapi"].orEmpty(),
        drmScheme = values["drmscheme"].orEmpty(),
        drmLicense = values["drmlicense"].orEmpty(),
        headers = headers,
    )
}

internal fun appendTokenToStreamUrl(url: String, token: String): String {
    if (url.isBlank() || token.isBlank()) return url
    val separator = if (url.contains("?")) "&" else "?"
    return "$url${separator}token=$token"
}

internal fun extractYouTubeId(url: String): String? {
    val normalized = url.trim()
    val patterns = listOf(
        Regex("""youtu\.be/([A-Za-z0-9_-]{6,})"""),
        Regex("""youtube\.com/watch\?v=([A-Za-z0-9_-]{6,})"""),
        Regex("""youtube\.com/embed/([A-Za-z0-9_-]{6,})"""),
        Regex("""youtube\.com/live/([A-Za-z0-9_-]{6,})"""),
        Regex("""youtube\.com/shorts/([A-Za-z0-9_-]{6,})"""),
    )
    return patterns.firstNotNullOfOrNull { regex ->
        regex.find(normalized)?.groupValues?.getOrNull(1)
    }
}

internal fun fetchTokenSync(tokenApi: String): String? {
    if (tokenApi.isBlank()) return null
    val connection = (URL(tokenApi).openConnection() as HttpURLConnection).apply {
        requestMethod = "GET"
        connectTimeout = 15_000
        readTimeout = 15_000
    }
    return try {
        if (connection.responseCode !in 200..299) return null
        connection.inputStream.use { stream ->
            BufferedReader(InputStreamReader(stream)).use { reader ->
                buildString {
                    var line = reader.readLine()
                    while (line != null) {
                        append(line)
                        line = reader.readLine()
                    }
                }.trim()
            }
        }.ifBlank { null }
    } catch (_: Exception) {
        null
    } finally {
        connection.disconnect()
    }
}
