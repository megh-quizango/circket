package androidx.media3.exoplayer.source.preload;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f699j;
    public final /* synthetic */ Object k;

    public /* synthetic */ e(Object obj, int i10) {
        this.f699j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f699j) {
            case 0:
                ((DefaultPreloadManager) this.k).lambda$releasePreloadUtils$2();
                break;
            default:
                ((PreCacheHelper) this.k).lambda$stop$1();
                break;
        }
    }
}
