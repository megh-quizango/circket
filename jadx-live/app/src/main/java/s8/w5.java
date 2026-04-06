package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w5 extends g8.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3535a;
    public final Callable b;
    public final k8.c c;

    public w5(g8.p pVar, Callable<Object> callable, k8.c cVar) {
        this.f3535a = pVar;
        this.b = callable;
        this.c = cVar;
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        try {
            Object objCall = this.b.call();
            m8.i.b(objCall, "The seedSupplier returned a null value");
            this.f3535a.subscribe(new q4(xVar, this.c, objCall));
        } catch (Throwable th) {
            ea.f0.b0(th);
            xVar.onSubscribe(l8.d.f2561j);
            xVar.onError(th);
        }
    }
}
