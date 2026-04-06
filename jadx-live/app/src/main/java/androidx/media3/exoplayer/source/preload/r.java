package androidx.media3.exoplayer.source.preload;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f711j;
    public final /* synthetic */ PreloadMediaSource k;

    public /* synthetic */ r(PreloadMediaSource preloadMediaSource, int i10) {
        this.f711j = i10;
        this.k = preloadMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f711j) {
            case 0:
                this.k.lambda$releasePreloadMediaSource$3();
                break;
            case 1:
                this.k.lambda$clear$1();
                break;
            default:
                this.k.checkForPreloadError();
                break;
        }
    }
}
