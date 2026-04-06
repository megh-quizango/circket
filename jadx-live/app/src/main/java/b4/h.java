package b4;

import android.content.Intent;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.StandingsActivity;
import com.personal.sdk.MyCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements MyCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f892j;
    public final /* synthetic */ MatchSummaryActivity k;

    public /* synthetic */ h(MatchSummaryActivity matchSummaryActivity, int i10) {
        this.f892j = i10;
        this.k = matchSummaryActivity;
    }

    @Override // com.personal.sdk.MyCallback
    public final void callbackCall() {
        switch (this.f892j) {
            case 0:
                MatchSummaryActivity matchSummaryActivity = this.k;
                Intent intent = new Intent(matchSummaryActivity, (Class<?>) StandingsActivity.class);
                intent.putExtra("competitionId", j4.a.f2412a);
                intent.putExtra("series_name", j4.a.c);
                matchSummaryActivity.startActivity(intent);
                break;
            default:
                this.k.finish();
                break;
        }
    }
}
