package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q6 implements g8.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f3444j;
    public final i6 k;

    public q6(AtomicReference atomicReference, i6 i6Var) {
        this.f3444j = atomicReference;
        this.k = i6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g8.p
    public final void subscribe(g8.r rVar) {
        p6 p6Var;
        loop0: while (true) {
            p6Var = (p6) this.f3444j.get();
            if (p6Var != null) {
                break;
            }
            p6 p6Var2 = new p6(this.k.call());
            AtomicReference atomicReference = this.f3444j;
            while (!atomicReference.compareAndSet(null, p6Var2)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            p6Var = p6Var2;
            break loop0;
        }
        j6 j6Var = new j6(p6Var, rVar);
        rVar.onSubscribe(j6Var);
        AtomicReference atomicReference2 = p6Var.l;
        loop2: while (true) {
            j6[] j6VarArr = (j6[]) atomicReference2.get();
            if (j6VarArr != p6.o) {
                int length = j6VarArr.length;
                j6[] j6VarArr2 = new j6[length + 1];
                System.arraycopy(j6VarArr, 0, j6VarArr2, 0, length);
                j6VarArr2[length] = j6Var;
                while (!atomicReference2.compareAndSet(j6VarArr, j6VarArr2)) {
                    if (atomicReference2.get() != j6VarArr) {
                        break;
                    }
                }
                break loop2;
            }
            break;
        }
        if (j6Var.m) {
            p6Var.a(j6Var);
        } else {
            p6Var.f3433j.a(j6Var);
        }
    }
}
