package androidx.media3.common.util;

import com.google.firebase.database.connection.PersistentConnectionImpl;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f567j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;

    public /* synthetic */ g(Object obj, boolean z10, boolean z11, int i10) {
        this.f567j = i10;
        this.m = obj;
        this.k = z10;
        this.l = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f567j) {
            case 0:
                ((WakeLockManager) this.m).lambda$postUpdateWakeLock$0(this.k, this.l);
                break;
            case 1:
                ((WifiLockManager) this.m).lambda$postUpdateWifiLock$0(this.k, this.l);
                break;
            default:
                ((PersistentConnectionImpl) this.m).lambda$tryScheduleReconnect$3(this.k, this.l);
                break;
        }
    }
}
