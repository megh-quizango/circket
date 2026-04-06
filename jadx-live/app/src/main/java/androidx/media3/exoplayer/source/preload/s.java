package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f712j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ s(Object obj, Object obj2, Object obj3, int i10) {
        this.f712j = i10;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f712j) {
            case 0:
                ((PreloadMediaSource.PreloadMediaPeriodCallback) this.k).lambda$maybeContinueLoading$2((MediaPeriod) this.l, (MediaSource.MediaPeriodId) this.m);
                break;
            case 1:
                ((BasePreloadManager) this.k).lambda$onMediaSourceUpdated$9((MediaItem) this.l, (MediaSource) this.m);
                break;
            default:
                ((BasePreloadManager) this.k).lambda$onCompleted$3((MediaItem) this.l, (o3.o) this.m);
                break;
        }
    }
}
