package androidx.media3.exoplayer.hls;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f639j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f639j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f639j) {
            case 0:
                ((HlsInterstitialsAdsLoader.LoaderCallback) this.k).lambda$onLoadCompleted$1((HlsInterstitialsAdsLoader.AssetList) this.l, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            case 1:
                HlsInterstitialsAdsLoader.PlayerListener.lambda$onPlaybackStateChanged$4((ExoPlayer) this.k, this.l, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            default:
                HlsInterstitialsAdsLoader.lambda$stop$4((AdsMediaSource) this.k, (AdPlaybackState) this.l, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
