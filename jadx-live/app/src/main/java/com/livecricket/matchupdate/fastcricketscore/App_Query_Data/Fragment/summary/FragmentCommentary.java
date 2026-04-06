package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.R;
import d4.k;
import l0.h;
import m4.a;
import m4.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentCommentary extends Fragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ApiInterface f1648j;
    public k k;
    public h l;
    public final a m = new a(this);

    public static String b(int i10, String str, CommentsMain commentsMain) {
        Integer battingTeamId = commentsMain.getInnings().get(i10).getBattingTeamId();
        if (battingTeamId.equals(commentsMain.getHomeTeam().getId())) {
            StringBuilder sbT = a5.a.t(str, " ");
            sbT.append(commentsMain.getHomeTeam().getShortName());
            return sbT.toString();
        }
        if (!battingTeamId.equals(commentsMain.getAwayTeam().getId())) {
            return str;
        }
        StringBuilder sbT2 = a5.a.t(str, " ");
        sbT2.append(commentsMain.getAwayTeam().getShortName());
        return sbT2.toString();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ipl_fragment_commentary, viewGroup, false);
        int i10 = R.id.banner_container;
        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
            i10 = R.id.card_match_item;
            if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                i10 = R.id.tabs_comm;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewInflate, i10);
                if (tabLayout != null) {
                    i10 = R.id.viewPager_comm;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(viewInflate, i10);
                    if (viewPager != null) {
                        this.l = new h((ConstraintLayout) viewInflate, tabLayout, viewPager, 10);
                        this.f1648j = (ApiInterface) i4.a.a().create(ApiInterface.class);
                        ((MatchSummaryActivity) requireActivity()).o = this.m;
                        ((ViewPager) this.l.m).addOnPageChangeListener(new b());
                        this.k = new k(requireActivity().getSupportFragmentManager());
                        this.f1648j.getMatchComments(j4.a.b, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).enqueue(new a(this));
                        return (ConstraintLayout) this.l.k;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.l = null;
    }
}
