package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.DrmSessionEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f620j;
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher k;
    public final /* synthetic */ DrmSessionEventListener l;

    public /* synthetic */ e(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i10) {
        this.f620j = i10;
        this.k = eventDispatcher;
        this.l = drmSessionEventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f620j) {
            case 0:
                this.k.lambda$drmKeysRemoved$4(this.l);
                break;
            case 1:
                this.k.lambda$drmKeysRestored$3(this.l);
                break;
            default:
                this.k.lambda$drmSessionReleased$5(this.l);
                break;
        }
    }
}
