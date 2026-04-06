package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f619j;
    public final /* synthetic */ Object k;

    public /* synthetic */ d(Object obj, int i10) {
        this.f619j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f619j) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.k).lambda$release$1();
                break;
            default:
                ((DefaultDrmSession) this.k).release(null);
                break;
        }
    }
}
