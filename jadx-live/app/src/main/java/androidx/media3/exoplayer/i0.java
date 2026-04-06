package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f648j;
    public final /* synthetic */ MediaSourceList.ForwardingEventListener k;
    public final /* synthetic */ Pair l;
    public final /* synthetic */ MediaLoadData m;

    public /* synthetic */ i0(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData, int i10) {
        this.f648j = i10;
        this.k = forwardingEventListener;
        this.l = pair;
        this.m = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f648j) {
            case 0:
                this.k.lambda$onUpstreamDiscarded$4(this.l, this.m);
                break;
            default:
                this.k.lambda$onDownstreamFormatChanged$5(this.l, this.m);
                break;
        }
    }
}
