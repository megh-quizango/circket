package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k5 implements g8.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f3377j;

    public k5(AtomicReference atomicReference) {
        this.f3377j = atomicReference;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0008, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // g8.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void subscribe(g8.r r9) {
        /*
            r8 = this;
            s8.i5 r0 = new s8.i5
            r0.<init>(r9)
            r9.onSubscribe(r0)
        L8:
            java.util.concurrent.atomic.AtomicReference r9 = r8.f3377j
            java.lang.Object r1 = r9.get()
            s8.j5 r1 = (s8.j5) r1
            s8.i5[] r2 = s8.j5.o
            if (r1 == 0) goto L1f
            java.util.concurrent.atomic.AtomicReference r3 = r1.k
            java.lang.Object r3 = r3.get()
            if (r3 != r2) goto L1d
            goto L1f
        L1d:
            r4 = r1
            goto L2b
        L1f:
            s8.j5 r3 = new s8.j5
            r3.<init>(r9)
        L24:
            boolean r4 = r9.compareAndSet(r1, r3)
            if (r4 == 0) goto L5a
            r4 = r3
        L2b:
            java.util.concurrent.atomic.AtomicReference r5 = r4.k
        L2d:
            java.lang.Object r9 = r5.get()
            r6 = r9
            s8.i5[] r6 = (s8.i5[]) r6
            if (r6 != r2) goto L37
            goto L8
        L37:
            int r9 = r6.length
            int r1 = r9 + 1
            s8.i5[] r7 = new s8.i5[r1]
            r1 = 0
            java.lang.System.arraycopy(r6, r1, r7, r1, r9)
            r7[r9] = r0
        L42:
            boolean r9 = r5.compareAndSet(r6, r7)
            if (r9 == 0) goto L53
            r9 = 0
            boolean r9 = r0.compareAndSet(r9, r4)
            if (r9 != 0) goto L52
            r4.a(r0)
        L52:
            return
        L53:
            java.lang.Object r9 = r5.get()
            if (r9 == r6) goto L42
            goto L2d
        L5a:
            java.lang.Object r4 = r9.get()
            if (r4 == r1) goto L24
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.k5.subscribe(g8.r):void");
    }
}
