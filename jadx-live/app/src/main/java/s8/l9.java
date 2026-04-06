package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l9 extends g8.w implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3388a;
    public final Callable b;

    public l9(g8.p pVar, int i10) {
        this.f3388a = pVar;
        this.b = new m8.a(i10);
    }

    @Override // n8.a
    public final g8.l a() {
        return new k9(this.f3388a, (Callable<Collection<Object>>) this.b);
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        try {
            Object objCall = this.b.call();
            m8.i.b(objCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f3388a.subscribe(new o4(xVar, (Collection) objCall, 3));
        } catch (Throwable th) {
            ea.f0.b0(th);
            xVar.onSubscribe(l8.d.f2561j);
            xVar.onError(th);
        }
    }

    public l9(g8.p pVar, Callable<Collection<Object>> callable) {
        this.f3388a = pVar;
        this.b = callable;
    }
}
