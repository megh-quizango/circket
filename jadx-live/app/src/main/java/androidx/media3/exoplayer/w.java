package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f739j;
    public final /* synthetic */ int k;

    public /* synthetic */ w(int i10, int i11) {
        this.f739j = i11;
        this.k = i10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f739j) {
            case 0:
                ((Player.Listener) obj).onRepeatModeChanged(this.k);
                break;
            default:
                ((Player.Listener) obj).onAudioSessionIdChanged(this.k);
                break;
        }
    }
}
