package s8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n3 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterable f3405j;

    public n3(Iterable<Object> iterable) {
        this.f3405j = iterable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Iterator it = this.f3405j.iterator();
            try {
                if (!it.hasNext()) {
                    l8.d.a(rVar);
                    return;
                }
                m3 m3Var = new m3(rVar, it);
                rVar.onSubscribe(m3Var);
                if (m3Var.m) {
                    return;
                }
                while (!m3Var.l) {
                    try {
                        Object next = m3Var.k.next();
                        m8.i.b(next, "The iterator returned a null value");
                        m3Var.f3392j.onNext(next);
                        if (m3Var.l) {
                            return;
                        }
                        try {
                            if (!m3Var.k.hasNext()) {
                                if (m3Var.l) {
                                    return;
                                }
                                m3Var.f3392j.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            ea.f0.b0(th);
                            m3Var.f3392j.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        m3Var.f3392j.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                ea.f0.b0(th3);
                l8.d.c(th3, rVar);
            }
        } catch (Throwable th4) {
            ea.f0.b0(th4);
            l8.d.c(th4, rVar);
        }
    }
}
