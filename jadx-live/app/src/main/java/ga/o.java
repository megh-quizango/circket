package ga;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends ja.v {
    public final c n;
    public final /* synthetic */ AtomicReferenceArray o;

    public o(long j10, o oVar, c cVar, int i10) {
        super(j10, oVar, i10);
        this.n = cVar;
        this.o = new AtomicReferenceArray(f.b * 2);
    }

    @Override // ja.v
    public final int g() {
        return f.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x005a, code lost:
    
        n(r8, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005d, code lost:
    
        if (r1 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
    
        kotlin.jvm.internal.s.d(r4);
        r8 = r4.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        if (r8 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0066, code lost:
    
        ea.f0.i(r8, r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0069, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // ja.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(i9.j r7, int r8) {
        /*
            r6 = this;
            int r0 = ga.f.b
            if (r8 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r8 = r8 - r0
        La:
            int r0 = r8 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r6.o
            java.lang.Object r0 = r2.get(r0)
        L12:
            java.lang.Object r2 = r6.l(r8)
            boolean r3 = r2 instanceof ea.l2
            ga.c r4 = r6.n
            r5 = 0
            if (r3 != 0) goto L6a
            boolean r3 = r2 instanceof ga.a0
            if (r3 == 0) goto L22
            goto L6a
        L22:
            ja.x r3 = ga.f.f2198j
            if (r2 == r3) goto L5a
            ja.x r3 = ga.f.k
            if (r2 != r3) goto L2b
            goto L5a
        L2b:
            ja.x r3 = ga.f.g
            if (r2 == r3) goto L12
            ja.x r3 = ga.f.f
            if (r2 != r3) goto L34
            goto L12
        L34:
            ja.x r7 = ga.f.f2197i
            if (r2 == r7) goto L8b
            ja.x r7 = ga.f.d
            if (r2 != r7) goto L3d
            goto L8b
        L3d:
            ja.x r7 = ga.f.l
            if (r2 != r7) goto L42
            goto L8b
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            r6.n(r8, r5)
            if (r1 == 0) goto L8b
            kotlin.jvm.internal.s.d(r4)
            s9.c r8 = r4.k
            if (r8 == 0) goto L8b
            ea.f0.i(r8, r0, r7)
            return
        L6a:
            if (r1 == 0) goto L6f
            ja.x r3 = ga.f.f2198j
            goto L71
        L6f:
            ja.x r3 = ga.f.k
        L71:
            boolean r2 = r6.k(r8, r2, r3)
            if (r2 == 0) goto L12
            r6.n(r8, r5)
            r2 = r1 ^ 1
            r6.m(r8, r2)
            if (r1 == 0) goto L8b
            kotlin.jvm.internal.s.d(r4)
            s9.c r8 = r4.k
            if (r8 == 0) goto L8b
            ea.f0.i(r8, r0, r7)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.o.h(i9.j, int):void");
    }

    public final boolean k(int i10, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i11 = (i10 * 2) + 1;
        do {
            atomicReferenceArray = this.o;
            if (atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i11) == obj);
        return false;
    }

    public final Object l(int i10) {
        return this.o.get((i10 * 2) + 1);
    }

    public final void m(int i10, boolean z10) {
        if (z10) {
            c cVar = this.n;
            kotlin.jvm.internal.s.d(cVar);
            cVar.G((this.l * ((long) f.b)) + ((long) i10));
        }
        i();
    }

    public final void n(int i10, Object obj) {
        this.o.set(i10 * 2, obj);
    }

    public final void o(int i10, Object obj) {
        this.o.set((i10 * 2) + 1, obj);
    }
}
