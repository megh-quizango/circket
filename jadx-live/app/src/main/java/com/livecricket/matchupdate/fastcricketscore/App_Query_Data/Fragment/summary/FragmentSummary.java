package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBindings;
import androidx.webkit.ProxyConfig;
import com.bumptech.glide.m;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentSummary;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary.Batsman;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary.Inning;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary.Summary;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.FlowManage;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.Objects;
import l0.p;
import m4.c;
import q4.d;
import q4.h;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"SetTextI18n"})
public class FragmentSummary extends Fragment {
    public static Summary o;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ApiInterface f1650j;
    public final c k = new c(this);
    public h l;
    public d m;
    public Call n;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public class a extends AsyncTask {
        public a() {
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            FragmentSummary fragmentSummary;
            final Inning inning = ((Inning[]) objArr)[0];
            if (inning.getBatsmen() == null || inning.getBatsmen().size() <= 0) {
                return null;
            }
            final int i10 = 0;
            while (true) {
                int size = inning.getBatsmen().size();
                fragmentSummary = FragmentSummary.this;
                if (i10 >= size) {
                    break;
                }
                if (inning.getPartnership() != null && inning.getPartnership().getFirstPlayerId().equals(inning.getBatsmen().get(i10).getPlayerId())) {
                    final int i11 = 0;
                    fragmentSummary.getActivity().runOnUiThread(new Runnable(this) { // from class: m4.e
                        public final /* synthetic */ FragmentSummary.a k;

                        {
                            this.k = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    FragmentSummary fragmentSummary2 = FragmentSummary.this;
                                    AppCompatTextView appCompatTextView = fragmentSummary2.m.f2952y;
                                    Inning inning2 = inning;
                                    ArrayList<Batsman> batsmen = inning2.getBatsmen();
                                    int i12 = i10;
                                    appCompatTextView.setText(FragmentSummary.c(batsmen.get(i12).getPlayerId(), inning2.getPartnership().getFirstPlayerIsOnStrike()));
                                    fragmentSummary2.m.A.setText(inning2.getBatsmen().get(i12).getRunsScored().toString());
                                    fragmentSummary2.m.f2950w.setText(inning2.getBatsmen().get(i12).getBallsFaced().toString());
                                    fragmentSummary2.m.f2946s.setText(inning2.getBatsmen().get(i12).getFoursScored().toString());
                                    fragmentSummary2.m.f2948u.setText(inning2.getBatsmen().get(i12).getSixesScored().toString());
                                    fragmentSummary2.m.C.setText(inning2.getBatsmen().get(i12).getStrikeRate().toString());
                                    break;
                                default:
                                    FragmentSummary fragmentSummary3 = FragmentSummary.this;
                                    AppCompatTextView appCompatTextView2 = fragmentSummary3.m.f2953z;
                                    Inning inning3 = inning;
                                    ArrayList<Batsman> batsmen2 = inning3.getBatsmen();
                                    int i13 = i10;
                                    appCompatTextView2.setText(FragmentSummary.c(batsmen2.get(i13).getPlayerId(), inning3.getPartnership().getSecondPlayerIsOnStrike()));
                                    fragmentSummary3.m.B.setText(inning3.getBatsmen().get(i13).getRunsScored().toString());
                                    fragmentSummary3.m.f2951x.setText(inning3.getBatsmen().get(i13).getBallsFaced().toString());
                                    fragmentSummary3.m.f2947t.setText(inning3.getBatsmen().get(i13).getFoursScored().toString());
                                    fragmentSummary3.m.f2949v.setText(inning3.getBatsmen().get(i13).getSixesScored().toString());
                                    fragmentSummary3.m.D.setText(inning3.getBatsmen().get(i13).getStrikeRate().toString());
                                    break;
                            }
                        }
                    });
                    break;
                }
                i10++;
            }
            for (final int i12 = 0; i12 < inning.getBatsmen().size(); i12++) {
                if (inning.getPartnership() != null && inning.getPartnership().getSecondPlayerId().equals(inning.getBatsmen().get(i12).getPlayerId())) {
                    FragmentActivity activity = fragmentSummary.getActivity();
                    final int i13 = 1;
                    activity.runOnUiThread(new Runnable(this) { // from class: m4.e
                        public final /* synthetic */ FragmentSummary.a k;

                        {
                            this.k = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i13) {
                                case 0:
                                    FragmentSummary fragmentSummary2 = FragmentSummary.this;
                                    AppCompatTextView appCompatTextView = fragmentSummary2.m.f2952y;
                                    Inning inning2 = inning;
                                    ArrayList<Batsman> batsmen = inning2.getBatsmen();
                                    int i122 = i12;
                                    appCompatTextView.setText(FragmentSummary.c(batsmen.get(i122).getPlayerId(), inning2.getPartnership().getFirstPlayerIsOnStrike()));
                                    fragmentSummary2.m.A.setText(inning2.getBatsmen().get(i122).getRunsScored().toString());
                                    fragmentSummary2.m.f2950w.setText(inning2.getBatsmen().get(i122).getBallsFaced().toString());
                                    fragmentSummary2.m.f2946s.setText(inning2.getBatsmen().get(i122).getFoursScored().toString());
                                    fragmentSummary2.m.f2948u.setText(inning2.getBatsmen().get(i122).getSixesScored().toString());
                                    fragmentSummary2.m.C.setText(inning2.getBatsmen().get(i122).getStrikeRate().toString());
                                    break;
                                default:
                                    FragmentSummary fragmentSummary3 = FragmentSummary.this;
                                    AppCompatTextView appCompatTextView2 = fragmentSummary3.m.f2953z;
                                    Inning inning3 = inning;
                                    ArrayList<Batsman> batsmen2 = inning3.getBatsmen();
                                    int i132 = i12;
                                    appCompatTextView2.setText(FragmentSummary.c(batsmen2.get(i132).getPlayerId(), inning3.getPartnership().getSecondPlayerIsOnStrike()));
                                    fragmentSummary3.m.B.setText(inning3.getBatsmen().get(i132).getRunsScored().toString());
                                    fragmentSummary3.m.f2951x.setText(inning3.getBatsmen().get(i132).getBallsFaced().toString());
                                    fragmentSummary3.m.f2947t.setText(inning3.getBatsmen().get(i132).getFoursScored().toString());
                                    fragmentSummary3.m.f2949v.setText(inning3.getBatsmen().get(i132).getSixesScored().toString());
                                    fragmentSummary3.m.D.setText(inning3.getBatsmen().get(i132).getStrikeRate().toString());
                                    break;
                            }
                        }
                    });
                    return null;
                }
            }
            return null;
        }
    }

    public static String c(Integer num, Boolean bool) {
        for (int i10 = 0; i10 < o.getPlayers().size(); i10++) {
            if (num.equals(o.getPlayers().get(i10).getId())) {
                String displayName = o.getPlayers().get(i10).getDisplayName();
                return !bool.booleanValue() ? displayName : b.s(displayName, ProxyConfig.MATCH_ALL_SCHEMES);
            }
        }
        return "";
    }

    public final void b() {
        FlowManage.showInterstitialView(getActivity(), new l0.h(this, o.getFixture().getHomeTeam() != null ? o.getFixture().getHomeTeam().getShortName() : "Home", o.getFixture().getAwayTeam() != null ? o.getFixture().getAwayTeam().getShortName() : "Away", 4, false));
    }

    public final void d() {
        d dVar = this.m;
        if (dVar != null) {
            dVar.k.setVisibility(0);
            FragmentActivity activity = getActivity();
            Objects.requireNonNull(activity);
            ((m) com.bumptech.glide.c.b(activity).c(activity).j().A(Integer.valueOf(R.drawable.loading_spinner)).d(p.f2525a)).x(this.m.k);
        }
        Call<Summary> matchSummary = this.f1650j.getMatchSummary(j4.a.b);
        this.n = matchSummary;
        matchSummary.enqueue(new c(this));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragment_summary, viewGroup, false);
        int i10 = R.id.banner_container;
        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
            i10 = R.id.img_loading_spinner;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i10);
            if (imageView != null) {
                i10 = R.id.layout_away_team_squad;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                if (linearLayout != null) {
                    i10 = R.id.layout_home_team_squad;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                    if (linearLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i10 = R.id.layout_match_score))) != null) {
                        int i11 = R.id.MT_iv_flag1;
                        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                        if (circleImageView != null) {
                            i11 = R.id.MT_iv_flag2;
                            CircleImageView circleImageView2 = (CircleImageView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                            if (circleImageView2 != null) {
                                i11 = R.id.MT_result_tv;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                if (appCompatTextView != null) {
                                    i11 = R.id.MT_Series_name_tv;
                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                    if (appCompatTextView2 != null) {
                                        i11 = R.id.MT_T1_name;
                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                        if (appCompatTextView3 != null) {
                                            i11 = R.id.MT_T1_ovs;
                                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                            if (appCompatTextView4 != null) {
                                                i11 = R.id.MT_T1_score;
                                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                if (appCompatTextView5 != null) {
                                                    i11 = R.id.MT_T1_score_00;
                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11)) != null) {
                                                        i11 = R.id.MT_T2_name;
                                                        AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                        if (appCompatTextView6 != null) {
                                                            i11 = R.id.MT_T2_ovs;
                                                            AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                            if (appCompatTextView7 != null) {
                                                                i11 = R.id.MT_T2_score;
                                                                AppCompatTextView appCompatTextView8 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                                if (appCompatTextView8 != null) {
                                                                    i11 = R.id.MT_T2_score_00;
                                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11)) != null) {
                                                                        i11 = R.id.MT_type;
                                                                        AppCompatTextView appCompatTextView9 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                                        if (appCompatTextView9 != null) {
                                                                            i11 = R.id.MT_won_tv;
                                                                            AppCompatTextView appCompatTextView10 = (AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                                            if (appCompatTextView10 != null) {
                                                                                CardView cardView = (CardView) viewFindChildViewById;
                                                                                i11 = R.id.img_away_team_play;
                                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                                                if (imageView2 != null) {
                                                                                    i11 = R.id.img_home_team_play;
                                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i11);
                                                                                    if (imageView3 != null) {
                                                                                        i11 = R.id.ly_current_mt;
                                                                                        if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i11)) != null) {
                                                                                            h hVar = new h(cardView, circleImageView, circleImageView2, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, appCompatTextView8, appCompatTextView9, appCompatTextView10, imageView2, imageView3);
                                                                                            i10 = R.id.layout_player_info;
                                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                            if (linearLayout3 != null) {
                                                                                                i10 = R.id.tv_away_squad;
                                                                                                TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                if (textView != null) {
                                                                                                    i10 = R.id.tv_away_team_full_nm;
                                                                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                    if (textView2 != null) {
                                                                                                        i10 = R.id.tv_away_team_short_nm;
                                                                                                        AppCompatTextView appCompatTextView11 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                        if (appCompatTextView11 != null) {
                                                                                                            i10 = R.id.tv_bats_4s_1;
                                                                                                            AppCompatTextView appCompatTextView12 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                            if (appCompatTextView12 != null) {
                                                                                                                i10 = R.id.tv_bats_4s_2;
                                                                                                                AppCompatTextView appCompatTextView13 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                if (appCompatTextView13 != null) {
                                                                                                                    i10 = R.id.tv_bats_6s_1;
                                                                                                                    AppCompatTextView appCompatTextView14 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                    if (appCompatTextView14 != null) {
                                                                                                                        i10 = R.id.tv_bats_6s_2;
                                                                                                                        AppCompatTextView appCompatTextView15 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                        if (appCompatTextView15 != null) {
                                                                                                                            i10 = R.id.tv_bats_b_1;
                                                                                                                            AppCompatTextView appCompatTextView16 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                            if (appCompatTextView16 != null) {
                                                                                                                                i10 = R.id.tv_bats_b_2;
                                                                                                                                AppCompatTextView appCompatTextView17 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                if (appCompatTextView17 != null) {
                                                                                                                                    i10 = R.id.tv_bats_men_1;
                                                                                                                                    AppCompatTextView appCompatTextView18 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                    if (appCompatTextView18 != null) {
                                                                                                                                        i10 = R.id.tv_bats_men_2;
                                                                                                                                        AppCompatTextView appCompatTextView19 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                        if (appCompatTextView19 != null) {
                                                                                                                                            i10 = R.id.tv_bats_r_1;
                                                                                                                                            AppCompatTextView appCompatTextView20 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                            if (appCompatTextView20 != null) {
                                                                                                                                                i10 = R.id.tv_bats_r_2;
                                                                                                                                                AppCompatTextView appCompatTextView21 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                if (appCompatTextView21 != null) {
                                                                                                                                                    i10 = R.id.tv_bats_sr_1;
                                                                                                                                                    AppCompatTextView appCompatTextView22 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                    if (appCompatTextView22 != null) {
                                                                                                                                                        i10 = R.id.tv_bats_sr_2;
                                                                                                                                                        AppCompatTextView appCompatTextView23 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                        if (appCompatTextView23 != null) {
                                                                                                                                                            i10 = R.id.tv_bowls_ecom_1;
                                                                                                                                                            AppCompatTextView appCompatTextView24 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                            if (appCompatTextView24 != null) {
                                                                                                                                                                i10 = R.id.tv_bowls_ecom_2;
                                                                                                                                                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                                                                                    i10 = R.id.tv_bowls_m_1;
                                                                                                                                                                    AppCompatTextView appCompatTextView25 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                    if (appCompatTextView25 != null) {
                                                                                                                                                                        i10 = R.id.tv_bowls_m_2;
                                                                                                                                                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                                                                                            i10 = R.id.tv_bowls_nm_1;
                                                                                                                                                                            AppCompatTextView appCompatTextView26 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                            if (appCompatTextView26 != null) {
                                                                                                                                                                                i10 = R.id.tv_bowls_nm_2;
                                                                                                                                                                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                                                                                                    i10 = R.id.tv_bowls_o_1;
                                                                                                                                                                                    AppCompatTextView appCompatTextView27 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                    if (appCompatTextView27 != null) {
                                                                                                                                                                                        i10 = R.id.tv_bowls_o_2;
                                                                                                                                                                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                                                                                                            i10 = R.id.tv_bowls_r_1;
                                                                                                                                                                                            AppCompatTextView appCompatTextView28 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                            if (appCompatTextView28 != null) {
                                                                                                                                                                                                i10 = R.id.tv_bowls_r_2;
                                                                                                                                                                                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                                                                                                                    i10 = R.id.tv_bowls_w_1;
                                                                                                                                                                                                    AppCompatTextView appCompatTextView29 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                    if (appCompatTextView29 != null) {
                                                                                                                                                                                                        i10 = R.id.tv_bowls_w_2;
                                                                                                                                                                                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                                                                                                                            i10 = R.id.tv_home_squad;
                                                                                                                                                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                            if (textView3 != null) {
                                                                                                                                                                                                                i10 = R.id.tv_home_team_full_nm;
                                                                                                                                                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                if (textView4 != null) {
                                                                                                                                                                                                                    i10 = R.id.tv_home_team_short_nm;
                                                                                                                                                                                                                    AppCompatTextView appCompatTextView30 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                    if (appCompatTextView30 != null) {
                                                                                                                                                                                                                        i10 = R.id.tv_match_date;
                                                                                                                                                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                        if (textView5 != null) {
                                                                                                                                                                                                                            i10 = R.id.tv_match_referee;
                                                                                                                                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                                                                                i10 = R.id.tv_match_toss;
                                                                                                                                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                                if (textView7 != null) {
                                                                                                                                                                                                                                    i10 = R.id.tv_match_tv_umpire;
                                                                                                                                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                                                                                                        i10 = R.id.tv_match_umpire;
                                                                                                                                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                                        if (textView9 != null) {
                                                                                                                                                                                                                                            i10 = R.id.tv_match_vanue;
                                                                                                                                                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                                            if (textView10 != null) {
                                                                                                                                                                                                                                                i10 = R.id.tv_partnship_1;
                                                                                                                                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                                                                                                    i10 = R.id.tv_partnship_2;
                                                                                                                                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                                                                                                                        this.m = new d((RelativeLayout) viewInflate, imageView, linearLayout, linearLayout2, hVar, linearLayout3, textView, textView2, appCompatTextView11, appCompatTextView12, appCompatTextView13, appCompatTextView14, appCompatTextView15, appCompatTextView16, appCompatTextView17, appCompatTextView18, appCompatTextView19, appCompatTextView20, appCompatTextView21, appCompatTextView22, appCompatTextView23, appCompatTextView24, appCompatTextView25, appCompatTextView26, appCompatTextView27, appCompatTextView28, appCompatTextView29, textView3, textView4, appCompatTextView30, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12);
                                                                                                                                                                                                                                                        this.f1650j = (ApiInterface) i4.a.a().create(ApiInterface.class);
                                                                                                                                                                                                                                                        this.l = this.m.n;
                                                                                                                                                                                                                                                        ((MatchSummaryActivity) getActivity()).m = this.k;
                                                                                                                                                                                                                                                        d();
                                                                                                                                                                                                                                                        return this.m.f2943j;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i11)));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
