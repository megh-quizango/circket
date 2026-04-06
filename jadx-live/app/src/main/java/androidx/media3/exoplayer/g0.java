package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.drm.KeyRequestInfo;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f631j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ g0(Object obj, Object obj2, Object obj3, int i10) {
        this.f631j = i10;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f631j) {
            case 0:
                ((MediaPeriodQueue) this.k).lambda$notifyQueueUpdate$0((p3.p0) this.l, (MediaSource.MediaPeriodId) this.m);
                break;
            case 1:
                ((MediaSourceList.ForwardingEventListener) this.k).lambda$onDrmKeysLoaded$7((Pair) this.l, (KeyRequestInfo) this.m);
                break;
            default:
                ((MediaSourceList.ForwardingEventListener) this.k).lambda$onDrmSessionManagerError$8((Pair) this.l, (Exception) this.m);
                break;
        }
    }
}
