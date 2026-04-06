package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.preload.PreCacheHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f710j;
    public final /* synthetic */ PreCacheHelper.ReleasableExecutorSupplier k;

    public /* synthetic */ q(PreCacheHelper.ReleasableExecutorSupplier releasableExecutorSupplier, int i10) {
        this.f710j = i10;
        this.k = releasableExecutorSupplier;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f710j) {
            case 0:
                this.k.lambda$onExecutorReleased$0();
                break;
            default:
                this.k.onExecutorReleased();
                break;
        }
    }
}
