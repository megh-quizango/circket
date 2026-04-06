package androidx.media3.common.util;

import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.WakeLockManager;
import androidx.media3.common.util.WifiLockManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f563j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c(Object obj, int i10) {
        this.f563j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f563j) {
            case 0:
                ((NetworkTypeObserver.ListenerHolder) this.k).lambda$callOnNetworkTypeChanged$0();
                break;
            case 1:
                WakeLockManager.WakeLockManagerInternal.access$200((WakeLockManager.WakeLockManagerInternal) this.k);
                break;
            default:
                WifiLockManager.WifiLockManagerInternal.access$100((WifiLockManager.WifiLockManagerInternal) this.k);
                break;
        }
    }
}
