package androidx.media3.exoplayer.drm;

import androidx.media3.common.Format;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import u3.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f618j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f618j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f618j) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.k).lambda$acquire$0((Format) this.l);
                break;
            default:
                ((OfflineLicenseHelper) this.k).lambda$releaseManagerOnHandlerThread$4((l0) this.l);
                break;
        }
    }
}
