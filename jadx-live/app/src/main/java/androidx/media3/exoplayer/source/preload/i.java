package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements o3.o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f702j;
    public final /* synthetic */ DefaultPreloadManager.PreloadStatus k;

    public /* synthetic */ i(DefaultPreloadManager.PreloadStatus preloadStatus, int i10) {
        this.f702j = i10;
        this.k = preloadStatus;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        switch (this.f702j) {
            case 0:
                return DefaultPreloadManager.PreCacheHelperListener.lambda$onPrepareError$1(this.k, (DefaultPreloadManager.PreloadStatus) obj);
            case 1:
                return DefaultPreloadManager.PreCacheHelperListener.lambda$onPreCacheProgress$0(this.k, (DefaultPreloadManager.PreloadStatus) obj);
            case 2:
                return DefaultPreloadManager.PreCacheHelperListener.lambda$onDownloadError$2(this.k, (DefaultPreloadManager.PreloadStatus) obj);
            case 3:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onUsedByPlayer$3(this.k, (DefaultPreloadManager.PreloadStatus) obj);
            case 4:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onPreloadError$5(this.k, (DefaultPreloadManager.PreloadStatus) obj);
            case 5:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onLoadedToTheEndOfSource$4(this.k, (DefaultPreloadManager.PreloadStatus) obj);
            default:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$continueOrCompletePreloading$6(this.k, (DefaultPreloadManager.PreloadStatus) obj);
        }
    }
}
