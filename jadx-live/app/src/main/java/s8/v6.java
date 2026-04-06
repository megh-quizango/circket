package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v6 extends y8.a implements l8.f {
    public static final s0.m0 n = new s0.m0(4);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3503j;
    public final AtomicReference k;
    public final i6 l;
    public final q6 m;

    public v6(q6 q6Var, g8.l lVar, AtomicReference atomicReference, i6 i6Var) {
        this.m = q6Var;
        this.f3503j = lVar;
        this.k = atomicReference;
        this.l = i6Var;
    }

    public static v6 e(g8.l lVar, i6 i6Var) {
        AtomicReference atomicReference = new AtomicReference();
        return new v6(new q6(atomicReference, i6Var), lVar, atomicReference, i6Var);
    }

    @Override // l8.f
    public final void a(i8.b bVar) {
        AtomicReference atomicReference;
        p6 p6Var = (p6) bVar;
        do {
            atomicReference = this.k;
            if (atomicReference.compareAndSet(p6Var, null)) {
                return;
            }
        } while (atomicReference.get() == p6Var);
    }

    @Override // y8.a
    public final void d(k8.f fVar) {
        p6 p6Var;
        loop0: while (true) {
            AtomicReference atomicReference = this.k;
            p6Var = (p6) atomicReference.get();
            if (p6Var != null && p6Var.l.get() != p6.o) {
                break;
            }
            p6 p6Var2 = new p6(this.l.call());
            while (!atomicReference.compareAndSet(p6Var, p6Var2)) {
                if (atomicReference.get() != p6Var) {
                    break;
                }
            }
            p6Var = p6Var2;
            break loop0;
        }
        AtomicBoolean atomicBoolean = p6Var.m;
        boolean z10 = !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
        try {
            fVar.accept(p6Var);
            if (z10) {
                this.f3503j.subscribe(p6Var);
            }
        } catch (Throwable th) {
            if (z10) {
                atomicBoolean.compareAndSet(true, false);
            }
            ea.f0.b0(th);
            throw x8.h.d(th);
        }
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        this.m.subscribe(rVar);
    }
}
