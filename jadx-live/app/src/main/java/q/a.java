package q;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.livecricket.matchupdate.fastcricketscore.Activity.FantasyActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.FirstPageActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.NoLiveStreamingActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionViewActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.TournamentListActivity;
import e0.l;
import java.io.ByteArrayInputStream;
import java.util.concurrent.Executor;
import r.d0;
import t1.i;
import u1.o;
import u2.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2900j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2900j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f2900j;
        Object obj = this.k;
        switch (i10) {
            case 0:
                ConstraintTrackingWorker.startWork$lambda$0((ConstraintTrackingWorker) obj);
                break;
            case 1:
                l.b((ByteArrayInputStream) obj);
                break;
            case 2:
                Executor executor = d0.e;
                ((d0) obj).c();
                break;
            case 3:
                t1.l lVar = (t1.l) obj;
                ((o) lVar.d).f(new i(lVar, 2));
                break;
            case 4:
                ((f) obj).a(true);
                break;
            case 5:
                int i11 = FantasyActivity.f1563r;
                ((FantasyActivity) obj).setRequestedOrientation(1);
                break;
            case 6:
                int i12 = FirstPageActivity.o;
                ((FirstPageActivity) obj).setRequestedOrientation(1);
                break;
            case 7:
                int i13 = LiveStreamingListActivity.f1567e0;
                ((LiveStreamingListActivity) obj).setRequestedOrientation(1);
                break;
            case 8:
                int i14 = NoLiveStreamingActivity.f1583t;
                ((NoLiveStreamingActivity) obj).setRequestedOrientation(1);
                break;
            case 9:
                int i15 = PredictionListActivity.f1588t;
                ((PredictionListActivity) obj).setRequestedOrientation(1);
                break;
            case 10:
                int i16 = PredictionViewActivity.f1593s;
                ((PredictionViewActivity) obj).setRequestedOrientation(1);
                break;
            default:
                int i17 = TournamentListActivity.f1597t;
                ((TournamentListActivity) obj).setRequestedOrientation(1);
                break;
        }
    }
}
