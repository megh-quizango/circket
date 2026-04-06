package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3427j;
    public final q[] k;
    public final AtomicInteger l = new AtomicInteger();

    public p(g8.r rVar, int i10) {
        this.f3427j = rVar;
        this.k = new q[i10];
    }

    public final boolean a(int i10) {
        AtomicInteger atomicInteger = this.l;
        int i11 = atomicInteger.get();
        int i12 = 0;
        if (i11 != 0) {
            return i11 == i10;
        }
        if (!atomicInteger.compareAndSet(0, i10)) {
            return false;
        }
        q[] qVarArr = this.k;
        int length = qVarArr.length;
        while (i12 < length) {
            int i13 = i12 + 1;
            if (i13 != i10) {
                q qVar = qVarArr[i12];
                qVar.getClass();
                l8.c.a(qVar);
            }
            i12 = i13;
        }
        return true;
    }

    @Override // i8.b
    public final void dispose() {
        AtomicInteger atomicInteger = this.l;
        if (atomicInteger.get() != -1) {
            atomicInteger.lazySet(-1);
            for (q qVar : this.k) {
                qVar.getClass();
                l8.c.a(qVar);
            }
        }
    }
}
