package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o5 extends y8.a implements l8.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p f3422j;
    public final AtomicReference k = new AtomicReference();

    public o5(g8.p pVar) {
        this.f3422j = pVar;
    }

    @Override // l8.f
    public final void a(i8.b bVar) {
        AtomicReference atomicReference;
        n5 n5Var = (n5) bVar;
        do {
            atomicReference = this.k;
            if (atomicReference.compareAndSet(n5Var, null)) {
                return;
            }
        } while (atomicReference.get() == n5Var);
    }

    @Override // y8.a
    public final void d(k8.f fVar) {
        n5 n5Var;
        loop0: while (true) {
            AtomicReference atomicReference = this.k;
            n5Var = (n5) atomicReference.get();
            if (n5Var != null && n5Var.get() != n5.o) {
                break;
            }
            n5 n5Var2 = new n5(atomicReference);
            while (!atomicReference.compareAndSet(n5Var, n5Var2)) {
                if (atomicReference.get() != n5Var) {
                    break;
                }
            }
            n5Var = n5Var2;
            break loop0;
        }
        AtomicBoolean atomicBoolean = n5Var.f3407j;
        boolean z10 = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            fVar.accept(n5Var);
            if (z10) {
                this.f3422j.subscribe(n5Var);
            }
        } catch (Throwable th) {
            ea.f0.b0(th);
            throw x8.h.d(th);
        }
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        n5 n5Var;
        m5[] m5VarArr;
        m5[] m5VarArr2;
        loop0: while (true) {
            AtomicReference atomicReference = this.k;
            n5Var = (n5) atomicReference.get();
            if (n5Var != null) {
                break;
            }
            n5 n5Var2 = new n5(atomicReference);
            while (!atomicReference.compareAndSet(n5Var, n5Var2)) {
                if (atomicReference.get() != n5Var) {
                    break;
                }
            }
            n5Var = n5Var2;
            break loop0;
        }
        m5 m5Var = new m5(rVar, n5Var);
        rVar.onSubscribe(m5Var);
        do {
            m5VarArr = (m5[]) n5Var.get();
            if (m5VarArr == n5.o) {
                Throwable th = n5Var.m;
                if (th != null) {
                    rVar.onError(th);
                    return;
                } else {
                    rVar.onComplete();
                    return;
                }
            }
            int length = m5VarArr.length;
            m5VarArr2 = new m5[length + 1];
            System.arraycopy(m5VarArr, 0, m5VarArr2, 0, length);
            m5VarArr2[length] = m5Var;
        } while (!n5Var.compareAndSet(m5VarArr, m5VarArr2));
        if (m5Var.get() == null) {
            n5Var.a(m5Var);
        }
    }
}
