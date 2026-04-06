package androidx.media3.common;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import n1.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements ListenerSet.Event, v1.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f547j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ g(int i10, int i11, Object obj, Object obj2) {
        this.f547j = i11;
        this.l = obj;
        this.m = obj2;
        this.k = i10;
    }

    @Override // v1.b
    public Object execute() {
        t1.j jVar = (t1.j) this.l;
        jVar.d.b((x) this.m, this.k + 1);
        return null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f547j) {
            case 0:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$35(this.k, (Player.PositionInfo) this.l, (Player.PositionInfo) this.m, (Player.Listener) obj);
                break;
            default:
                ((AnalyticsListener) obj).onMediaItemTransition((AnalyticsListener.EventTime) this.l, (MediaItem) this.m, this.k);
                break;
        }
    }

    public /* synthetic */ g(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
        this.f547j = 0;
        this.k = i10;
        this.l = positionInfo;
        this.m = positionInfo2;
    }
}
