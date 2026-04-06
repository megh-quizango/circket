package r;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3020j;
    public final /* synthetic */ w k;

    public /* synthetic */ s(w wVar, int i10) {
        this.f3020j = i10;
        this.k = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f3020j;
        w wVar = this.k;
        switch (i10) {
            case 0:
                boolean z10 = w.f3022d0;
                Drawable.Callback callback = wVar.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(wVar);
                    return;
                }
                return;
            default:
                Semaphore semaphore = wVar.X;
                a0.b bVar = wVar.f3038z;
                if (bVar == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    bVar.q(wVar.k.c());
                    if (w.f3022d0 && wVar.V) {
                        if (wVar.Y == null) {
                            wVar.Y = new Handler(Looper.getMainLooper());
                            wVar.Z = new s(wVar, 0);
                        }
                        wVar.Y.post(wVar.Z);
                    }
                    break;
                } catch (InterruptedException unused) {
                } catch (Throwable th) {
                    semaphore.release();
                    throw th;
                }
                semaphore.release();
                return;
        }
    }
}
