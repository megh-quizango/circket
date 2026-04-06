package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l5 extends y8.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3386j;
    public final AtomicReference k;
    public final k5 l;

    public l5(k5 k5Var, g8.l lVar, AtomicReference atomicReference) {
        this.l = k5Var;
        this.f3386j = lVar;
        this.k = atomicReference;
    }

    @Override // y8.a
    public final void d(k8.f fVar) {
        j5 j5Var;
        loop0: while (true) {
            AtomicReference atomicReference = this.k;
            j5Var = (j5) atomicReference.get();
            if (j5Var != null && j5Var.k.get() != j5.o) {
                break;
            }
            j5 j5Var2 = new j5(atomicReference);
            while (!atomicReference.compareAndSet(j5Var, j5Var2)) {
                if (atomicReference.get() != j5Var) {
                    break;
                }
            }
            j5Var = j5Var2;
            break loop0;
        }
        AtomicBoolean atomicBoolean = j5Var.l;
        boolean z10 = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            fVar.accept(j5Var);
            if (z10) {
                this.f3386j.subscribe(j5Var);
            }
        } catch (Throwable th) {
            ea.f0.b0(th);
            throw x8.h.d(th);
        }
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        this.l.subscribe(rVar);
    }
}
