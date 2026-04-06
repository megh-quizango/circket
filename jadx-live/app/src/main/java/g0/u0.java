package g0;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzkh;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.CommonUtils.ViewPagerFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.scorecard.InningFirstFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.scorecard.InningFourFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.scorecard.InningSecondFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.scorecard.InningThirdFragment;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentScoreCard;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Inning;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Player;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Scorecard;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 implements Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2092j;
    public Object k;

    public synchronized void a(l0.i0 i0Var, boolean z10) {
        try {
            if (this.f2092j || z10) {
                ((Handler) this.k).obtainMessage(1, i0Var).sendToTarget();
            } else {
                this.f2092j = true;
                i0Var.recycle();
                this.f2092j = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(zzkh zzkhVar) {
        if (this.f2092j) {
            zzc.zzo("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((n1.z) this.k).a(new k1.a(zzkhVar, k1.f.f2449j, null), new g3.z(1));
        } catch (Throwable unused) {
            zzc.zzo("BillingLogger", "logging failed.");
        }
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        FragmentScoreCard fragmentScoreCard = (FragmentScoreCard) this.k;
        if (fragmentScoreCard.l == null || !fragmentScoreCard.isAdded()) {
            return;
        }
        ((ImageView) fragmentScoreCard.l.l).setVisibility(8);
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        FragmentScoreCard fragmentScoreCard = (FragmentScoreCard) this.k;
        if (fragmentScoreCard.l != null && fragmentScoreCard.isAdded()) {
            ((ImageView) fragmentScoreCard.l.l).setVisibility(8);
        }
        if (!fragmentScoreCard.isAdded() || response.body() == null) {
            return;
        }
        Scorecard scorecard = (Scorecard) response.body();
        if (scorecard.getFixture() == null || scorecard.getFixture().getInnings() == null) {
            return;
        }
        ArrayList<Inning> innings = scorecard.getFixture().getInnings();
        if (this.f2092j) {
            if (fragmentScoreCard.k == null || innings.isEmpty()) {
                return;
            }
            f4.g gVar = fragmentScoreCard.k;
            Inning inning = (Inning) androidx.compose.ui.graphics.vector.a.g(innings, 1);
            ArrayList<Player> players = scorecard.getPlayers();
            ArrayList arrayList = gVar.f2020a;
            if (arrayList.isEmpty()) {
                return;
            }
            ((ViewPagerFragment) androidx.compose.ui.graphics.vector.a.g(arrayList, 1)).c(inning, players);
            return;
        }
        fragmentScoreCard.k = new f4.g(fragmentScoreCard.requireActivity().getSupportFragmentManager());
        ArrayList<Inning> innings2 = scorecard.getFixture().getInnings();
        ArrayList<Player> players2 = scorecard.getPlayers();
        if (innings2.size() >= 1) {
            f4.g gVar2 = fragmentScoreCard.k;
            Inning inning2 = innings2.get(0);
            InningFirstFragment inningFirstFragment = new InningFirstFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("1stInning", inning2);
            bundle.putSerializable("playerList", players2);
            inningFirstFragment.setArguments(bundle);
            gVar2.a(inningFirstFragment, FragmentScoreCard.b(scorecard, 0, "1st"));
        }
        if (innings2.size() >= 2) {
            f4.g gVar3 = fragmentScoreCard.k;
            Inning inning3 = innings2.get(1);
            InningSecondFragment inningSecondFragment = new InningSecondFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("2ndInning", inning3);
            bundle2.putSerializable("playerList", players2);
            inningSecondFragment.setArguments(bundle2);
            gVar3.a(inningSecondFragment, FragmentScoreCard.b(scorecard, 1, "2nd"));
        }
        if (innings2.size() >= 3) {
            f4.g gVar4 = fragmentScoreCard.k;
            Inning inning4 = innings2.get(2);
            InningThirdFragment inningThirdFragment = new InningThirdFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putSerializable("3rdInning", inning4);
            bundle3.putSerializable("playerList", players2);
            inningThirdFragment.setArguments(bundle3);
            gVar4.a(inningThirdFragment, FragmentScoreCard.b(scorecard, 2, "3rd"));
        }
        if (innings2.size() >= 4) {
            f4.g gVar5 = fragmentScoreCard.k;
            Inning inning5 = innings2.get(3);
            InningFourFragment inningFourFragment = new InningFourFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putSerializable("4thInning", inning5);
            bundle4.putSerializable("playerList", players2);
            inningFourFragment.setArguments(bundle4);
            gVar5.a(inningFourFragment, FragmentScoreCard.b(scorecard, 3, "4th"));
        }
        ((ViewPager) fragmentScoreCard.l.n).setOffscreenPageLimit(innings2.size());
        ((ViewPager) fragmentScoreCard.l.n).setAdapter(fragmentScoreCard.k);
        q1.a aVar = fragmentScoreCard.l;
        ((TabLayout) aVar.m).setupWithViewPager((ViewPager) aVar.n);
    }
}
