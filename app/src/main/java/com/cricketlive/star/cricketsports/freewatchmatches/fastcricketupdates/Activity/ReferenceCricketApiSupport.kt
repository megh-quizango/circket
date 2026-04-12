package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity

import android.util.Log
import android.os.Handler
import android.os.Looper
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

private const val CRICKET_GRAPHQL_URL = "https://apiv2.cricket.com/cricket"
private const val DEFAULT_FANTASY_BASE_URL = "http://cricket11.in.net/cricket/"
private const val DEFAULT_SCHEDULE_PAGE = 1
private const val REFERENCE_API_TAG = "ReferenceApi"
private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
private val referenceApiClient: OkHttpClient by lazy {
    OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true)
        .build()
}

private val scheduleCallbacks = mutableMapOf<MatchMode, MutableList<(Result<List<MatchCard>>) -> Unit>>()
private val scheduleLoadingModes = mutableSetOf<MatchMode>()
private val scheduleCache = mutableMapOf<MatchMode, List<MatchCard>>()
private val cachedMatchesById = linkedMapOf<Int, MatchCard>()
private val mainHandler = Handler(Looper.getMainLooper())

internal data class ReferenceFantasyCard(
    val id: String,
    val title: String,
    val bannerUrl: String,
)

internal object ReferenceFantasyStore {
    private val callbacks = mutableListOf<(Result<List<ReferenceFantasyCard>>) -> Unit>()

    @Volatile
    private var cachedCards: List<ReferenceFantasyCard> = emptyList()

    @Volatile
    private var loading: Boolean = false

    fun loadCards(
        forceRefresh: Boolean = false,
        onResult: (Result<List<ReferenceFantasyCard>>) -> Unit,
    ) {
        val snapshot = cachedCards
        if (snapshot.isNotEmpty() && !forceRefresh) {
            mainHandler.post { onResult(Result.success(snapshot)) }
            return
        }

        synchronized(this) {
            callbacks += onResult
            if (loading) return
            loading = true
        }

        Thread {
            val result = runCatching { fetchFantasyCards() }
            result.onFailure { Log.e(REFERENCE_API_TAG, "Fantasy fetch failed", it) }
            result.onSuccess { cards -> cachedCards = cards }
            val pending = synchronized(this) {
                loading = false
                callbacks.toList().also { callbacks.clear() }
            }
            mainHandler.post { pending.forEach { it(result) } }
        }.start()
    }

    private fun fetchFantasyCards(): List<ReferenceFantasyCard> {
        val baseUrl = Ad_SharedPref.getString(AdConstValue.App_Fantasy_Base_Url, DEFAULT_FANTASY_BASE_URL)
        val url = if (baseUrl.endsWith("/")) "${baseUrl}getdata" else "$baseUrl/getdata"
        Log.d(REFERENCE_API_TAG, "Fantasy request url=$url")
        val response = httpGet(url)
        logPayload("Fantasy response", response)
        val root = JSONObject(response)
        val resultArray = root.optJSONArray("ResultData")
            ?: root.optJSONObject("data")?.optJSONArray("ResultData")
            ?: JSONArray()

        return buildList {
            for (index in 0 until resultArray.length()) {
                val item = resultArray.optJSONObject(index) ?: continue
                val title = buildFantasyTitle(item, index)
                val bannerUrl = item.optString("prediction_img")
                    .split(',')
                    .map { it.trim() }
                    .firstOrNull { it.isNotBlank() }
                    .orEmpty()
                add(
                    ReferenceFantasyCard(
                        id = item.optString("a_id").ifBlank { item.optString("match_id").ifBlank { "fantasy_$index" } },
                        title = title,
                        bannerUrl = bannerUrl,
                    ),
                )
            }
        }.also { Log.d(REFERENCE_API_TAG, "Fantasy parsed cards=${it.size}") }
    }

    private fun buildFantasyTitle(item: JSONObject, index: Int): String {
        val team1 = firstTeamName(item.optJSONArray("team1data"))
        val team2 = firstTeamName(item.optJSONArray("team2data"))
        val matchup = listOf(team1, team2).filter { it.isNotBlank() }.joinToString(" vs ")
        if (matchup.isNotBlank()) return matchup

        val tournament = item.optString("tournament_name")
        if (tournament.isNotBlank()) return tournament

        val category = item.optString("category_name")
        if (category.isNotBlank()) return category

        return "Fantasy Team ${index + 1}"
    }

    private fun firstTeamName(data: JSONArray?): String {
        val team = data?.optJSONObject(0) ?: return ""
        return team.optString("team_short_name").ifBlank {
            team.optString("team_name")
        }
    }
}

internal object ReferenceCricketApiStore {
    fun findMatch(id: Int): MatchCard? = synchronized(cachedMatchesById) { cachedMatchesById[id] }

    fun loadMatches(
        mode: MatchMode,
        forceRefresh: Boolean = false,
        onResult: (Result<List<MatchCard>>) -> Unit,
    ) {
        val snapshot = synchronized(scheduleCache) { scheduleCache[mode] }
        if (!snapshot.isNullOrEmpty() && !forceRefresh) {
            mainHandler.post { onResult(Result.success(snapshot)) }
            return
        }

        synchronized(scheduleCallbacks) {
            scheduleCallbacks.getOrPut(mode) { mutableListOf() } += onResult
            if (!scheduleLoadingModes.add(mode)) return
        }

        Thread {
            val result = runCatching {
                when (mode) {
                    MatchMode.UPCOMING -> fetchUpcomingMatches()
                    MatchMode.LIVE -> fetchScheduleMatches(status = "live")
                    MatchMode.COMPLETE -> fetchScheduleMatches(status = "completed")
                }
            }
            result.onFailure { Log.e(REFERENCE_API_TAG, "Schedule fetch failed for mode=$mode", it) }
            result.onSuccess { matches ->
                synchronized(scheduleCache) { scheduleCache[mode] = matches }
                synchronized(cachedMatchesById) {
                    matches.forEach { cachedMatchesById[it.id] = it }
                }
                matches.forEachIndexed { index, match ->
                    Log.d(
                        REFERENCE_API_TAG,
                        "Parsed mode=$mode match[$index] id=${match.id} title=${match.title} series=${match.series} status=${match.status} home=${match.home.name}:${match.home.score} away=${match.away.name}:${match.away.score}",
                    )
                }
            }
            val pending = synchronized(scheduleCallbacks) {
                scheduleLoadingModes.remove(mode)
                scheduleCallbacks.remove(mode).orEmpty()
            }
            mainHandler.post { pending.forEach { it(result) } }
        }.start()
    }

    private fun fetchScheduleMatches(status: String): List<MatchCard> {
        val international = executeScheduleQuery("international", status)
        val domestic = executeScheduleQuery("domestic", status)
        return (international + domestic).distinctBy { it.id }
    }

    private fun fetchUpcomingMatches(): List<MatchCard> {
        val international = executeNewScheduleQuery("international", "upcoming", DEFAULT_SCHEDULE_PAGE)
        if (international.isNotEmpty()) return international.distinctBy { it.id }
        val domestic = executeNewScheduleQuery("domestic", "upcoming", DEFAULT_SCHEDULE_PAGE)
        return domestic.distinctBy { it.id }
    }

    private fun executeScheduleQuery(type: String, status: String): List<MatchCard> {
        val body = JSONObject().apply {
            put("operationName", "schedule")
            put("query", SCHEDULE_QUERY)
            put(
                "variables",
                JSONObject().apply {
                    put("type", type)
                    put("status", status)
                    put("page", DEFAULT_SCHEDULE_PAGE)
                },
            )
        }
        Log.d(REFERENCE_API_TAG, "Schedule request type=$type status=$status page=$DEFAULT_SCHEDULE_PAGE")
        logPayload("Schedule request body", body.toString())
        val response = httpPostJson(CRICKET_GRAPHQL_URL, body.toString())
        logPayload("Schedule response type=$type status=$status", response)
        val root = JSONObject(response)
        val schedule = root.optJSONObject("data")?.optJSONArray("schedule") ?: JSONArray()
        return buildList {
            for (index in 0 until schedule.length()) {
                val item = schedule.optJSONObject(index) ?: continue
                add(item.toMatchCard(mode = status.toMode(), fallbackType = type))
            }
        }.also { Log.d(REFERENCE_API_TAG, "Schedule parsed type=$type status=$status matches=${it.size}") }
    }

    private fun executeNewScheduleQuery(type: String, status: String, page: Int): List<MatchCard> {
        val body = JSONObject().apply {
            put("operationName", "newSchedule")
            put("query", NEW_SCHEDULE_QUERY)
            put(
                "variables",
                JSONObject().apply {
                    put("type", type)
                    put("status", status)
                    put("page", page)
                },
            )
        }
        Log.d(REFERENCE_API_TAG, "NewSchedule request type=$type status=$status page=$page")
        logPayload("NewSchedule request body", body.toString())
        val response = httpPostJson(CRICKET_GRAPHQL_URL, body.toString())
        logPayload("NewSchedule response type=$type status=$status", response)
        val root = JSONObject(response)
        val groups = root.optJSONObject("data")?.optJSONArray("newSchedule") ?: JSONArray()
        return buildList {
            for (groupIndex in 0 until groups.length()) {
                val group = groups.optJSONObject(groupIndex) ?: continue
                val matches = group.optJSONArray("matches") ?: JSONArray()
                for (matchIndex in 0 until matches.length()) {
                    val item = matches.optJSONObject(matchIndex) ?: continue
                    val mode = MatchMode.UPCOMING
                    add(item.toMatchCard(mode = mode, fallbackType = type))
                }
            }
        }.also { Log.d(REFERENCE_API_TAG, "NewSchedule parsed type=$type status=$status matches=${it.size}") }
    }
}

private fun JSONObject.toMatchCard(mode: MatchMode, fallbackType: String): MatchCard {
    val sourceMatchId = optString("matchID")
    val title = optString("matchName").ifBlank {
        val home = optString("homeTeamName")
        val away = optString("awayTeamName")
        listOf(home, away).filter { it.isNotBlank() }.joinToString(" vs ").ifBlank {
            optString("matchNumber").ifBlank { "Match" }
        }
    }
    val series = optString("seriesName").ifBlank { optString("league").ifBlank { fallbackType.replaceFirstChar(Char::titlecase) } }
    val venue = optString("venue").ifBlank { optString("startEndDate").ifBlank { "Cricket.com" } }
    val startDate = optString("startDate")
    val homeFallback = optString("homeTeamName")
    val awayFallback = optString("awayTeamName")
    val lines = parseTeamLines(optJSONArray("matchScore"), homeFallback, awayFallback)
    val statusText = optString("statusMessage")
        .ifBlank { optString("matchResult") }
        .ifBlank { optString("matchStatus") }
        .ifBlank { if (mode == MatchMode.UPCOMING) "Upcoming" else series }

    return MatchCard(
        id = stableReferenceId(sourceMatchId, title),
        title = title,
        series = series,
        venue = venue,
        dateLabel = formatReferenceDate(startDate),
        timeLabel = formatReferenceTime(startDate),
        status = statusText,
        mode = mode,
        home = lines.first,
        away = lines.second,
        playerOfMatch = optString("playerOfTheMatch").ifBlank { "Top Performer" },
        toss = optString("toss").ifBlank { "Toss information will appear here" },
        venueName = venue,
        sourceMatchId = sourceMatchId,
    )
}

private fun parseTeamLines(matchScore: JSONArray?, homeFallback: String, awayFallback: String): Pair<TeamLine, TeamLine> {
    val first = matchScore?.optJSONObject(0)
    val second = matchScore?.optJSONObject(1)
    return buildTeamLine(first, homeFallback) to buildTeamLine(second, awayFallback)
}

private fun buildTeamLine(teamObject: JSONObject?, fallbackName: String): TeamLine {
    val teamName = teamObject?.optString("teamFullName").takeUnless { it.isNullOrBlank() }
        ?: teamObject?.optString("teamShortName").takeUnless { it.isNullOrBlank() }
        ?: fallbackName.ifBlank { "TBD" }
    val innings = teamObject?.optJSONArray("teamScore") ?: JSONArray()
    var bestInning: JSONObject? = null
    for (index in 0 until innings.length()) {
        val inning = innings.optJSONObject(index) ?: continue
        if (bestInning == null || inning.optInt("inningNumber") >= bestInning!!.optInt("inningNumber")) {
            bestInning = inning
        }
    }
    val runs = bestInning?.optString("runsScored").orEmpty()
    val wickets = bestInning?.optString("wickets").orEmpty()
    val overs = bestInning?.optString("overs").orEmpty()
    val score = when {
        runs.isBlank() -> ""
        wickets.isBlank() -> runs
        else -> "$runs/$wickets"
    }
    return TeamLine(
        name = teamName,
        score = score,
        overs = overs.takeIf { it.isNotBlank() }?.let { "$it ov" }.orEmpty(),
    )
}

private fun stableReferenceId(rawId: String, title: String): Int {
    val parsed = rawId.toIntOrNull()
    if (parsed != null) return parsed
    val candidate = "$rawId|$title".hashCode()
    return if (candidate == Int.MIN_VALUE) 1 else kotlin.math.abs(candidate)
}

private fun formatReferenceDate(value: String): String {
    val date = parseReferenceDate(value) ?: return ""
    return SimpleDateFormat("MMM dd", Locale.ENGLISH).format(date)
}

private fun formatReferenceTime(value: String): String {
    val date = parseReferenceDate(value) ?: return ""
    return SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(date)
}

private fun parseReferenceDate(value: String): Date? {
    if (value.isBlank()) return null
    value.toLongOrNull()?.let { numeric ->
        val millis = if (numeric < 100_000_000_000L) numeric * 1000L else numeric
        return Date(millis)
    }

    val patterns = listOf(
        "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
        "yyyy-MM-dd'T'HH:mm:ss'Z'",
        "yyyy-MM-dd'T'HH:mm:ssXXX",
        "yyyy-MM-dd HH:mm:ss",
        "yyyy-MM-dd",
    )
    patterns.forEach { pattern ->
        runCatching {
            SimpleDateFormat(pattern, Locale.ENGLISH).apply {
                timeZone = java.util.TimeZone.getTimeZone("UTC")
            }.parse(value)
        }.getOrNull()?.let { return it }
    }
    return null
}

private fun modeFromStatus(status: String): MatchMode = when (status.lowercase(Locale.ENGLISH)) {
    "completed" -> MatchMode.COMPLETE
    "upcoming" -> MatchMode.UPCOMING
    else -> MatchMode.LIVE
}

private fun String.toMode(): MatchMode = modeFromStatus(this)

private fun httpGet(url: String): String {
    val request = Request.Builder()
        .url(url)
        .get()
        .header("Accept", "application/json")
        .build()
    referenceApiClient.newCall(request).execute().use { response ->
        val body = response.body?.string().orEmpty()
        Log.d(REFERENCE_API_TAG, "GET $url -> HTTP ${response.code}")
        if (!response.isSuccessful) error("GET $url failed with HTTP ${response.code}: $body")
        return body
    }
}

private fun httpPostJson(url: String, body: String): String {
    val request = Request.Builder()
        .url(url)
        .post(body.toRequestBody(JSON_MEDIA_TYPE))
        .header("Accept", "application/json")
        .header("Content-Type", "application/json")
        .build()
    referenceApiClient.newCall(request).execute().use { response ->
        val responseBody = response.body?.string().orEmpty()
        Log.d(REFERENCE_API_TAG, "POST $url -> HTTP ${response.code}")
        if (!response.isSuccessful) error("POST $url failed with HTTP ${response.code}: $responseBody")
        return responseBody
    }
}

private fun readText(stream: java.io.InputStream): String =
    BufferedReader(InputStreamReader(stream)).use { reader ->
        buildString {
            var line = reader.readLine()
            while (line != null) {
                append(line)
                line = reader.readLine()
            }
        }
    }

private fun logPayload(label: String, payload: String) {
    if (payload.isBlank()) {
        Log.d(REFERENCE_API_TAG, "$label: <empty>")
        return
    }
    val normalized = payload.trim()
    val chunkSize = 3000
    var index = 0
    var chunkNumber = 1
    while (index < normalized.length) {
        val end = minOf(index + chunkSize, normalized.length)
        Log.d(REFERENCE_API_TAG, "$label [$chunkNumber]: ${normalized.substring(index, end)}")
        index = end
        chunkNumber += 1
    }
}

private val SCHEDULE_QUERY = """
    query schedule(${"$"}type: String, ${"$"}status: String, ${"$"}page: Int) {
      schedule(type: ${"$"}type, status: ${"$"}status, page: ${"$"}page) {
        __typename
        seriesID
        displayFeatureMatchScoreCard
        currentinningsNo
        currentInningteamID
        currentInningsTeamName
        seriesName
        homeTeamName
        awayTeamName
        toss
        league
        startEndDate
        matchStatus
        matchID
        matchType
        statusMessage
        matchNumber
        venue
        matchResult
        startDate
        playerOfTheMatch
        playerID
        firstInningsTeamID
        secondInningsTeamID
        thirdInningsTeamID
        fourthInningsTeamID
        matchScore {
          __typename
          teamShortName
          teamID
          teamFullName
          teamScore {
            __typename
            inning
            inningNumber
            battingTeam
            runsScored
            wickets
            overs
            runRate
            battingSide
            teamID
            battingTeamShortName
            declared
            folowOn
          }
        }
        teamsWinProbability {
          __typename
          homeTeamShortName
          homeTeamPercentage
          awayTeamShortName
          awayTeamPercentage
          tiePercentage
        }
        isCricklyticsAvailable
        isLiveCriclyticsAvailable
        currentDay
        currentSession
        playing11Status
        isAbandoned
        rRunRate
        probable11Status
        IPLpolling {
          __typename
          name
          isPolling
          display
          isCompleted
          isAuctionStarted
        }
        isFantasyAvailable
        hasStatistics
        hasPoints
        isHomeMatchUpade
        content
        criclyticsButtonFlags {
          __typename
          featuredSeriesName
          isPlayerIndex
          isFinalFour
          tourID
          seriesName
        }
        matchName
      }
    }
""".trimIndent()

private val NEW_SCHEDULE_QUERY = """
    query newSchedule(${"$"}type: String!, ${"$"}status: String!, ${"$"}page: Int!) {
      newSchedule(type: ${"$"}type, status: ${"$"}status, page: ${"$"}page) {
        __typename
        seriesView
        seriesAvailable
        seriesID
        matchType
        seriesName
        matches {
          __typename
          seriesID
          league
          currentinningsNo
          currentInningsTeamName
          seriesName
          homeTeamName
          awayTeamName
          toss
          startEndDate
          matchStatus
          matchID
          matchType
          statusMessage
          matchNumber
          venue
          matchResult
          teamsWinProbability {
            __typename
            homeTeamShortName
            homeTeamPercentage
            awayTeamShortName
            awayTeamPercentage
            tiePercentage
          }
          matchScore {
            __typename
            teamShortName
            teamID
            teamFullName
            teamScore {
              __typename
              inning
              inningNumber
              battingTeam
              runsScored
              wickets
              overs
              runRate
              battingSide
              teamID
              battingTeamShortName
              declared
              folowOn
            }
          }
          startDate
          playerID
          playing11Status
          probable11Status
          playerOfTheMatch
          playerofTheMatchTeamShortName
          firstInningsTeamID
          secondInningsTeamID
          thirdInningsTeamID
          fourthInningsTeamID
          league
        }
      }
    }
""".trimIndent()
