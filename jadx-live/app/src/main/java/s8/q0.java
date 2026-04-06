package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends g8.w implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3439a;
    public final Callable b;
    public final k8.b c;

    public q0(g8.p pVar, Callable<Object> callable, k8.b bVar) {
        this.f3439a = pVar;
        this.b = callable;
        this.c = bVar;
    }

    @Override // n8.a
    public final g8.l a() {
        return new p0(this.f3439a, this.b, this.c);
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        try {
            Object objCall = this.b.call();
            m8.i.b(objCall, "The initialSupplier returned a null value");
            this.f3439a.subscribe(new o0(xVar, objCall, this.c, 1));
        } catch (Throwable th) {
            xVar.onSubscribe(l8.d.f2561j);
            xVar.onError(th);
        }
    }
}
