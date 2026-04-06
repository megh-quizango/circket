package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements o3.o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f703j;

    public /* synthetic */ j(int i10) {
        this.f703j = i10;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        DefaultPreloadManager.PreloadStatus preloadStatus = (DefaultPreloadManager.PreloadStatus) obj;
        switch (this.f703j) {
            case 0:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onSourcePrepared$0(preloadStatus);
            case 1:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onTracksSelected$1(preloadStatus);
            default:
                return DefaultPreloadManager.lambda$preloadMediaSourceHolderInternal$1(preloadStatus);
        }
    }
}
