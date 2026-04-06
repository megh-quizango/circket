package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f700j;
    public final /* synthetic */ Object k;

    public /* synthetic */ g(Object obj, int i10) {
        this.f700j = i10;
        this.k = obj;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f700j) {
            case 0:
                return DefaultPreloadManager.Builder.lambda$setLoadControl$3((LoadControl) this.k);
            case 1:
                return DefaultPreloadManager.Builder.lambda$setRenderersFactory$2((RenderersFactory) this.k);
            default:
                return DefaultPreloadManager.Builder.lambda$setBandwidthMeter$4((BandwidthMeter) this.k);
        }
    }
}
