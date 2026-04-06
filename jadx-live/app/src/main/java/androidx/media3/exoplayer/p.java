package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f671j;
    public final /* synthetic */ boolean k;

    public /* synthetic */ p(boolean z10, int i10) {
        this.f671j = i10;
        this.k = z10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f671j) {
            case 0:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.k);
                break;
            case 1:
                ((Player.Listener) obj).onShuffleModeEnabledChanged(this.k);
                break;
            default:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.k);
                break;
        }
    }
}
