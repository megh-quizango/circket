package androidx.media3.exoplayer.source.ads;

import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f680j;
    public final /* synthetic */ AdsMediaSource k;
    public final /* synthetic */ AdsMediaSource.ComponentListener l;

    public /* synthetic */ a(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener, int i10) {
        this.f680j = i10;
        this.k = adsMediaSource;
        this.l = componentListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f680j) {
            case 0:
                this.k.lambda$prepareSourceInternal$0(this.l);
                break;
            default:
                this.k.lambda$releaseSourceInternal$1(this.l);
                break;
        }
    }
}
