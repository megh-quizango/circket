package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f713j;
    public final /* synthetic */ PreloadMediaSource.PreloadMediaPeriodCallback k;
    public final /* synthetic */ MediaPeriod l;

    public /* synthetic */ t(PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback, MediaPeriod mediaPeriod, int i10) {
        this.f713j = i10;
        this.k = preloadMediaPeriodCallback;
        this.l = mediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f713j) {
            case 0:
                this.k.lambda$onPrepared$0(this.l);
                break;
            default:
                this.k.lambda$onContinueLoadingRequested$1(this.l);
                break;
        }
    }
}
