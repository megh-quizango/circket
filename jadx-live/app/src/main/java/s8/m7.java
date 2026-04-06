package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m7 extends a {
    public final k8.c k;
    public final Callable l;

    public m7(g8.p pVar, Callable<Object> callable, k8.c cVar) {
        super(pVar);
        this.k = cVar;
        this.l = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Object objCall = this.l.call();
            m8.i.b(objCall, "The seed supplied is null");
            ((g8.p) this.f3248j).subscribe(new k7(rVar, this.k, objCall));
        } catch (Throwable th) {
            ea.f0.b0(th);
            l8.d.c(th, rVar);
        }
    }
}
