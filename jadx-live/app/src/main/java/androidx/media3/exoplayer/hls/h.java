package androidx.media3.exoplayer.hls;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f642j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ h(int i10, Object obj, int i11, Object obj2, int i12, Object obj3) {
        this.f642j = i12;
        this.n = obj;
        this.k = obj2;
        this.l = i10;
        this.m = i11;
        this.o = obj3;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f642j) {
            case 0:
                ((HlsInterstitialsAdsLoader.Listener) obj).onMetadata((MediaItem) this.n, this.k, this.l, this.m, (Metadata) this.o);
                break;
            default:
                HlsInterstitialsAdsLoader.lambda$handlePrepareError$3((AdsMediaSource) this.n, this.k, this.l, this.m, (IOException) this.o, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
