package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.c;
import com.bumptech.glide.m;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Scorecard;
import com.livecricket.matchupdate.fastcricketscore.R;
import f4.g;
import g0.u0;
import l0.p;
import q1.a;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentScoreCard extends Fragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ApiInterface f1649j;
    public g k;
    public a l;
    public Call m;
    public final a4.g n = new a4.g(this, 14);

    public static String b(Scorecard scorecard, int i10, String str) {
        Integer battingTeamId = scorecard.getFixture().getInnings().get(i10).getBattingTeamId();
        if (battingTeamId.equals(scorecard.getFixture().getHomeTeam().getId())) {
            StringBuilder sbT = a5.a.t(str, " ");
            sbT.append(scorecard.getFixture().getHomeTeam().getShortName());
            return sbT.toString();
        }
        if (!battingTeamId.equals(scorecard.getFixture().getAwayTeam().getId())) {
            return str;
        }
        StringBuilder sbT2 = a5.a.t(str, " ");
        sbT2.append(scorecard.getFixture().getAwayTeam().getShortName());
        return sbT2.toString();
    }

    public final void c(boolean z10) {
        ((ImageView) this.l.l).setVisibility(0);
        ((m) c.f(this).j().A(Integer.valueOf(R.drawable.loading_spinner)).d(p.f2525a)).x((ImageView) this.l.l);
        Call<Scorecard> matchScorecard = this.f1649j.getMatchScorecard(j4.a.b);
        this.m = matchScorecard;
        u0 u0Var = new u0();
        u0Var.k = this;
        u0Var.f2092j = z10;
        matchScorecard.enqueue(u0Var);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragment_scorecard, viewGroup, false);
        int i10 = R.id.banner_container;
        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
            i10 = R.id.progressBar;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i10);
            if (imageView != null) {
                i10 = R.id.tabs_inning;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewInflate, i10);
                if (tabLayout != null) {
                    i10 = R.id.viewPager_inning;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(viewInflate, i10);
                    if (viewPager != null) {
                        this.l = new a((ConstraintLayout) viewInflate, imageView, tabLayout, viewPager, 1);
                        this.f1649j = (ApiInterface) i4.a.a().create(ApiInterface.class);
                        ((MatchSummaryActivity) requireActivity()).n = this.n;
                        c(false);
                        return (ConstraintLayout) this.l.k;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Call call = this.m;
        if (call != null) {
            call.cancel();
        }
        this.l = null;
        super.onDestroyView();
    }
}
