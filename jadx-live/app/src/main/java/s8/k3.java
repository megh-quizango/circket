package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k3 extends g8.l implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Callable f3375j;

    public k3(Callable<Object> callable) {
        this.f3375j = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        Object objCall = this.f3375j.call();
        m8.i.b(objCall, "The callable returned a null value");
        return objCall;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        o8.i iVar = new o8.i(rVar);
        rVar.onSubscribe(iVar);
        if (iVar.get() == 4) {
            return;
        }
        try {
            Object objCall = this.f3375j.call();
            m8.i.b(objCall, "Callable returned null");
            iVar.a(objCall);
        } catch (Throwable th) {
            ea.f0.b0(th);
            if (iVar.get() == 4) {
                com.bumptech.glide.d.d0(th);
            } else {
                rVar.onError(th);
            }
        }
    }
}
