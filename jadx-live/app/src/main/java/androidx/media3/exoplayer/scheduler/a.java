package androidx.media3.exoplayer.scheduler;

import androidx.media3.exoplayer.scheduler.RequirementsWatcher;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f678j;
    public final /* synthetic */ RequirementsWatcher.NetworkCallback k;

    public /* synthetic */ a(RequirementsWatcher.NetworkCallback networkCallback, int i10) {
        this.f678j = i10;
        this.k = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f678j) {
            case 0:
                this.k.lambda$postCheckRequirements$0();
                break;
            default:
                this.k.lambda$postRecheckNotMetNetworkRequirements$1();
                break;
        }
    }
}
