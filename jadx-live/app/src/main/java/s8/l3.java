package s8;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l3 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Future f3384j;
    public final long k;
    public final TimeUnit l;

    public l3(Future<Object> future, long j10, TimeUnit timeUnit) {
        this.f3384j = future;
        this.k = j10;
        this.l = timeUnit;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        o8.i iVar = new o8.i(rVar);
        rVar.onSubscribe(iVar);
        if (iVar.get() == 4) {
            return;
        }
        try {
            TimeUnit timeUnit = this.l;
            Future future = this.f3384j;
            Object obj = timeUnit != null ? future.get(this.k, timeUnit) : future.get();
            m8.i.b(obj, "Future returned null");
            iVar.a(obj);
        } catch (Throwable th) {
            ea.f0.b0(th);
            if (iVar.get() == 4) {
                return;
            }
            rVar.onError(th);
        }
    }
}
