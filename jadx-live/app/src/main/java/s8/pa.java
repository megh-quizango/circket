package s8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class pa extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3437j;
    public final Iterable k;
    public final k8.c l;

    public pa(g8.l<Object> lVar, Iterable<Object> iterable, k8.c cVar) {
        this.f3437j = lVar;
        this.k = iterable;
        this.l = cVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Iterator it = this.k.iterator();
            m8.i.b(it, "The iterator returned by other is null");
            try {
                if (!it.hasNext()) {
                    l8.d.a(rVar);
                } else {
                    this.f3437j.subscribe(new o0(rVar, it, this.l));
                }
            } catch (Throwable th) {
                ea.f0.b0(th);
                l8.d.c(th, rVar);
            }
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            l8.d.c(th2, rVar);
        }
    }
}
