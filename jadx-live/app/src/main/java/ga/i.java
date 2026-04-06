package ga;

import ea.j1;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i extends ea.a implements h {
    public final h m;

    public i(i9.j jVar, h hVar, boolean z10, boolean z11) {
        super(jVar, z10, z11);
        this.m = hVar;
    }

    @Override // ea.n1, ea.i1
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new j1(y(), null, this);
        }
        w(cancellationException);
    }

    @Override // ga.z
    public final Object e(i9.e eVar, Object obj) {
        return this.m.e(eVar, obj);
    }

    @Override // ga.y
    public final Object f(i9.e eVar) {
        return this.m.f(eVar);
    }

    @Override // ga.z
    public final Object h(Object obj) {
        return this.m.h(obj);
    }

    @Override // ga.y
    public final j iterator() {
        return this.m.iterator();
    }

    @Override // ga.y
    public final Object k() {
        return this.m.k();
    }

    @Override // ga.z
    public final void l(u uVar) {
        this.m.l(uVar);
    }

    @Override // ga.z
    public final boolean n(Throwable th) {
        return this.m.n(th);
    }

    @Override // ga.z
    public final boolean r() {
        return this.m.r();
    }

    @Override // ea.n1
    public final void w(CancellationException cancellationException) {
        this.m.cancel(cancellationException);
        v(cancellationException);
    }
}
