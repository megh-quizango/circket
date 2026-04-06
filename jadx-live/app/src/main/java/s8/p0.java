package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends a {
    public final Callable k;
    public final k8.b l;

    public p0(g8.p pVar, Callable<Object> callable, k8.b bVar) {
        super(pVar);
        this.k = callable;
        this.l = bVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Object objCall = this.k.call();
            m8.i.b(objCall, "The initialSupplier returned a null value");
            ((g8.p) this.f3248j).subscribe(new o0(rVar, objCall, this.l, 0));
        } catch (Throwable th) {
            l8.d.c(th, rVar);
        }
    }
}
