package b4;

import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home.FragmentLiveMatch;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home.FragmentRecentMatch;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home.FragmentUpcomingMatch;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.MatchFix;
import com.personal.sdk.MyCallback;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Callback, MyCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ HomeCricActivity f889j;

    public /* synthetic */ e(HomeCricActivity homeCricActivity) {
        this.f889j = homeCricActivity;
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        this.f889j.finish();
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        ((q4.a) ((d0.c) this.f889j.l.l).l).l.setVisibility(8);
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        e4.e eVar;
        e4.c cVar;
        e4.c cVar2;
        HomeCricActivity homeCricActivity = this.f889j;
        ((q4.a) ((d0.c) homeCricActivity.l.l).l).l.setVisibility(8);
        if (!response.isSuccessful() || response.body() == null) {
            return;
        }
        MatchFix matchFix = (MatchFix) response.body();
        homeCricActivity.f1617t = matchFix.getUpcomingFixtures();
        homeCricActivity.f1615r = matchFix.getCompletedFixtures();
        homeCricActivity.f1616s = matchFix.getInProgressFixtures();
        a4.g gVar = homeCricActivity.n;
        if (gVar != null) {
            ArrayList arrayList = homeCricActivity.f1615r;
            FragmentRecentMatch fragmentRecentMatch = (FragmentRecentMatch) gVar.k;
            fragmentRecentMatch.l = arrayList;
            if (fragmentRecentMatch.getActivity() != null && !fragmentRecentMatch.getActivity().isDestroyed() && (cVar2 = fragmentRecentMatch.f1640j) != null) {
                cVar2.b = fragmentRecentMatch.l;
                cVar2.notifyDataSetChanged();
            }
        }
        a4.g gVar2 = homeCricActivity.o;
        if (gVar2 != null) {
            ArrayList arrayList2 = homeCricActivity.f1616s;
            FragmentLiveMatch fragmentLiveMatch = (FragmentLiveMatch) gVar2.k;
            if (fragmentLiveMatch.isAdded() && (cVar = fragmentLiveMatch.f1639j) != null) {
                cVar.b = arrayList2;
                cVar.notifyDataSetChanged();
            }
        }
        a4.g gVar3 = homeCricActivity.p;
        if (gVar3 != null) {
            ArrayList arrayList3 = homeCricActivity.f1617t;
            FragmentUpcomingMatch fragmentUpcomingMatch = (FragmentUpcomingMatch) gVar3.k;
            fragmentUpcomingMatch.l = arrayList3;
            if (fragmentUpcomingMatch.getActivity() == null || fragmentUpcomingMatch.getActivity().isDestroyed() || (eVar = fragmentUpcomingMatch.f1641j) == null) {
                return;
            }
            eVar.b = fragmentUpcomingMatch.l;
            eVar.notifyDataSetChanged();
        }
    }
}
