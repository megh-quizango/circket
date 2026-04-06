package androidx.media3.common.util;

import android.content.Context;
import androidx.media3.common.util.NetworkTypeObserver;
import o3.l;
import u3.f0;
import u3.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f564j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f564j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f564j) {
            case 0:
                ((NetworkTypeObserver.Receiver) this.k).lambda$onReceive$0((Context) this.l);
                break;
            case 1:
                ((BackgroundThreadStateHandler) this.k).lambda$updateStateAsync$1((l) this.l);
                break;
            case 2:
                ((NetworkTypeObserver) this.k).lambda$new$0((Context) this.l);
                break;
            default:
                Util.lambda$transformFutureAsync$1((l0) this.k, (f0) this.l);
                break;
        }
    }
}
