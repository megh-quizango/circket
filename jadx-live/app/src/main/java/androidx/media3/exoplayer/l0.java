package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.MediaSourceList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f653j;
    public final /* synthetic */ MediaSourceList.ForwardingEventListener k;
    public final /* synthetic */ Pair l;

    public /* synthetic */ l0(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, int i10) {
        this.f653j = i10;
        this.k = forwardingEventListener;
        this.l = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f653j) {
            case 0:
                this.k.lambda$onDrmKeysRemoved$10(this.l);
                break;
            case 1:
                this.k.lambda$onDrmKeysRestored$9(this.l);
                break;
            default:
                this.k.lambda$onDrmSessionReleased$11(this.l);
                break;
        }
    }
}
