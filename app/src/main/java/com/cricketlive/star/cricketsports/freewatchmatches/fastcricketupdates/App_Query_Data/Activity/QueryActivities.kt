package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.App_Query_Data.Activity

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.PagerAdapter
import androidx.viewpager.widget.ViewPager
import com.google.android.material.tabs.TabLayout
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.ReferenceCatalog
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.BaseLayoutActivity

class HomeCricActivity : BaseLayoutActivity(R.layout.ipl_activity_cric_start) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val titles = listOf("Recent", "Live", "Upcoming")
        val viewPager = findViewById<ViewPager>(R.id.viewPager)
        val tabLayout = findViewById<TabLayout>(R.id.tabs_home)
        findViewById<ImageView>(R.id.ivBack)?.setOnClickListener { handleBackNavigation() }
        findViewById<TextView>(R.id.titlename)?.text = getString(R.string.app_name)

        viewPager.adapter = object : PagerAdapter() {
            override fun getCount(): Int = titles.size

            override fun isViewFromObject(view: android.view.View, `object`: Any): Boolean = view === `object`

            override fun instantiateItem(container: android.view.ViewGroup, position: Int): Any {
                val textView = TextView(container.context).apply {
                    text = "${titles[position]} matches will appear here"
                    gravity = android.view.Gravity.CENTER
                    setTextColor(0xFFFFFFFF.toInt())
                    textSize = 16f
                    layoutParams = ViewPager.LayoutParams()
                }
                container.addView(textView)
                return textView
            }

            override fun destroyItem(container: android.view.ViewGroup, position: Int, `object`: Any) {
                container.removeView(`object` as android.view.View)
            }

            override fun getPageTitle(position: Int): CharSequence = titles[position]
        }
        tabLayout.setupWithViewPager(viewPager)
    }
}

class MatchSummaryActivity : BaseLayoutActivity(R.layout.ipl_activity_match_summary_tab2)

class SquadsActivity : BaseLayoutActivity(R.layout.ipl_activity_squads) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<ImageView>(R.id.img_back)?.setOnClickListener { handleBackNavigation() }
        findViewById<TextView>(R.id.txt_title)?.apply {
            text = "Squads"
            isSelected = true
        }
        val matchId = intent.getIntExtra("reference_match_id", 101)
        val match = ReferenceCatalog.match(matchId)
        val pager = findViewById<ViewPager>(R.id.viewPager_summary)
        val tabs = findViewById<TabLayout>(R.id.tabs_home)
        pager.adapter = object : PagerAdapter() {
            private val teams = listOf(match.home.name, match.away.name)

            override fun getCount(): Int = teams.size

            override fun isViewFromObject(view: android.view.View, `object`: Any): Boolean = view === `object`

            override fun instantiateItem(container: android.view.ViewGroup, position: Int): Any {
                val root = layoutInflater.inflate(R.layout.ipl_fragment_squad, container, false)
                root.findViewById<RecyclerView>(R.id.recyclerview_squad).apply {
                    layoutManager = LinearLayoutManager(this@SquadsActivity)
                    adapter = object : RecyclerView.Adapter<PlayerHolder>() {
                        private val players = ReferenceCatalog.playersForTeam(teams[position])

                        override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): PlayerHolder {
                            val itemView = layoutInflater.inflate(R.layout.item_playing_xi, parent, false)
                            return PlayerHolder(itemView)
                        }

                        override fun onBindViewHolder(holder: PlayerHolder, itemPosition: Int) {
                            holder.bind(players[itemPosition], itemPosition)
                        }

                        override fun getItemCount(): Int = players.size
                    }
                }
                container.addView(root)
                return root
            }

            override fun destroyItem(container: android.view.ViewGroup, position: Int, `object`: Any) {
                container.removeView(`object` as android.view.View)
            }

            override fun getPageTitle(position: Int): CharSequence = teams[position]
        }
        tabs.setupWithViewPager(pager)
    }
}

class StandingsActivity : BaseLayoutActivity(R.layout.ipl_activity_standings) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<ImageView>(R.id.img_back)?.setOnClickListener { handleBackNavigation() }
        findViewById<TextView>(R.id.txt_title)?.apply {
            text = "Standings"
            isSelected = true
        }
        findViewById<RecyclerView>(R.id.recyclerView_standings).apply {
            layoutManager = LinearLayoutManager(this@StandingsActivity)
            adapter = object : RecyclerView.Adapter<StandingHolder>() {
                private val rows = ReferenceCatalog.standings

                override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): StandingHolder {
                    val itemView = layoutInflater.inflate(R.layout.item_point_table, parent, false)
                    return StandingHolder(itemView)
                }

                override fun onBindViewHolder(holder: StandingHolder, position: Int) {
                    holder.bind(rows[position].team, rows[position].played, rows[position].won, rows[position].lost, rows[position].points, rows[position].netRunRate)
                }

                override fun getItemCount(): Int = rows.size
            }
        }
        findViewById<android.view.View>(R.id.layout_not_available)?.visibility = android.view.View.GONE
        findViewById<android.view.View>(R.id.layout_no_internet)?.visibility = android.view.View.GONE
        findViewById<android.view.View>(R.id.img_loading_spinner)?.visibility = android.view.View.GONE
    }
}

private class PlayerHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
    fun bind(player: String, position: Int) {
        itemView.findViewById<ImageView>(R.id.img_item_playerImage)?.setImageResource(R.drawable.player_dummy)
        itemView.findViewById<TextView>(R.id.txt_item_player)?.text = player
        itemView.findViewById<ImageView>(R.id.img_item_player_type)?.setImageResource(
            if (position == 0) R.drawable.ic_home else R.drawable.icon_next,
        )
    }
}

private class StandingHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
    fun bind(team: String, played: Int, won: Int, lost: Int, points: Int, nrr: String) {
        itemView.findViewById<ImageView>(R.id.img_item_flag)?.setImageResource(R.drawable.icon_flag)
        itemView.findViewById<TextView>(R.id.txt_team_name)?.text = team
        itemView.findViewById<TextView>(R.id.txt_match_played)?.text = played.toString()
        itemView.findViewById<TextView>(R.id.txt_match_won)?.text = won.toString()
        itemView.findViewById<TextView>(R.id.txt_match_lost)?.text = lost.toString()
        itemView.findViewById<TextView>(R.id.txt_match_point)?.text = points.toString()
        itemView.findViewById<TextView>(R.id.txt_match_nrr)?.text = nrr
    }
}
