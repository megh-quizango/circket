package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends AtomicInteger implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3389j;
    public final n0 k;
    public f1.i l;
    public int m;
    public long n;
    public volatile boolean o;

    public m0(g8.r rVar, n0 n0Var) {
        this.f3389j = rVar;
        this.k = n0Var;
        this.l = n0Var.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i8.b
    public final void dispose() {
        m0[] m0VarArr;
        if (this.o) {
            return;
        }
        this.o = true;
        AtomicReference atomicReference = this.k.m;
        while (true) {
            m0[] m0VarArr2 = (m0[]) atomicReference.get();
            int length = m0VarArr2.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (m0VarArr2[i10] == this) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                m0VarArr = n0.f3398t;
            } else {
                m0[] m0VarArr3 = new m0[length - 1];
                System.arraycopy(m0VarArr2, 0, m0VarArr3, 0, i10);
                System.arraycopy(m0VarArr2, i10 + 1, m0VarArr3, i10, (length - i10) - 1);
                m0VarArr = m0VarArr3;
            }
            while (!atomicReference.compareAndSet(m0VarArr2, m0VarArr)) {
                if (atomicReference.get() != m0VarArr2) {
                    break;
                }
            }
            return;
        }
    }
}
