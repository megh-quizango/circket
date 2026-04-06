package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Callable f3472j;

    public t2(Callable<? extends Throwable> callable) {
        this.f3472j = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Object objCall = this.f3472j.call();
            m8.i.b(objCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = (Throwable) objCall;
        } catch (Throwable th) {
            th = th;
            ea.f0.b0(th);
        }
        l8.d.c(th, rVar);
    }
}
