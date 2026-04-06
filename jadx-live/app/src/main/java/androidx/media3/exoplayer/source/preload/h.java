package androidx.media3.exoplayer.source.preload;

import android.content.Context;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f701j;
    public final /* synthetic */ Context k;

    public /* synthetic */ h(Context context, int i10) {
        this.f701j = i10;
        this.k = context;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f701j) {
            case 0:
                return DefaultPreloadManager.MediaSourceFactorySupplier.lambda$new$0(this.k);
            case 1:
                return DefaultBandwidthMeter.getSingletonInstance(this.k);
            default:
                return DefaultPreloadManager.Builder.lambda$new$1(this.k);
        }
    }
}
