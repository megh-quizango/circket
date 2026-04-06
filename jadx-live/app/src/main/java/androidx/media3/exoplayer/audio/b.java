package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f598j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Object l;

    public /* synthetic */ b(Object obj, long j10, int i10) {
        this.f598j = i10;
        this.l = obj;
        this.k = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f598j) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.l).lambda$positionAdvancing$3(this.k);
                break;
            default:
                ((PreloadMediaSource) this.l).lambda$preload$0(this.k);
                break;
        }
    }
}
