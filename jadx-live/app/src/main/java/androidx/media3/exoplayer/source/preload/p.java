package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.preload.PreCacheHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f709j;
    public final /* synthetic */ PreCacheHelper.DownloadCallback k;
    public final /* synthetic */ PreCacheHelper.Task l;

    public /* synthetic */ p(PreCacheHelper.DownloadCallback downloadCallback, PreCacheHelper.Task task, int i10) {
        this.f709j = i10;
        this.k = downloadCallback;
        this.l = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f709j) {
            case 0:
                this.k.lambda$onDownloadProgress$5(this.l);
                break;
            default:
                this.k.lambda$onDownloadStopped$3(this.l);
                break;
        }
    }
}
