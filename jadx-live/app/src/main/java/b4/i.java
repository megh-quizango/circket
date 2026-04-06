package b4;

import androidx.work.WorkRequest;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends j4.c {
    public final /* synthetic */ MatchSummaryActivity g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MatchSummaryActivity matchSummaryActivity) {
        super(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, 1000L, true);
        this.g = matchSummaryActivity;
    }

    @Override // j4.c
    public final void a() {
        MatchSummaryActivity matchSummaryActivity = this.g;
        m4.c cVar = matchSummaryActivity.m;
        if (cVar != null) {
            cVar.a();
        }
        a4.g gVar = matchSummaryActivity.n;
        if (gVar != null) {
            gVar.f();
        }
        m4.a aVar = matchSummaryActivity.o;
        if (aVar != null) {
            aVar.a();
        }
        matchSummaryActivity.r();
    }
}
