package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import java.io.IOException;
import p3.x0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f681j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f681j = i10;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f681j) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.k).lambda$onPrepareError$1((MediaSource.MediaPeriodId) this.l, (IOException) this.m);
                break;
            default:
                ((ServerSideAdInsertionMediaSource) this.k).lambda$setAdPlaybackStates$0((x0) this.l, (Timeline) this.m);
                break;
        }
    }
}
