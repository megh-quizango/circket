package e4;

import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import androidx.webkit.ProxyConfig;
import com.livecricket.matchupdate.fastcricketscore.Activity.TournamentListActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.CompletedFixture;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1892j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f1892j = i10;
        this.l = obj;
        this.k = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f1892j;
        Object obj = this.k;
        Object obj2 = this.l;
        switch (i10) {
            case 0:
                c cVar = (c) obj2;
                FlowManage.showInterstitialView(cVar.f1894a, new d0.c(1, cVar, false, (CompletedFixture) obj));
                break;
            case 1:
                e eVar = (e) obj2;
                FlowManage.showInterstitialView(eVar.f1896a, new d0.c(2, eVar, false, (CompletedFixture) obj));
                break;
            default:
                TournamentListActivity tournamentListActivity = (TournamentListActivity) obj2;
                TournamentListActivity tournamentListActivity2 = (TournamentListActivity) obj;
                int i11 = TournamentListActivity.f1597t;
                if (SystemClock.elapsedRealtime() - tournamentListActivity.f1600r >= 1000) {
                    tournamentListActivity.f1600r = SystemClock.elapsedRealtime();
                    String anima_url = ((AnimationViewModel) tournamentListActivity.o.get(0)).getAnima_url();
                    if (anima_url == null || !anima_url.contains(ProxyConfig.MATCH_HTTP)) {
                        tournamentListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + anima_url)));
                    } else {
                        FlowManage.openChromeCustomTabUrl(tournamentListActivity2, anima_url);
                    }
                    tournamentListActivity.p.remove(0);
                    break;
                }
                break;
        }
    }
}
