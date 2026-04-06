package androidx.media3.exoplayer.hls;

import androidx.media3.exoplayer.hls.HlsSampleStreamWrapper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f644j;
    public final /* synthetic */ Object k;

    public /* synthetic */ k(Object obj, int i10) {
        this.f644j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f644j) {
            case 0:
                ((HlsSampleStreamWrapper) this.k).maybeFinishPrepare();
                break;
            case 1:
                ((HlsSampleStreamWrapper) this.k).onTracksEnded();
                break;
            default:
                ((HlsSampleStreamWrapper.Callback) this.k).onPrepared();
                break;
        }
    }
}
