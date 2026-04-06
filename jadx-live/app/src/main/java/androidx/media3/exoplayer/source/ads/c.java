package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f682j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f682j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f682j) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.k).lambda$onPrepareComplete$0((MediaSource.MediaPeriodId) this.l);
                break;
            case 1:
                ((AdsMediaSource.ComponentListener) this.k).lambda$onAdPlaybackState$0((AdPlaybackState) this.l);
                break;
            default:
                ((AdsMediaSource) this.k).lambda$onChildSourceInfoRefreshed$2((Timeline) this.l);
                break;
        }
    }
}
