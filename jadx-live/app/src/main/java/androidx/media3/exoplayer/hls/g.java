package androidx.media3.exoplayer.hls;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f641j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;

    public /* synthetic */ g(Object obj, Object obj2, int i10, int i11, int i12) {
        this.f641j = i12;
        this.n = obj;
        this.k = obj2;
        this.l = i10;
        this.m = i11;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f641j) {
            case 0:
                ((HlsInterstitialsAdsLoader.Listener) obj).onAdCompleted((MediaItem) this.n, this.k, this.l, this.m);
                break;
            default:
                HlsInterstitialsAdsLoader.lambda$handlePrepareComplete$2((AdsMediaSource) this.n, this.k, this.l, this.m, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
