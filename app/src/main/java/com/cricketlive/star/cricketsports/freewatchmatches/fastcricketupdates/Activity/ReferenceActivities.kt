package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager.widget.ViewPager
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.BaseLayoutActivity
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.launchWithManualCustomTab
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.navigateBackWithInterstitial
import com.personal.sdk.FlowManage
import me.ibrahimsn.lib.SmoothBottomBar

private const val EXTRA_MATCH_ID = "reference_match_id"
private const val EXTRA_TOURNAMENT_ID = "reference_tournament_id"
private const val EXTRA_PLAYER_NAME = "reference_player_name"
private const val EXTRA_PLAYER_TEAM = "reference_player_team"
private const val EXTRA_STADIUM_ID = "reference_stadium_id"
private const val ARG_MODE = "mode"
private const val ARG_MATCH_ID = "match_id"
private const val ARG_TEAM = "team"
private const val ARG_PLAYER_TAB = "player_tab"

internal enum class MatchMode { LIVE, COMPLETE, UPCOMING }

internal data class TeamLine(
    val name: String,
    val score: String,
    val overs: String,
)

internal data class MatchCard(
    val id: Int,
    val title: String,
    val series: String,
    val venue: String,
    val dateLabel: String,
    val timeLabel: String,
    val status: String,
    val mode: MatchMode,
    val home: TeamLine,
    val away: TeamLine,
    val playerOfMatch: String = "Virat Kohli",
    val toss: String = "Mumbai Indians won the toss and chose to bat",
    val umpire: String = "Nitin Menon, Rod Tucker",
    val tvUmpire: String = "Anil Chaudhary",
    val referee: String = "Javagal Srinath",
    val venueName: String = "Wankhede Stadium",
    val streams: List<StreamOption> = emptyList(),
    val isRemoteFeed: Boolean = false,
    val sourceMatchId: String = "",
)

internal data class TournamentCard(
    val id: Int,
    val title: String,
)

internal data class StandingRow(
    val team: String,
    val played: Int,
    val won: Int,
    val lost: Int,
    val points: Int,
    val netRunRate: String,
)

internal data class PlayerEntry(
    val name: String,
    val team: String,
    val labelOne: String,
    val labelTwo: String,
    val labelThree: String? = null,
)

internal data class StadiumDetails(
    val id: Int,
    val title: String,
    val city: String,
    val capacity: String,
    val homeTeams: String,
    val homePlayers: String,
    val bowlingEnds: String,
)

internal object ReferenceCatalog {
    val tournaments = listOf(
        TournamentCard(1, "Indian Premier League"),
        TournamentCard(2, "ICC World Cup"),
        TournamentCard(3, "Asia Cup"),
        TournamentCard(4, "Champions Trophy"),
        TournamentCard(5, "Big Bash League"),
        TournamentCard(6, "The Hundred"),
    )

    private val liveMatches = listOf(
        MatchCard(
            id = 101,
            title = "Mumbai Indians vs Chennai Super Kings",
            series = "IPL 2026, Match 14",
            venue = "Wankhede Stadium, Mumbai",
            dateLabel = "Apr 02",
            timeLabel = "7:30 PM",
            status = "MI need 24 runs from 14 balls",
            mode = MatchMode.LIVE,
            home = TeamLine("Mumbai Indians", "168/4", "17.4 ov"),
            away = TeamLine("Chennai Super Kings", "191/7", "20.0 ov"),
            playerOfMatch = "Suryakumar Yadav",
        ),
        MatchCard(
            id = 102,
            title = "India vs Australia",
            series = "Bilateral ODI, Match 2",
            venue = "Eden Gardens, Kolkata",
            dateLabel = "Apr 03",
            timeLabel = "1:30 PM",
            status = "Australia trail by 38 runs",
            mode = MatchMode.LIVE,
            home = TeamLine("India", "284/8", "50.0 ov"),
            away = TeamLine("Australia", "246/6", "44.1 ov"),
            playerOfMatch = "Shubman Gill",
            venueName = "Eden Gardens",
        ),
    )

    private val completeMatches = listOf(
        MatchCard(
            id = 201,
            title = "Royal Challengers Bengaluru vs Rajasthan Royals",
            series = "IPL 2026, Match 12",
            venue = "M. Chinnaswamy Stadium, Bengaluru",
            dateLabel = "Apr 01",
            timeLabel = "7:30 PM",
            status = "RCB won by 7 wickets",
            mode = MatchMode.COMPLETE,
            home = TeamLine("Royal Challengers Bengaluru", "184/3", "18.5 ov"),
            away = TeamLine("Rajasthan Royals", "181/8", "20.0 ov"),
            playerOfMatch = "Virat Kohli",
            venueName = "M. Chinnaswamy Stadium",
        ),
        MatchCard(
            id = 202,
            title = "Pakistan vs New Zealand",
            series = "T20I Series, Match 1",
            venue = "Gaddafi Stadium, Lahore",
            dateLabel = "Mar 31",
            timeLabel = "8:00 PM",
            status = "New Zealand won by 4 runs",
            mode = MatchMode.COMPLETE,
            home = TeamLine("Pakistan", "176/8", "20.0 ov"),
            away = TeamLine("New Zealand", "180/6", "20.0 ov"),
            playerOfMatch = "Finn Allen",
            venueName = "Gaddafi Stadium",
        ),
    )

    private val upcomingMatches = listOf(
        MatchCard(
            id = 301,
            title = "Kolkata Knight Riders vs Sunrisers Hyderabad",
            series = "IPL 2026, Match 15",
            venue = "Eden Gardens, Kolkata",
            dateLabel = "Apr 04",
            timeLabel = "7:30 PM",
            status = "Match starts in 18h 20m",
            mode = MatchMode.UPCOMING,
            home = TeamLine("Kolkata Knight Riders", "", ""),
            away = TeamLine("Sunrisers Hyderabad", "", ""),
            venueName = "Eden Gardens",
        ),
        MatchCard(
            id = 302,
            title = "England vs South Africa",
            series = "Test Championship",
            venue = "Lord's, London",
            dateLabel = "Apr 05",
            timeLabel = "3:30 PM",
            status = "Starts tomorrow",
            mode = MatchMode.UPCOMING,
            home = TeamLine("England", "", ""),
            away = TeamLine("South Africa", "", ""),
            venueName = "Lord's",
        ),
    )

    val standings = listOf(
        StandingRow("MI", 6, 5, 1, 10, "+1.254"),
        StandingRow("CSK", 6, 4, 2, 8, "+0.874"),
        StandingRow("RCB", 6, 4, 2, 8, "+0.512"),
        StandingRow("KKR", 6, 3, 3, 6, "+0.201"),
        StandingRow("SRH", 6, 3, 3, 6, "-0.118"),
        StandingRow("RR", 6, 2, 4, 4, "-0.345"),
        StandingRow("DC", 6, 2, 4, 4, "-0.701"),
        StandingRow("PBKS", 6, 1, 5, 2, "-1.003"),
    )

    val battingStats = listOf(
        PlayerEntry("Virat Kohli", "RCB", "6", "6", "412"),
        PlayerEntry("Shubman Gill", "IND", "5", "5", "366"),
        PlayerEntry("Suryakumar Yadav", "MI", "6", "6", "341"),
        PlayerEntry("Ruturaj Gaikwad", "CSK", "6", "6", "318"),
        PlayerEntry("Jos Buttler", "RR", "6", "6", "295"),
        PlayerEntry("Babar Azam", "PAK", "4", "4", "271"),
    )

    val bowlingStats = listOf(
        PlayerEntry("Jasprit Bumrah", "MI", "6", "24.0", "14"),
        PlayerEntry("Pat Cummins", "AUS", "5", "19.0", "11"),
        PlayerEntry("Trent Boult", "RR", "6", "22.0", "10"),
        PlayerEntry("Kuldeep Yadav", "DC", "6", "21.2", "9"),
        PlayerEntry("Mitchell Starc", "KKR", "6", "20.0", "9"),
        PlayerEntry("Shaheen Afridi", "PAK", "4", "16.0", "8"),
    )

    val fieldingStats = listOf(
        PlayerEntry("Glenn Phillips", "NZ", "5", "9"),
        PlayerEntry("Ravindra Jadeja", "CSK", "6", "8"),
        PlayerEntry("Faf du Plessis", "RCB", "6", "7"),
        PlayerEntry("David Miller", "GT", "5", "6"),
        PlayerEntry("Ben Stokes", "ENG", "4", "5"),
        PlayerEntry("Marnus Labuschagne", "AUS", "5", "5"),
    )

    val stadiums = listOf(
        StadiumDetails(1, "Wankhede Stadium", "Mumbai", "33,000", "Mumbai Indians", "Rohit Sharma, Suryakumar Yadav", "Garware Pavilion End, Tata End"),
        StadiumDetails(2, "Eden Gardens", "Kolkata", "68,000", "Kolkata Knight Riders", "Shreyas Iyer, Rinku Singh", "High Court End, Pavilion End"),
        StadiumDetails(3, "M. Chinnaswamy Stadium", "Bengaluru", "40,000", "Royal Challengers Bengaluru", "Virat Kohli, Rajat Patidar", "Pavilion End, BEML End"),
    )

    fun matches(mode: MatchMode): List<MatchCard> = when (mode) {
        MatchMode.LIVE -> liveMatches
        MatchMode.COMPLETE -> completeMatches
        MatchMode.UPCOMING -> upcomingMatches
    }

    fun match(id: Int): MatchCard =
        ReferenceCricketApiStore.findMatch(id)
            ?: RemoteFeedStore.findMatch(id)
            ?: (liveMatches + completeMatches + upcomingMatches).firstOrNull { it.id == id }
            ?: liveMatches.first()

    fun stadium(id: Int): StadiumDetails = stadiums.firstOrNull { it.id == id } ?: stadiums.first()

    fun playersForTeam(teamName: String): List<String> = listOf(
        "$teamName Captain",
        "$teamName Opener",
        "$teamName Finisher",
        "$teamName All-Rounder",
        "$teamName Wicket Keeper",
        "$teamName Spinner",
        "$teamName Fast Bowler",
        "$teamName Strike Bowler",
        "$teamName Utility Player",
        "$teamName Impact Player",
        "$teamName Reserve",
    )

    fun commentary(match: MatchCard): List<String> = listOf(
        "19.6 ${match.home.name} finish the over with a boundary through extra cover.",
        "19.5 Tight yorker, just a single to long-off.",
        "19.4 Full toss and it disappears over deep mid-wicket for six.",
        "19.3 Slower ball, beaten outside off.",
        "19.2 Short and pulled behind square for four.",
        "19.1 Single to rotate strike as the chase tightens.",
    )
}

private fun View.show(show: Boolean) {
    visibility = if (show) View.VISIBLE else View.GONE
}

private fun TextView.enableMarquee() {
    isSelected = true
}

private fun ImageView.setPlaceholderFlag(index: Int) {
    setImageResource(if (index % 2 == 0) R.drawable.icon_flag else R.drawable.ic_flag)
}

private fun Context.openMatch(match: MatchCard) {
    if (match.isRemoteFeed) {
        launchScreen(
            Intent(this, LiveStreamingListActivity::class.java)
                .putExtra(EXTRA_REMOTE_MATCH_ID, match.id),
        )
        return
    }
    val activityClass = when (match.mode) {
        MatchMode.LIVE -> MatchLiveActivity::class.java
        MatchMode.COMPLETE -> MatchCompleteActivity::class.java
        MatchMode.UPCOMING -> MatchUpComingActivity::class.java
    }
    launchScreen(Intent(this, activityClass).putExtra(EXTRA_MATCH_ID, match.id))
}

private fun AppCompatActivity.bindBackButton(id: Int) {
    findViewById<View?>(id)?.setOnClickListener {
        navigateBackWithInterstitial(this)
    }
}

internal fun AppCompatActivity.showReferenceExitBottomSheet(onExit: () -> Unit = { finishAffinity() }) {
    val content = layoutInflater.inflate(R.layout.ad_exit_dialog, null, false)
    content.findViewById<View>(R.id.llExit)?.visibility = View.GONE
    content.findViewById<View>(R.id.llExit1)?.visibility = View.VISIBLE
    content.findViewById<View>(R.id.native_space_img)?.visibility = View.GONE
    FlowManage.showBannerAds(this, content.findViewById(R.id.native_container))

    val dialog = BottomSheetDialog(this, R.style.AD_CustomBottomSheetDialogTheme).apply {
        setContentView(content)
        setCancelable(true)
        setCanceledOnTouchOutside(true)
        setOnShowListener { sheetDialog ->
            val bottomSheet =
                (sheetDialog as? BottomSheetDialog)?.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
            bottomSheet?.let { BottomSheetBehavior.from(it).state = BottomSheetBehavior.STATE_EXPANDED }
        }
    }

    content.findViewById<View>(R.id.btn_exit)?.setOnClickListener {
        dialog.dismiss()
        onExit()
    }
    content.findViewById<View>(R.id.no)?.setOnClickListener { dialog.dismiss() }
    dialog.show()
}

private fun Context.launchScreen(intent: Intent) {
    if (this is AppCompatActivity) {
        launchWithManualCustomTab(this, intent)
    } else {
        startActivity(intent)
    }
}

class MainActivity : BaseLayoutActivity(R.layout.activity_main) {
    private val titles = listOf("Home", "Schedule", "Series", "More")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<ImageView>(R.id.img_back)?.apply {
            alpha = 0.35f
            setOnClickListener { handleBackNavigation() }
        }
        findViewById<TextView>(R.id.toptitle)?.text = titles.first()
        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val bottomBar = findViewById<SmoothBottomBar>(R.id.bottomNavigationView)
        viewPager.adapter = MainPagerAdapter(this)
        viewPager.isUserInputEnabled = false
        bottomBar.setOnItemSelectedListener { index ->
            viewPager.currentItem = index
        }
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                findViewById<TextView>(R.id.toptitle)?.text = titles[position]
                bottomBar.setItemActiveIndex(position)
            }
        })
        bottomBar.setItemActiveIndex(0)
    }

    override fun handleBackNavigation() {
        if (isTaskRoot) {
            showReferenceExitBottomSheet()
        } else {
            finishWithInterstitial()
        }
    }
}

class IplActivity : BaseLayoutActivity(R.layout.activity_ipl) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tournamentId = intent.getIntExtra(EXTRA_TOURNAMENT_ID, ReferenceCatalog.tournaments.first().id)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val viewPager = findViewById<ViewPager2>(R.id.view_pager)
        val title = ReferenceCatalog.tournaments.firstOrNull { it.id == tournamentId }?.title ?: "Series"
        findViewById<View>(R.id.lltoolBar)?.show(false)
        viewPager.adapter = SeriesPagerAdapter(this, tournamentId)
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = listOf(title, "Matches", "Standings", "Stadiums")[position]
        }.attach()
    }
}

class SchedulesActivity : BaseLayoutActivity(R.layout.activity_schedules) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<View>(R.id.lltoolBar)?.show(true)
        bindBackButton(R.id.img_back)
        findViewById<TextView>(R.id.txt_toolbar_title)?.text = "Upcoming Schedule"
        val viewPager = findViewById<ViewPager2>(R.id.frame_schedule)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout_schedule)
        viewPager.adapter = SchedulePagerAdapter(this)
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = listOf("Upcoming", "Live", "Results")[position]
        }.attach()
    }
}

class MatchLiveActivity : BaseLayoutActivity(R.layout.activity_match) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val match = ReferenceCatalog.match(intent.getIntExtra(EXTRA_MATCH_ID, 101))
        bindBackButton(R.id.img_back)
        findViewById<TextView>(R.id.txt_toolbar_title)?.text = match.title
        findViewById<TextView>(R.id.txt_ma_matchStatus)?.text = match.status
        findViewById<View>(R.id.ll_ma_live)?.show(true)
        findViewById<TextView>(R.id.txt_ma_live)?.text = getString(R.string.live)
        bindFeatureTeams(findViewById(R.id.rv_match_detail), match)
        bindMatchTabs(
            tabLayout = findViewById(R.id.TabLayout_ma),
            viewPager = findViewById(R.id.ViewPager_ma),
            titles = listOf("Summary", "Scorecard", "Commentary", "Info"),
            fragments = listOf(
                SummaryFragment.create(match.id),
                ScorecardFragment.create(match.id),
                CommentaryFragment.create(match.id),
                MatchInfoFragment.create(match.id),
            ),
        )
    }
}

class MatchCompleteActivity : BaseLayoutActivity(R.layout.activity_match_complete) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val match = ReferenceCatalog.match(intent.getIntExtra(EXTRA_MATCH_ID, 201))
        bindBackButton(R.id.img_back)
        findViewById<TextView>(R.id.txt_toolbar_title)?.text = match.title
        findViewById<TextView>(R.id.txt_mca_matchStatus)?.text = match.status
        findViewById<TextView>(R.id.txt_playerOfTheMatchName)?.text = match.playerOfMatch
        bindFeatureTeams(findViewById(R.id.rv_match_detail), match)
        bindMatchTabs(
            tabLayout = findViewById(R.id.tl_matchCompleteActivity),
            viewPager = findViewById(R.id.vp_matchCompleteActivity),
            titles = listOf("Summary", "Scorecard", "Info"),
            fragments = listOf(
                SummaryFragment.create(match.id),
                ScorecardFragment.create(match.id),
                MatchInfoFragment.create(match.id),
            ),
        )
    }
}

class MatchUpComingActivity : BaseLayoutActivity(R.layout.activity_match_up_coming) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val match = ReferenceCatalog.match(intent.getIntExtra(EXTRA_MATCH_ID, 301))
        bindBackButton(R.id.img_back)
        findViewById<TextView>(R.id.txt_toolbar_title)?.text = match.title
        findViewById<TextView>(R.id.txt_muca_h_team)?.text = match.home.name
        findViewById<TextView>(R.id.txt_muca_a_team)?.text = match.away.name
        findViewById<TextView>(R.id.txt_muca_h_score)?.text = match.dateLabel
        findViewById<TextView>(R.id.txt_muca_a_score)?.text = match.timeLabel
        findViewById<TextView>(R.id.txt_muca_matchStatus)?.text = match.status
        findViewById<ImageView>(R.id.img_muca_h_flag)?.setPlaceholderFlag(0)
        findViewById<ImageView>(R.id.img_muca_a_flag)?.setPlaceholderFlag(1)
        bindMatchTabs(
            tabLayout = findViewById(R.id.tabLayout_upComing),
            viewPager = findViewById(R.id.viewPager_upComing),
            titles = listOf("Preview", "Squads", "Venue"),
            fragments = listOf(
                MatchInfoFragment.create(match.id),
                TeamSquadFragment.create(match.home.name),
                StadiumInfoFragment.create(match.id),
            ),
        )
    }
}

class PlayerDetailActivity : BaseLayoutActivity(R.layout.activity_player_detail) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val playerName = intent.getStringExtra(EXTRA_PLAYER_NAME).orEmpty().ifBlank { "Virat Kohli" }
        val playerTeam = intent.getStringExtra(EXTRA_PLAYER_TEAM).orEmpty().ifBlank { "India / RCB" }
        bindBackButton(R.id.img_back)
        findViewById<ImageView>(R.id.img_home)?.setOnClickListener {
            launchScreen(Intent(this, MainActivity::class.java))
        }
        findViewById<TextView>(R.id.txt_player_name)?.text = playerName
        findViewById<TextView>(R.id.txt_player_age)?.text = "34 years • Batter"
        findViewById<TextView>(R.id.txt_player_country)?.text = playerTeam
        findViewById<TextView>(R.id.txt_player_battingStyle)?.text = "Right-hand bat"
        findViewById<TextView>(R.id.txt_player_bowlingStyle)?.text = "Right-arm medium"
        val pager = findViewById<ViewPager>(R.id.viewPage_player_state)
        val tabs = findViewById<TabLayout>(R.id.tab_player_state)
        pager.adapter = StaticFragmentPagerAdapter(
            supportFragmentManager,
            listOf(
                PlayerInfoFragment.create(playerName, playerTeam),
                PlayerStatFragment.create(playerName, "Batting"),
                PlayerStatFragment.create(playerName, "Bowling"),
                PlayerCareerFragment.create(playerName),
            ),
            listOf("Info", "Batting", "Bowling", "Career"),
        )
        tabs.setupWithViewPager(pager)
    }
}

class StadiumDetailActivity : BaseLayoutActivity(R.layout.activity_stadium_detail) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val details = ReferenceCatalog.stadium(intent.getIntExtra(EXTRA_STADIUM_ID, 1))
        bindBackButton(R.id.img_back)
        findViewById<ImageView>(R.id.img_home)?.setOnClickListener {
            launchScreen(Intent(this, MainActivity::class.java))
        }
        findViewById<TextView>(R.id.txt_toolbar_title)?.text = details.title
        findViewById<TextView>(R.id.txt_city)?.text = details.city
        findViewById<TextView>(R.id.txt_capacity)?.text = details.capacity
        findViewById<TextView>(R.id.txt_team_s_homeground)?.text = details.homeTeams
        findViewById<TextView>(R.id.txt_player_s_homeground)?.text = details.homePlayers
        findViewById<TextView>(R.id.txt_bowling_ends)?.text = details.bowlingEnds
        findViewById<View>(R.id.ll_stadium)?.show(true)
        listOf(
            R.id.ll_test_main to R.id.ll_test,
            R.id.ll_odi_main to R.id.ll_odi,
            R.id.ll_t20_main to R.id.ll_t20,
        ).forEach { (header, section) ->
            findViewById<View>(header)?.setOnClickListener {
                val target = findViewById<View>(section)
                target?.show(target.visibility != View.VISIBLE)
            }
        }
    }
}

class BattingStatsActivity : BaseLayoutActivity(R.layout.activity_batting_stats) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindBackButton(R.id.img_back)
        val hero = ReferenceCatalog.battingStats.first()
        findViewById<TextView>(R.id.txt_mostRun)?.text = hero.labelThree ?: "412"
        findViewById<TextView>(R.id.txt_mostRun_playerName)?.text = hero.name
        findViewById<TextView>(R.id.txt_mostRun_playerTeam)?.text = hero.team
        findViewById<TextView>(R.id.txt_number_topScorer)?.text = "108"
        findViewById<TextView>(R.id.txt_player_topScorer)?.text = hero.name
        findViewById<TextView>(R.id.txt_player_team_topScorer)?.text = hero.team
        findViewById<TextView>(R.id.txt_number_most50)?.text = "4"
        findViewById<TextView>(R.id.txt_player_most50)?.text = ReferenceCatalog.battingStats[1].name
        findViewById<TextView>(R.id.txt_player_team_most50)?.text = ReferenceCatalog.battingStats[1].team
        findViewById<TextView>(R.id.txt_most4s)?.text = "39"
        findViewById<TextView>(R.id.txt_most4s_playerName)?.text = ReferenceCatalog.battingStats[2].name
        findViewById<TextView>(R.id.txt_most4s_playerTeam)?.text = ReferenceCatalog.battingStats[2].team
        findViewById<TextView>(R.id.txt_most6s)?.text = "22"
        findViewById<TextView>(R.id.txt_most6s_playerName)?.text = ReferenceCatalog.battingStats[3].name
        findViewById<TextView>(R.id.txt_most6s_playerTeam)?.text = ReferenceCatalog.battingStats[3].team
        findViewById<TextView>(R.id.txt_bestAvg)?.text = "68.6"
        findViewById<TextView>(R.id.txt_bestAvg_playerName)?.text = ReferenceCatalog.battingStats[4].name
        findViewById<TextView>(R.id.txt_bestAvg_playerTeam)?.text = ReferenceCatalog.battingStats[4].team
        findViewById<TextView>(R.id.txt_bestSR)?.text = "156.8"
        findViewById<TextView>(R.id.txt_bestSR_playerName)?.text = ReferenceCatalog.battingStats[5].name
        findViewById<TextView>(R.id.txt_bestSR_playerTeam)?.text = ReferenceCatalog.battingStats[5].team
        listOf(
            R.id.card_most_runs,
            R.id.ll_highest_score,
            R.id.ll_most_50,
            R.id.card_most_4s,
            R.id.ll_most_6s,
            R.id.ll_best_avg,
            R.id.card_best_sr,
        ).forEach { id ->
            findViewById<View>(id)?.setOnClickListener { launchScreen(Intent(this, BattingActivity::class.java)) }
        }
    }
}

class BowlingStatsActivity : BaseLayoutActivity(R.layout.activity_bowling_stats) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindBackButton(R.id.img_back)
        listOf(
            R.id.ll_most_wickets,
            R.id.ll_best_figure,
            R.id.ll_best_avg,
            R.id.ll_best_sr,
            R.id.ll_best_eco,
            R.id.ll_3_wicket,
        ).forEach { findViewById<View>(it)?.show(true) }
        listOf(
            R.id.rv_most_wickets,
            R.id.rv_best_figure,
            R.id.rv_best_avg,
            R.id.rv_best_sr,
            R.id.rv_best_eco,
            R.id.rv_3_wicket,
        ).forEach { bindPlayerList(it, ReferenceCatalog.bowlingStats) }
    }
}

class FieldingStatsActivity : BaseLayoutActivity(R.layout.activity_fielding_stats) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindBackButton(R.id.img_back)
        listOf(R.id.ll_most_catches, R.id.ll_most_runout, R.id.ll_most_dismissal).forEach {
            findViewById<View>(it)?.show(true)
        }
        listOf(R.id.rv_most_catches, R.id.rv_most_runout, R.id.rv_most_dismissal).forEach {
            bindPlayerList(it, ReferenceCatalog.fieldingStats)
        }
    }
}

class BattingActivity : BaseLayoutActivity(R.layout.activity_batting) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindBackButton(R.id.img_back)
        listOf(
            R.id.ll_most_runs,
            R.id.ll_highest_score,
            R.id.ll_most_50,
            R.id.ll_most_4s,
            R.id.ll_most_6s,
            R.id.ll_best_avg,
            R.id.ll_best_sr,
        ).forEach { findViewById<View>(it)?.show(true) }
        listOf(
            R.id.rv_most_runs,
            R.id.rv_highest_score,
            R.id.rv_most_50,
            R.id.rv_most_4s,
            R.id.rv_most_6s,
            R.id.rv_best_avg,
            R.id.rv_best_sr,
        ).forEach { bindPlayerList(it, ReferenceCatalog.battingStats) }
    }
}

class BowlingActivity : BaseLayoutActivity(R.layout.activity_bowling) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindBackButton(R.id.img_back)
        listOf(
            R.id.ll_most_wickets,
            R.id.ll_best_figure,
            R.id.ll_best_avg,
            R.id.ll_best_sr,
            R.id.ll_best_eco,
            R.id.ll_3_wicket,
        ).forEach { findViewById<View>(it)?.show(true) }
        listOf(
            R.id.rv_most_wickets,
            R.id.rv_best_figure,
            R.id.rv_best_avg,
            R.id.rv_best_sr,
            R.id.rv_best_eco,
            R.id.rv_3_wicket,
        ).forEach { bindPlayerList(it, ReferenceCatalog.bowlingStats) }
    }
}

class FieldingActivity : BaseLayoutActivity(R.layout.activity_fielding) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindBackButton(R.id.img_back)
        listOf(R.id.ll_most_catches, R.id.ll_most_runout, R.id.ll_most_dismissal).forEach {
            findViewById<View>(it)?.show(true)
        }
        listOf(R.id.rv_most_catches, R.id.rv_most_runout, R.id.rv_most_dismissal).forEach {
            bindPlayerList(it, ReferenceCatalog.fieldingStats)
        }
    }
}

private fun AppCompatActivity.bindMatchTabs(
    tabLayout: TabLayout,
    viewPager: ViewPager,
    titles: List<String>,
    fragments: List<Fragment>,
) {
    viewPager.adapter = StaticFragmentPagerAdapter(supportFragmentManager, fragments, titles)
    tabLayout.setupWithViewPager(viewPager)
}

private class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment = when (position) {
        0 -> MatchListFragment.create(MatchMode.LIVE.name)
        1 -> ScheduleListFragment()
        2 -> TournamentGridFragment()
        else -> MoreOptionsFragment()
    }
}

private class SeriesPagerAdapter(
    activity: FragmentActivity,
    private val tournamentId: Int,
) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment = when (position) {
        0 -> MatchListFragment.create(MatchMode.LIVE.name)
        1 -> MatchListFragment.create(MatchMode.COMPLETE.name)
        2 -> StandingListFragment()
        else -> StadiumListFragment()
    }
}

private class SchedulePagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment = MatchListFragment.create(
        when (position) {
            0 -> MatchMode.UPCOMING.name
            1 -> MatchMode.LIVE.name
            else -> MatchMode.COMPLETE.name
        },
    )
}

private class StaticFragmentPagerAdapter(
    fm: FragmentManager,
    private val fragments: List<Fragment>,
    private val titles: List<String>,
) : FragmentPagerAdapter(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {
    override fun getCount(): Int = fragments.size

    override fun getItem(position: Int): Fragment = fragments[position]

    override fun getPageTitle(position: Int): CharSequence = titles[position]
}

class MatchListFragment : Fragment(R.layout.ipl_fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val mode = MatchMode.valueOf(requireArguments().getString(ARG_MODE, MatchMode.LIVE.name))
        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_home)
        val empty = view.findViewById<TextView>(R.id.txt_nodata)
        val progress = view.findViewById<ProgressBar>(R.id.progress_loading)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.show(false)
        progress.show(true)
        empty.show(false)
        ReferenceCricketApiStore.loadMatches(mode, forceRefresh = true) { result ->
            if (!isAdded) return@loadMatches
            val items = result.getOrElse { emptyList() }
            val keepLoading = items.isEmpty() && (mode == MatchMode.LIVE || mode == MatchMode.UPCOMING)
            recyclerView.adapter = MatchListAdapter(items) { requireActivity().openMatch(it) }
            recyclerView.show(items.isNotEmpty())
            progress.show(keepLoading)
            empty.text = when {
                items.isNotEmpty() -> ""
                mode == MatchMode.COMPLETE -> "No Results"
                mode == MatchMode.LIVE -> "Loading live matches..."
                else -> "Loading upcoming matches..."
            }
            empty.show(items.isEmpty() && mode == MatchMode.COMPLETE)
        }
    }

    companion object {
        fun create(mode: String) = MatchListFragment().apply {
            arguments = bundleOf(ARG_MODE to mode)
        }
    }
}

class TournamentGridFragment : Fragment(R.layout.ipl_fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_home)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        recyclerView.adapter = TournamentAdapter(ReferenceCatalog.tournaments) { tournament ->
            requireContext().launchScreen(
                Intent(requireContext(), IplActivity::class.java)
                    .putExtra(EXTRA_TOURNAMENT_ID, tournament.id),
            )
        }
    }
}

class ScheduleListFragment : Fragment(R.layout.ipl_fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_home)
        val empty = view.findViewById<TextView>(R.id.txt_nodata)
        val progress = view.findViewById<ProgressBar>(R.id.progress_loading)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.show(false)
        progress.show(true)
        empty.show(false)
        ReferenceCricketApiStore.loadMatches(MatchMode.UPCOMING, forceRefresh = true) { result ->
            if (!isAdded) return@loadMatches
            val items = result.getOrElse { emptyList() }
            recyclerView.adapter = ScheduleAdapter(items) { requireActivity().openMatch(it) }
            recyclerView.show(items.isNotEmpty())
            progress.show(items.isEmpty())
            empty.show(false)
        }
    }
}

class MoreOptionsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return androidx.recyclerview.widget.RecyclerView(requireContext()).apply {
            layoutManager = LinearLayoutManager(requireContext())
            setPadding(24, 24, 24, 24)
            adapter = MoreAdapter(listOf("Live Streaming", "Fantasy", "Series", "About App")) { label ->
                val intent = when (label) {
                    "Live Streaming" -> Intent(requireContext(), LiveStreamingListActivity::class.java)
                    "Fantasy" -> Intent(requireContext(), FantasyActivity::class.java)
                    "Series" -> Intent(requireContext(), TournamentListActivity::class.java)
                    else -> Intent(requireContext(), FirstPageActivity::class.java)
                }
                requireContext().launchScreen(intent)
            }
        }
    }
}

class SummaryFragment : Fragment(R.layout.ipl_fragment_summary) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val match = ReferenceCatalog.match(requireArguments().getInt(ARG_MATCH_ID))
        bindScoreSummary(view, match)
        view.findViewById<TextView>(R.id.tv_bats_men_1)?.text = "${match.home.name}*"
        view.findViewById<TextView>(R.id.tv_bats_r_1)?.text = "74"
        view.findViewById<TextView>(R.id.tv_bats_b_1)?.text = "46"
        view.findViewById<TextView>(R.id.tv_bats_4s_1)?.text = "8"
        view.findViewById<TextView>(R.id.tv_bats_6s_1)?.text = "3"
        view.findViewById<TextView>(R.id.tv_bats_sr_1)?.text = "160.8"
        view.findViewById<TextView>(R.id.tv_bats_men_2)?.text = match.away.name
        view.findViewById<TextView>(R.id.tv_bats_r_2)?.text = "42"
        view.findViewById<TextView>(R.id.tv_bats_b_2)?.text = "29"
        view.findViewById<TextView>(R.id.tv_bats_4s_2)?.text = "2"
        view.findViewById<TextView>(R.id.tv_bats_6s_2)?.text = "2"
        view.findViewById<TextView>(R.id.tv_bats_sr_2)?.text = "144.8"
        view.findViewById<TextView>(R.id.tv_bowls_nm_1)?.text = "Jasprit Bumrah"
        view.findViewById<TextView>(R.id.tv_bowls_o_1)?.text = "3.4"
        view.findViewById<TextView>(R.id.tv_bowls_m_1)?.text = "0"
        view.findViewById<TextView>(R.id.tv_bowls_r_1)?.text = "26"
        view.findViewById<TextView>(R.id.tv_bowls_w_1)?.text = "2"
        view.findViewById<TextView>(R.id.tv_bowls_ecom_1)?.text = "7.09"
        view.findViewById<TextView>(R.id.tv_partnship_1)?.text = "116 runs, 68 balls"
        view.findViewById<TextView>(R.id.tv_partnship_2)?.text = "Required run rate: 10.29"
        view.findViewById<TextView>(R.id.tv_home_squad)?.text = match.home.name
        view.findViewById<TextView>(R.id.tv_away_squad)?.text = match.away.name
        view.findViewById<TextView>(R.id.tv_home_team_full_nm)?.text = match.home.name
        view.findViewById<TextView>(R.id.tv_away_team_full_nm)?.text = match.away.name
        view.findViewById<TextView>(R.id.tv_match_date)?.text = "${match.dateLabel} • ${match.timeLabel}"
        view.findViewById<TextView>(R.id.tv_match_vanue)?.text = match.venue
        view.findViewById<TextView>(R.id.tv_match_toss)?.text = match.toss
        view.findViewById<TextView>(R.id.tv_match_umpire)?.text = match.umpire
        view.findViewById<TextView>(R.id.tv_match_tv_umpire)?.text = match.tvUmpire
        view.findViewById<TextView>(R.id.tv_match_referee)?.text = match.referee
        view.findViewById<View>(R.id.layout_home_team_squad)?.setOnClickListener {
            requireContext().launchScreen(
                Intent(
                    requireContext(),
                    com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.App_Query_Data.Activity.SquadsActivity::class.java,
                ).putExtra(EXTRA_MATCH_ID, match.id),
            )
        }
        view.findViewById<View>(R.id.layout_away_team_squad)?.setOnClickListener {
            requireContext().launchScreen(
                Intent(
                    requireContext(),
                    com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.App_Query_Data.Activity.SquadsActivity::class.java,
                ).putExtra(EXTRA_MATCH_ID, match.id),
            )
        }
        view.findViewById<View>(R.id.img_loading_spinner)?.show(false)
    }

    companion object {
        fun create(matchId: Int) = SummaryFragment().apply {
            arguments = bundleOf(ARG_MATCH_ID to matchId)
        }
    }
}

class ScorecardFragment : Fragment(R.layout.ipl_fragment_scorecard) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val matchId = requireArguments().getInt(ARG_MATCH_ID)
        val tabs = view.findViewById<TabLayout>(R.id.tabs_inning)
        val pager = view.findViewById<ViewPager>(R.id.viewPager_inning)
        pager.adapter = StaticFragmentPagerAdapter(
            childFragmentManager,
            listOf(InningFragment.create(1), InningFragment.create(2)),
            listOf("Inning 1", "Inning 2"),
        )
        tabs.setupWithViewPager(pager)
        view.findViewById<View>(R.id.progressBar)?.show(false)
    }

    companion object {
        fun create(matchId: Int) = ScorecardFragment().apply {
            arguments = bundleOf(ARG_MATCH_ID to matchId)
        }
    }
}

class InningFragment : Fragment(R.layout.ipl_fragmnet_inning) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val inning = requireArguments().getInt(ARG_PLAYER_TAB)
        view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_player_bats).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = ScoreLineAdapter(listOf("Rohit Sharma" to "56 (34)", "Suryakumar Yadav" to "74 (46)", "Tilak Varma" to "18 (11)"))
        }
        view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_player_bowls).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = ScoreLineAdapter(listOf("Jasprit Bumrah" to "3.4-0-26-2", "Gerald Coetzee" to "4-0-31-1", "Piyush Chawla" to "4-0-28-1"))
        }
        view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_fall_wickets).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = ScoreLineAdapter(listOf("1st wicket" to "45/1 (5.1)", "2nd wicket" to "112/2 (12.4)", "3rd wicket" to "147/3 (15.6)"))
        }
        view.findViewById<TextView>(R.id.tv_inning_extra_total)?.text = if (inning == 1) "10 (2w, 1nb, 2b, 5lb)" else "7 (3w, 0nb, 1b, 3lb)"
        view.findViewById<TextView>(R.id.tv_inning_runs)?.text = if (inning == 1) "191/7 (20.0 overs)" else "168/4 (17.4 overs)"
    }

    companion object {
        fun create(inning: Int) = InningFragment().apply {
            arguments = bundleOf(ARG_PLAYER_TAB to inning)
        }
    }
}

class CommentaryFragment : Fragment(R.layout.ipl_fragment_commentary) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val matchId = requireArguments().getInt(ARG_MATCH_ID)
        val tabs = view.findViewById<TabLayout>(R.id.tabs_comm)
        val pager = view.findViewById<ViewPager>(R.id.viewPager_comm)
        pager.adapter = StaticFragmentPagerAdapter(
            childFragmentManager,
            listOf(CommentaryListFragment.create(matchId), CommentaryListFragment.create(matchId)),
            listOf("Ball By Ball", "Key Moments"),
        )
        tabs.setupWithViewPager(pager)
    }

    companion object {
        fun create(matchId: Int) = CommentaryFragment().apply {
            arguments = bundleOf(ARG_MATCH_ID to matchId)
        }
    }
}

class CommentaryListFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return androidx.recyclerview.widget.RecyclerView(requireContext()).apply {
            layoutManager = LinearLayoutManager(requireContext())
            val match = ReferenceCatalog.match(requireArguments().getInt(ARG_MATCH_ID))
            adapter = CommentaryAdapter(ReferenceCatalog.commentary(match))
        }
    }

    companion object {
        fun create(matchId: Int) = CommentaryListFragment().apply {
            arguments = bundleOf(ARG_MATCH_ID to matchId)
        }
    }
}

class MatchInfoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val match = ReferenceCatalog.match(requireArguments().getInt(ARG_MATCH_ID))
        val scrollView = ScrollView(requireContext())
        val content = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 24, 32, 32)
            setBackgroundColor(resources.getColor(R.color.app_color, null))
        }
        listOf(
            "Series" to match.series,
            "Venue" to match.venue,
            "Date" to "${match.dateLabel} • ${match.timeLabel}",
            "Status" to match.status,
            "Toss" to match.toss,
            "Umpires" to match.umpire,
            "TV Umpire" to match.tvUmpire,
            "Referee" to match.referee,
        ).forEach { (label, value) ->
            content.addView(
                LinearLayout(requireContext()).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(0, 18, 0, 18)
                    addView(TextView(context).apply {
                        text = label
                        setTextColor(resources.getColor(R.color.colorMainVerient, null))
                        setTypeface(typeface, Typeface.BOLD)
                    })
                    addView(TextView(context).apply {
                        text = value
                        setTextColor(resources.getColor(R.color.white, null))
                    })
                },
            )
        }
        scrollView.addView(content)
        return scrollView
    }

    companion object {
        fun create(matchId: Int) = MatchInfoFragment().apply {
            arguments = bundleOf(ARG_MATCH_ID to matchId)
        }
    }
}

class StadiumInfoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val match = ReferenceCatalog.match(requireArguments().getInt(ARG_MATCH_ID))
        return LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            gravity = Gravity.CENTER
            addView(TextView(context).apply {
                text = "Venue"
                textSize = 18f
                setTypeface(typeface, Typeface.BOLD)
                setTextColor(resources.getColor(R.color.white, null))
            })
            addView(TextView(context).apply {
                text = match.venue
                gravity = Gravity.CENTER
                textSize = 14f
                setPadding(0, 16, 0, 24)
                setTextColor(resources.getColor(R.color.white, null))
            })
            addView(TextView(context).apply {
                text = "Open Stadium Details"
                setPadding(24, 16, 24, 16)
                setBackgroundResource(R.drawable.back_round_10)
                setTextColor(resources.getColor(R.color.dark, null))
                setOnClickListener {
                    requireContext().launchScreen(
                        Intent(requireContext(), StadiumDetailActivity::class.java).putExtra(EXTRA_STADIUM_ID, 1),
                    )
                }
            })
        }
    }

    companion object {
        fun create(matchId: Int) = StadiumInfoFragment().apply {
            arguments = bundleOf(ARG_MATCH_ID to matchId)
        }
    }
}

class TeamSquadFragment : Fragment(R.layout.ipl_fragment_squad) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val team = requireArguments().getString(ARG_TEAM).orEmpty()
        view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerview_squad).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = SquadPlayerAdapter(ReferenceCatalog.playersForTeam(team)) { player ->
                requireContext().launchScreen(
                    Intent(requireContext(), PlayerDetailActivity::class.java)
                        .putExtra(EXTRA_PLAYER_NAME, player)
                        .putExtra(EXTRA_PLAYER_TEAM, team),
                )
            }
        }
    }

    companion object {
        fun create(team: String) = TeamSquadFragment().apply {
            arguments = bundleOf(ARG_TEAM to team)
        }
    }
}

class StandingListFragment : Fragment(R.layout.ipl_activity_standings) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<View>(R.id.layout_not_available)?.show(false)
        view.findViewById<View>(R.id.layout_no_internet)?.show(false)
        view.findViewById<View>(R.id.img_loading_spinner)?.show(false)
        view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_standings).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = StandingAdapter(ReferenceCatalog.standings)
        }
    }
}

class StadiumListFragment : Fragment(R.layout.ipl_fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView_home).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = StadiumAdapter(ReferenceCatalog.stadiums) { stadium ->
                requireContext().launchScreen(
                    Intent(requireContext(), StadiumDetailActivity::class.java).putExtra(EXTRA_STADIUM_ID, stadium.id),
                )
            }
        }
    }
}

class PlayerInfoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val playerName = requireArguments().getString(EXTRA_PLAYER_NAME).orEmpty()
        val team = requireArguments().getString(EXTRA_PLAYER_TEAM).orEmpty()
        return ScrollView(requireContext()).apply {
            addView(
                LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(32, 24, 32, 32)
                    addView(TextView(context).apply {
                        text = "$playerName is one of the headline players in the current $team setup."
                        textSize = 15f
                        setTextColor(resources.getColor(R.color.white, null))
                    })
                    addView(TextView(context).apply {
                        text = "Role: Top-order batter\nBatting: Right-hand bat\nBowling: Right-arm medium\nRecent Form: 74, 61, 108, 42"
                        setPadding(0, 24, 0, 0)
                        setTextColor(resources.getColor(R.color.colorMainVerient, null))
                    })
                },
            )
        }
    }

    companion object {
        fun create(player: String, team: String) = PlayerInfoFragment().apply {
            arguments = bundleOf(EXTRA_PLAYER_NAME to player, EXTRA_PLAYER_TEAM to team)
        }
    }
}

class PlayerStatFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val label = requireArguments().getString(ARG_PLAYER_TAB).orEmpty()
        return androidx.recyclerview.widget.RecyclerView(requireContext()).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = MoreAdapter(
                if (label == "Batting") {
                    listOf("Most Runs", "Highest Score", "Best Average", "Best Strike Rate")
                } else {
                    listOf("Most Wickets", "Best Figures", "Best Economy", "Best Strike Rate")
                },
            ) {
                val target = if (label == "Batting") BattingActivity::class.java else BowlingActivity::class.java
                requireContext().launchScreen(Intent(requireContext(), target))
            }
        }
    }

    companion object {
        fun create(player: String, tab: String) = PlayerStatFragment().apply {
            arguments = bundleOf(EXTRA_PLAYER_NAME to player, ARG_PLAYER_TAB to tab)
        }
    }
}

class PlayerCareerFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            addView(TextView(context).apply {
                text = "Career Snapshot"
                textSize = 18f
                setTypeface(typeface, Typeface.BOLD)
                setTextColor(resources.getColor(R.color.white, null))
            })
            addView(TextView(context).apply {
                text = "Tests: 113 matches\nODIs: 302 matches\nT20Is: 121 matches\nCareer Runs: 26,000+\nCareer Hundreds: 80+"
                setPadding(0, 20, 0, 0)
                setTextColor(resources.getColor(R.color.colorMainVerient, null))
            })
        }
    }

    companion object {
        fun create(player: String) = PlayerCareerFragment().apply {
            arguments = bundleOf(EXTRA_PLAYER_NAME to player)
        }
    }
}

private fun bindScoreSummary(root: View, match: MatchCard) {
    root.findViewById<TextView>(R.id.MT_Series_name_tv)?.text = match.series
    root.findViewById<TextView>(R.id.MT_result_tv)?.text = match.status
    root.findViewById<TextView>(R.id.MT_T1_name)?.text = match.home.name
    root.findViewById<TextView>(R.id.MT_T1_score)?.text = match.home.score.ifBlank { "TBD" }
    root.findViewById<TextView>(R.id.MT_T1_ovs)?.text = match.home.overs.ifBlank { match.dateLabel }
    root.findViewById<TextView>(R.id.MT_T2_name)?.text = match.away.name
    root.findViewById<TextView>(R.id.MT_T2_score)?.text = match.away.score.ifBlank { "TBD" }
    root.findViewById<TextView>(R.id.MT_T2_ovs)?.text = match.away.overs.ifBlank { match.timeLabel }
    root.findViewById<TextView>(R.id.MT_type)?.text = match.series.substringAfter(',').trim()
    root.findViewById<TextView>(R.id.MT_won_tv)?.text = match.status
    root.findViewById<ImageView>(R.id.MT_iv_flag1)?.setPlaceholderFlag(0)
    root.findViewById<ImageView>(R.id.MT_iv_flag2)?.setPlaceholderFlag(1)
}

private fun AppCompatActivity.bindFeatureTeams(recyclerView: androidx.recyclerview.widget.RecyclerView, match: MatchCard) {
    recyclerView.layoutManager = LinearLayoutManager(this)
    recyclerView.adapter = FeatureTeamAdapter(listOf(match.home, match.away)) {
        launchScreen(
            Intent(this, PlayerDetailActivity::class.java)
                .putExtra(EXTRA_PLAYER_NAME, if (it == 0) match.playerOfMatch else match.away.name + " Captain")
                .putExtra(EXTRA_PLAYER_TEAM, if (it == 0) match.home.name else match.away.name),
            )
    }
}

private fun AppCompatActivity.bindPlayerList(recyclerId: Int, players: List<PlayerEntry>) {
    findViewById<androidx.recyclerview.widget.RecyclerView?>(recyclerId)?.apply {
        layoutManager = LinearLayoutManager(this@bindPlayerList)
        adapter = PlayerEntryAdapter(players) { player ->
            launchScreen(
                Intent(this@bindPlayerList, PlayerDetailActivity::class.java)
                    .putExtra(EXTRA_PLAYER_NAME, player.name)
                    .putExtra(EXTRA_PLAYER_TEAM, player.team),
            )
        }
    }
}

private class MatchListAdapter(
    private val items: List<MatchCard>,
    private val onClick: (MatchCard) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<MatchCardHolder>() {
    override fun getItemViewType(position: Int): Int = when (items[position].mode) {
        MatchMode.LIVE -> R.layout.view_match_item
        MatchMode.COMPLETE -> R.layout.view_current_match
        MatchMode.UPCOMING -> R.layout.view_upcoming_match
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchCardHolder =
        MatchCardHolder(LayoutInflater.from(parent.context).inflate(viewType, parent, false))

    override fun onBindViewHolder(holder: MatchCardHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size
}

private class MatchCardHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: MatchCard, onClick: (MatchCard) -> Unit) {
        val clickListener = View.OnClickListener { onClick(item) }
        itemView.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.card_match_item)?.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.ly_current_mt)?.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.frame)?.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.click)?.setOnClickListener(clickListener)
        itemView.findViewById<TextView?>(R.id.MT_Series_name_tv)?.text = item.series
        itemView.findViewById<TextView?>(R.id.MT_result_tv)?.text = item.status
        itemView.findViewById<TextView?>(R.id.MT_T1_name)?.text = item.home.name
        itemView.findViewById<TextView?>(R.id.MT_T1_score)?.text = item.home.score.ifBlank { item.dateLabel }
        itemView.findViewById<TextView?>(R.id.MT_T1_ovs)?.text = item.home.overs.ifBlank { item.timeLabel }
        itemView.findViewById<TextView?>(R.id.MT_T2_name)?.text = item.away.name
        itemView.findViewById<TextView?>(R.id.MT_T2_score)?.text = item.away.score.ifBlank { item.dateLabel }
        itemView.findViewById<TextView?>(R.id.MT_T2_ovs)?.text = item.away.overs.ifBlank { item.timeLabel }
        itemView.findViewById<TextView?>(R.id.MT_type)?.text = item.series
        itemView.findViewById<TextView?>(R.id.MT_won_tv)?.text = item.status
        itemView.findViewById<ImageView?>(R.id.MT_iv_flag1)?.setPlaceholderFlag(0)
        itemView.findViewById<ImageView?>(R.id.MT_iv_flag2)?.setPlaceholderFlag(1)
        itemView.findViewById<TextView?>(R.id.tv_result_text)?.text = item.series
        itemView.findViewById<TextView?>(R.id.tv_home_team_nm)?.text = item.home.name
        itemView.findViewById<TextView?>(R.id.tv_away_team_nm)?.text = item.away.name
        itemView.findViewById<TextView?>(R.id.tv_series_name)?.text = item.title
        itemView.findViewById<TextView?>(R.id.tv_match_place)?.text = item.venue
        itemView.findViewById<ImageView?>(R.id.img_home_team)?.setPlaceholderFlag(0)
        itemView.findViewById<ImageView?>(R.id.img_away_team)?.setPlaceholderFlag(1)
    }
}

private class ScheduleAdapter(
    private val items: List<MatchCard>,
    private val onClick: (MatchCard) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<ScheduleHolder>() {
    override fun getItemViewType(position: Int): Int =
        if (items[position].mode == MatchMode.UPCOMING) R.layout.item_schedule_match else R.layout.item_schedule_live_match

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScheduleHolder =
        ScheduleHolder(LayoutInflater.from(parent.context).inflate(viewType, parent, false))

    override fun onBindViewHolder(holder: ScheduleHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size
}

private class ScheduleHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: MatchCard, onClick: (MatchCard) -> Unit) {
        val clickListener = View.OnClickListener { onClick(item) }
        itemView.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.card_match_item)?.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.ly_current_mt)?.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.frame)?.setOnClickListener(clickListener)
        itemView.findViewById<View?>(R.id.click)?.setOnClickListener(clickListener)
        itemView.findViewById<TextView?>(R.id.txt_item_series)?.text = item.series
        itemView.findViewById<TextView?>(R.id.txt_item_matchNo)?.text = item.title
        itemView.findViewById<TextView?>(R.id.txt_item_venue)?.text = item.venue
        itemView.findViewById<TextView?>(R.id.txt_item_h_team)?.text = item.home.name
        itemView.findViewById<TextView?>(R.id.txt_item_a_team)?.text = item.away.name
        itemView.findViewById<TextView?>(R.id.txt_item_date)?.text = item.dateLabel
        itemView.findViewById<TextView?>(R.id.txt_item_time)?.text = item.timeLabel
        itemView.findViewById<TextView?>(R.id.txt_item_matchStatus)?.text = item.status
        itemView.findViewById<TextView?>(R.id.txt_item_ups_matchStatus)?.text = item.status
        itemView.findViewById<TextView?>(R.id.txt_item_ups_h_team)?.text = item.home.name
        itemView.findViewById<TextView?>(R.id.txt_item_ups_a_team)?.text = item.away.name
        itemView.findViewById<TextView?>(R.id.txt_item_ups_h_score)?.text = item.dateLabel
        itemView.findViewById<TextView?>(R.id.txt_item_ups_a_score)?.text = item.timeLabel
        itemView.findViewById<TextView?>(R.id.txt_item_ups_time)?.text = item.status
        itemView.findViewById<TextView?>(R.id.txt_item_ups_venue)?.text = item.venue
        itemView.findViewById<ImageView?>(R.id.img_item_h_flag)?.setPlaceholderFlag(0)
        itemView.findViewById<ImageView?>(R.id.img_item_a_flag)?.setPlaceholderFlag(1)
        itemView.findViewById<ImageView?>(R.id.img_item_ups_h_flag)?.setPlaceholderFlag(0)
        itemView.findViewById<ImageView?>(R.id.img_item_ups_a_flag)?.setPlaceholderFlag(1)
    }
}

private class TournamentAdapter(
    private val items: List<TournamentCard>,
    private val onClick: (TournamentCard) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<TournamentHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TournamentHolder =
        TournamentHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_tournament, parent, false))

    override fun onBindViewHolder(holder: TournamentHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size
}

private class TournamentHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: TournamentCard, onClick: (TournamentCard) -> Unit) {
        itemView.findViewById<TextView>(R.id.tvTitle)?.apply {
            text = item.title
            enableMarquee()
        }
        itemView.findViewById<ImageView>(R.id.ivImg)?.setImageResource(R.drawable.ic_splash_logo)
        itemView.setOnClickListener { onClick(item) }
    }
}

private class StandingAdapter(
    private val rows: List<StandingRow>,
) : androidx.recyclerview.widget.RecyclerView.Adapter<StandingHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StandingHolder =
        StandingHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_point_table, parent, false))

    override fun onBindViewHolder(holder: StandingHolder, position: Int) {
        holder.bind(rows[position], position)
    }

    override fun getItemCount(): Int = rows.size
}

private class StandingHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(row: StandingRow, index: Int) {
        itemView.findViewById<ImageView>(R.id.img_item_flag)?.setPlaceholderFlag(index)
        itemView.findViewById<TextView>(R.id.txt_team_name)?.text = row.team
        itemView.findViewById<TextView>(R.id.txt_match_played)?.text = row.played.toString()
        itemView.findViewById<TextView>(R.id.txt_match_won)?.text = row.won.toString()
        itemView.findViewById<TextView>(R.id.txt_match_lost)?.text = row.lost.toString()
        itemView.findViewById<TextView>(R.id.txt_match_point)?.text = row.points.toString()
        itemView.findViewById<TextView>(R.id.txt_match_nrr)?.text = row.netRunRate
    }
}

private class SquadPlayerAdapter(
    private val players: List<String>,
    private val onClick: (String) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<SquadPlayerHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SquadPlayerHolder =
        SquadPlayerHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_playing_xi, parent, false))

    override fun onBindViewHolder(holder: SquadPlayerHolder, position: Int) {
        holder.bind(players[position], position, onClick)
    }

    override fun getItemCount(): Int = players.size
}

private class SquadPlayerHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(player: String, index: Int, onClick: (String) -> Unit) {
        itemView.findViewById<ImageView>(R.id.img_item_playerImage)?.setImageResource(R.drawable.player_dummy)
        itemView.findViewById<TextView>(R.id.txt_item_player)?.text = player
        itemView.findViewById<ImageView>(R.id.img_item_player_type)?.setImageResource(if (index == 0) R.drawable.ic_home else R.drawable.icon_next)
        itemView.setOnClickListener { onClick(player) }
    }
}

private class FeatureTeamAdapter(
    private val teams: List<TeamLine>,
    private val onClick: (Int) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<FeatureTeamHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeatureTeamHolder =
        FeatureTeamHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_feature_team, parent, false))

    override fun onBindViewHolder(holder: FeatureTeamHolder, position: Int) {
        holder.bind(teams[position], position, onClick)
    }

    override fun getItemCount(): Int = teams.size
}

private class FeatureTeamHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(team: TeamLine, position: Int, onClick: (Int) -> Unit) {
        itemView.findViewById<ImageView>(R.id.img_item_flag)?.setPlaceholderFlag(position)
        itemView.findViewById<TextView>(R.id.txt_item_team)?.text = team.name
        itemView.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rv_item_score)?.apply {
            layoutManager = LinearLayoutManager(itemView.context)
            adapter = ScoreValueAdapter(listOf(team.score to team.overs))
        }
        itemView.setOnClickListener { onClick(position) }
    }
}

private class ScoreValueAdapter(
    private val values: List<Pair<String, String>>,
) : androidx.recyclerview.widget.RecyclerView.Adapter<ScoreValueHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreValueHolder =
        ScoreValueHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_feature_team_score, parent, false))

    override fun onBindViewHolder(holder: ScoreValueHolder, position: Int) {
        holder.bind(values[position])
    }

    override fun getItemCount(): Int = values.size
}

private class ScoreValueHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: Pair<String, String>) {
        itemView.findViewById<TextView>(R.id.txt_item_team_score)?.text = item.first
        itemView.findViewById<TextView>(R.id.txt_item_team_over)?.text = item.second
    }
}

private class ScoreLineAdapter(
    private val items: List<Pair<String, String>>,
) : androidx.recyclerview.widget.RecyclerView.Adapter<ScoreLineHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreLineHolder =
        ScoreLineHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_scorecard, parent, false))

    override fun onBindViewHolder(holder: ScoreLineHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}

private class ScoreLineHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: Pair<String, String>) {
        itemView.findViewById<TextView>(R.id.txt_item_sc_team)?.text = item.first
        itemView.findViewById<TextView>(R.id.txt_item_sc_teamScore)?.text = item.second
        itemView.findViewById<ImageView>(R.id.img_item_sc_flag)?.setImageResource(R.drawable.icon_flag)
        itemView.findViewById<View>(R.id.ll_score_detail)?.show(false)
    }
}

private class CommentaryAdapter(
    private val items: List<String>,
) : androidx.recyclerview.widget.RecyclerView.Adapter<CommentaryHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentaryHolder =
        CommentaryHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_commentary_ball, parent, false))

    override fun onBindViewHolder(holder: CommentaryHolder, position: Int) {
        holder.bind(position, items[position])
    }

    override fun getItemCount(): Int = items.size
}

private class CommentaryHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(position: Int, text: String) {
        itemView.findViewById<View>(R.id.ll_lastBallView)?.show(true)
        itemView.findViewById<TextView>(R.id.txt_item_over)?.text = "${20 - position}"
        itemView.findViewById<TextView>(R.id.txt_item_team)?.text = "MI"
        itemView.findViewById<TextView>(R.id.txt_item_score)?.text = "168/4"
        itemView.findViewById<TextView>(R.id.txt_batter_one)?.text = "Rohit Sharma"
        itemView.findViewById<TextView>(R.id.txt_batter_one_state)?.text = "56 (34)"
        itemView.findViewById<TextView>(R.id.txt_batter_two)?.text = "Suryakumar Yadav"
        itemView.findViewById<TextView>(R.id.txt_batter_two_state)?.text = "74 (46)"
        itemView.findViewById<TextView>(R.id.txt_bower_name)?.text = "Jasprit Bumrah"
        itemView.findViewById<TextView>(R.id.txt_bower_state)?.text = "3.4-0-26-2"
        itemView.findViewById<TextView>(R.id.txt_item_color)?.text = if (position % 3 == 0) "4" else if (position % 4 == 0) "6" else "1"
        itemView.findViewById<TextView>(R.id.txt_item_cOver)?.text = "${19 - position}.6"
        itemView.findViewById<TextView>(R.id.txt_item_cBall)?.text = text
    }
}

private class StadiumAdapter(
    private val items: List<StadiumDetails>,
    private val onClick: (StadiumDetails) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<StadiumHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StadiumHolder =
        StadiumHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_stadium, parent, false))

    override fun onBindViewHolder(holder: StadiumHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size
}

private class StadiumHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: StadiumDetails, onClick: (StadiumDetails) -> Unit) {
        itemView.findViewById<TextView>(R.id.txt_name)?.text = item.title
        itemView.setOnClickListener { onClick(item) }
    }
}

private class MoreAdapter(
    private val items: List<String>,
    private val onClick: (String) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<MoreHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MoreHolder {
        val textView = TextView(parent.context).apply {
            setPadding(32, 28, 32, 28)
            textSize = 16f
            setTextColor(resources.getColor(R.color.white, null))
            setBackgroundResource(R.drawable.back_round_10)
        }
        val params = androidx.recyclerview.widget.RecyclerView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
        )
        params.bottomMargin = 20
        textView.layoutParams = params
        return MoreHolder(textView)
    }

    override fun onBindViewHolder(holder: MoreHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size
}

private class MoreHolder(private val textView: TextView) : androidx.recyclerview.widget.RecyclerView.ViewHolder(textView) {
    fun bind(item: String, onClick: (String) -> Unit) {
        textView.text = item
        textView.setOnClickListener { onClick(item) }
    }
}

private class PlayerEntryAdapter(
    private val items: List<PlayerEntry>,
    private val onClick: (PlayerEntry) -> Unit,
) : androidx.recyclerview.widget.RecyclerView.Adapter<PlayerEntryHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlayerEntryHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_most_runs, parent, false)
        return PlayerEntryHolder(itemView)
    }

    override fun onBindViewHolder(holder: PlayerEntryHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size
}

private class PlayerEntryHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
    fun bind(item: PlayerEntry, onClick: (PlayerEntry) -> Unit) {
        itemView.findViewById<ImageView>(R.id.img_playerImage)?.setImageResource(R.drawable.player_dummy)
        itemView.findViewById<TextView>(R.id.txt_player_name)?.text = item.name
        itemView.findViewById<TextView>(R.id.txt_team_name)?.text = item.team
        itemView.findViewById<TextView>(R.id.txt_match)?.text = item.labelOne
        itemView.findViewById<TextView>(R.id.txt_innings)?.text = item.labelTwo
        itemView.findViewById<TextView>(R.id.txt_runs)?.text = item.labelThree ?: "-"
        itemView.setOnClickListener { onClick(item) }
    }
}
