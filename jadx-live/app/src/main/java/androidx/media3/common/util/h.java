package androidx.media3.common.util;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f568j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Runnable n;

    public /* synthetic */ h(Object obj, Runnable runnable, boolean z10, boolean z11, int i10) {
        this.f568j = i10;
        this.m = obj;
        this.n = runnable;
        this.k = z10;
        this.l = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f568j) {
            case 0:
                ((WakeLockManager) this.m).lambda$postUpdateWakeLock$2((c) this.n, this.k, this.l);
                break;
            default:
                ((WifiLockManager) this.m).lambda$postUpdateWifiLock$2((c) this.n, this.k, this.l);
                break;
        }
    }
}
