package b4;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import androidx.webkit.ProxyConfig;
import com.livecricket.matchupdate.fastcricketscore.Activity.FantasyActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.FirstPageActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.NoLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionViewActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.SquadsActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.StandingsActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Extra_Country;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectPlayersActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f886j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Activity l;

    public /* synthetic */ b(Object obj, int i10, Activity activity) {
        this.f886j = i10;
        this.l = activity;
        this.k = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f886j) {
            case 0:
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HomeCricActivity homeCricActivity = (HomeCricActivity) this.l;
                if (jElapsedRealtime - homeCricActivity.f1621x >= 1000) {
                    homeCricActivity.f1621x = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) homeCricActivity.f1618u.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        homeCricActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) homeCricActivity.f1618u.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((HomeCricActivity) this.k, ((AnimationViewModel) homeCricActivity.f1618u.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 1:
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                SquadsActivity squadsActivity = (SquadsActivity) this.l;
                if (jElapsedRealtime2 - squadsActivity.m >= 1000) {
                    squadsActivity.m = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) squadsActivity.f1625j.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        squadsActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) squadsActivity.f1625j.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((SquadsActivity) this.k, ((AnimationViewModel) squadsActivity.f1625j.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 2:
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                StandingsActivity standingsActivity = (StandingsActivity) this.l;
                if (jElapsedRealtime3 - standingsActivity.m >= 1000) {
                    standingsActivity.m = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) standingsActivity.f1632j.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        standingsActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) standingsActivity.f1632j.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((StandingsActivity) this.k, ((AnimationViewModel) standingsActivity.f1632j.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 3:
                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                Extra_Country extra_Country = (Extra_Country) this.l;
                if (jElapsedRealtime4 - extra_Country.p >= 1000) {
                    extra_Country.p = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) extra_Country.m.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        extra_Country.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) extra_Country.m.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((Extra_Country) this.k, ((AnimationViewModel) extra_Country.m.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 4:
                long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                SelectPlayersActivity selectPlayersActivity = (SelectPlayersActivity) this.l;
                if (jElapsedRealtime5 - selectPlayersActivity.p >= 1000) {
                    selectPlayersActivity.p = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) selectPlayersActivity.m.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        selectPlayersActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) selectPlayersActivity.m.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((SelectPlayersActivity) this.k, ((AnimationViewModel) selectPlayersActivity.m.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 5:
                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                SelectTournamentActivity selectTournamentActivity = (SelectTournamentActivity) this.l;
                if (jElapsedRealtime6 - selectTournamentActivity.p >= 1000) {
                    selectTournamentActivity.p = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) selectTournamentActivity.m.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        selectTournamentActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) selectTournamentActivity.m.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((SelectTournamentActivity) this.k, ((AnimationViewModel) selectTournamentActivity.m.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 6:
                long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                FantasyActivity fantasyActivity = (FantasyActivity) this.l;
                if (jElapsedRealtime7 - fantasyActivity.p >= 1000) {
                    fantasyActivity.p = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) fantasyActivity.m.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        fantasyActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) fantasyActivity.m.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((FantasyActivity) this.k, ((AnimationViewModel) fantasyActivity.m.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 7:
                long jElapsedRealtime8 = SystemClock.elapsedRealtime();
                FirstPageActivity firstPageActivity = (FirstPageActivity) this.l;
                if (jElapsedRealtime8 - firstPageActivity.m >= 1000) {
                    firstPageActivity.m = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) firstPageActivity.f1566j.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        firstPageActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) firstPageActivity.f1566j.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((FirstPageActivity) this.k, ((AnimationViewModel) firstPageActivity.f1566j.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 8:
                ((Dialog) this.k).dismiss();
                ((LiveStreamingListActivity) this.l).finish();
                break;
            case 9:
                long jElapsedRealtime9 = SystemClock.elapsedRealtime();
                LiveStreamingListActivity liveStreamingListActivity = (LiveStreamingListActivity) this.l;
                if (jElapsedRealtime9 - liveStreamingListActivity.f1570c0 >= 1000) {
                    liveStreamingListActivity.f1570c0 = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) liveStreamingListActivity.Z.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        liveStreamingListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) liveStreamingListActivity.Z.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((LiveStreamingListActivity) this.k, ((AnimationViewModel) liveStreamingListActivity.Z.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 10:
                long jElapsedRealtime10 = SystemClock.elapsedRealtime();
                NoLiveStreamingActivity noLiveStreamingActivity = (NoLiveStreamingActivity) this.l;
                if (jElapsedRealtime10 - noLiveStreamingActivity.p >= 1000) {
                    noLiveStreamingActivity.p = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) noLiveStreamingActivity.f1586r.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        noLiveStreamingActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) noLiveStreamingActivity.f1586r.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((NoLiveStreamingActivity) this.k, ((AnimationViewModel) noLiveStreamingActivity.f1586r.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            case 11:
                long jElapsedRealtime11 = SystemClock.elapsedRealtime();
                PredictionListActivity predictionListActivity = (PredictionListActivity) this.l;
                if (jElapsedRealtime11 - predictionListActivity.f1591r >= 1000) {
                    predictionListActivity.f1591r = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) predictionListActivity.o.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        predictionListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) predictionListActivity.o.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((PredictionListActivity) this.k, ((AnimationViewModel) predictionListActivity.o.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
            default:
                long jElapsedRealtime12 = SystemClock.elapsedRealtime();
                PredictionViewActivity predictionViewActivity = (PredictionViewActivity) this.l;
                if (jElapsedRealtime12 - predictionViewActivity.f1595q >= 1000) {
                    predictionViewActivity.f1595q = SystemClock.elapsedRealtime();
                    if (!((AnimationViewModel) predictionViewActivity.n.get(0)).getAnima_url().contains(ProxyConfig.MATCH_HTTP)) {
                        predictionViewActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((AnimationViewModel) predictionViewActivity.n.get(0)).getAnima_url())));
                    } else {
                        FlowManage.openChromeCustomTabUrl((PredictionViewActivity) this.k, ((AnimationViewModel) predictionViewActivity.n.get(0)).getAnima_url());
                    }
                    break;
                }
                break;
        }
    }
}
