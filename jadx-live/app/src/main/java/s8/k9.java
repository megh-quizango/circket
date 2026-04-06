package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k9 extends a {
    public final Callable k;

    public k9(g8.p pVar, int i10) {
        super(pVar);
        this.k = new m8.a(i10);
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Object objCall = this.k.call();
            m8.i.b(objCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            ((g8.p) this.f3248j).subscribe(new o4(rVar, (Collection) objCall, 2));
        } catch (Throwable th) {
            ea.f0.b0(th);
            l8.d.c(th, rVar);
        }
    }

    public k9(g8.p pVar, Callable<Collection<Object>> callable) {
        super(pVar);
        this.k = callable;
    }
}
