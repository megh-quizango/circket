package androidx.media3.exoplayer.drm;

import u3.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f624j;
    public final /* synthetic */ OfflineLicenseHelper k;
    public final /* synthetic */ DrmSession l;
    public final /* synthetic */ l0 m;

    public /* synthetic */ i(DrmSession drmSession, OfflineLicenseHelper offlineLicenseHelper, l0 l0Var) {
        this.f624j = 1;
        this.k = offlineLicenseHelper;
        this.l = drmSession;
        this.m = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f624j) {
            case 0:
                this.k.lambda$getLicenseDurationRemainingSec$0(this.m, this.l);
                break;
            case 1:
                this.k.lambda$acquireFirstSessionOnHandlerThread$3(this.l, this.m);
                break;
            default:
                this.k.lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(this.m, this.l);
                break;
        }
    }

    public /* synthetic */ i(OfflineLicenseHelper offlineLicenseHelper, l0 l0Var, DrmSession drmSession, int i10) {
        this.f624j = i10;
        this.k = offlineLicenseHelper;
        this.m = l0Var;
        this.l = drmSession;
    }
}
