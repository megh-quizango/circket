package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f695j;
    public final /* synthetic */ BasePreloadManager k;
    public final /* synthetic */ MediaSource l;
    public final /* synthetic */ o3.o m;

    public /* synthetic */ a(BasePreloadManager basePreloadManager, MediaSource mediaSource, o3.o oVar, int i10) {
        this.f695j = i10;
        this.k = basePreloadManager;
        this.l = mediaSource;
        this.m = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f695j) {
            case 0:
                this.k.lambda$onSkipped$8(this.l, this.m);
                break;
            default:
                this.k.lambda$onCompleted$1(this.l, this.m);
                break;
        }
    }
}
