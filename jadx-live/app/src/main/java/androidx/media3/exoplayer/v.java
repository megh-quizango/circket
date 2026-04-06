package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f726j;
    public final /* synthetic */ long k;

    public /* synthetic */ v(long j10, int i10) {
        this.f726j = i10;
        this.k = j10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f726j) {
            case 0:
                ((Player.Listener) obj).onSeekBackIncrementChanged(this.k);
                break;
            case 1:
                ((Player.Listener) obj).onMaxSeekToPreviousPositionChanged(this.k);
                break;
            default:
                ((Player.Listener) obj).onSeekForwardIncrementChanged(this.k);
                break;
        }
    }
}
