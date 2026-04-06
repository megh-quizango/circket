package ea;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends m1 {
    public final k n;

    public n(k kVar) {
        this.n = kVar;
    }

    @Override // ea.m1
    public final boolean i() {
        return true;
    }

    @Override // ea.m1
    public final void j(Throwable th) {
        n1 n1VarH = h();
        k kVar = this.n;
        Throwable thR = kVar.r(n1VarH);
        if (kVar.x()) {
            i9.e eVar = kVar.m;
            kotlin.jvm.internal.s.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            ja.f fVar = (ja.f) eVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ja.f.f2427q;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(fVar);
                ja.x xVar = ja.g.b;
                if (!kotlin.jvm.internal.s.b(obj, xVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(fVar, xVar, thR)) {
                    if (atomicReferenceFieldUpdater.get(fVar) != xVar) {
                        break;
                    }
                }
                return;
            }
        }
        kVar.g(thR);
        if (kVar.x()) {
            return;
        }
        kVar.l();
    }
}
