package ha;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class y0 extends ia.b implements u0, j, ia.o {
    public final int n;
    public final int o;
    public final ga.a p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object[] f2293q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f2294r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f2295s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2296t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2297u;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements ea.r0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final y0 f2298j;
        public final long k;
        public final Object l;
        public final i9.e m;

        public a(y0 y0Var, long j10, Object obj, i9.e<? super d9.r0> eVar) {
            this.f2298j = y0Var;
            this.k = j10;
            this.l = obj;
            this.m = eVar;
        }

        @Override // ea.r0
        public final void dispose() {
            y0 y0Var = this.f2298j;
            synchronized (y0Var) {
                if (this.k < y0Var.o()) {
                    return;
                }
                Object[] objArr = y0Var.f2293q;
                kotlin.jvm.internal.s.d(objArr);
                long j10 = this.k;
                ja.x xVar = a1.f2239a;
                if (objArr[((int) j10) & (objArr.length - 1)] != this) {
                    return;
                }
                a1.b(objArr, j10, a1.f2239a);
                y0Var.j();
            }
        }
    }

    public y0(int i10, int i11, ga.a aVar) {
        this.n = i10;
        this.o = i11;
        this.p = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        throw r2.d();
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(ha.y0 r8, ha.k r9, i9.e r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.y0.k(ha.y0, ha.k, i9.e):void");
    }

    @Override // ha.u0
    public final boolean a(Object obj) {
        int i10;
        boolean z10;
        i9.e[] eVarArrN = ia.c.f2343a;
        synchronized (this) {
            if (r(obj)) {
                eVarArrN = n(eVarArrN);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (i9.e eVar : eVarArrN) {
            if (eVar != null) {
                int i11 = d9.u.f1836j;
                eVar.resumeWith(d9.r0.f1833a);
            }
        }
        return z10;
    }

    @Override // ia.o
    public final j b(i9.j jVar, int i10, ga.a aVar) {
        ja.x xVar = a1.f2239a;
        return ((i10 == 0 || i10 == -3) && aVar == ga.a.f2184j) ? this : new ia.h(this, jVar, i10, aVar);
    }

    @Override // ha.u0
    public final void c() throws Throwable {
        synchronized (this) {
            try {
                try {
                    u(o() + ((long) this.f2296t), this.f2295s, o() + ((long) this.f2296t), o() + ((long) this.f2296t) + ((long) this.f2297u));
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // ha.j
    public final Object collect(k kVar, i9.e eVar) throws Throwable {
        k(this, kVar, eVar);
        return j9.a.f2417j;
    }

    @Override // ia.b
    public final ia.d e() {
        return new b1();
    }

    @Override // ha.u0, ha.k
    public final Object emit(Object obj, i9.e eVar) throws Throwable {
        Throwable th;
        i9.e[] eVarArrN;
        a aVar;
        if (a(obj)) {
            return d9.r0.f1833a;
        }
        ea.k kVar = new ea.k(j9.f.b(eVar), 1);
        kVar.u();
        i9.e[] eVarArrN2 = ia.c.f2343a;
        synchronized (this) {
            try {
                if (r(obj)) {
                    try {
                        int i10 = d9.u.f1836j;
                        kVar.resumeWith(d9.r0.f1833a);
                        eVarArrN = n(eVarArrN2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        a aVar2 = new a(this, o() + ((long) (this.f2296t + this.f2297u)), obj, kVar);
                        m(aVar2);
                        this.f2297u++;
                        if (this.o == 0) {
                            eVarArrN2 = n(eVarArrN2);
                        }
                        eVarArrN = eVarArrN2;
                        aVar = aVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    kVar.w(new ea.s0(aVar));
                }
                for (i9.e eVar2 : eVarArrN) {
                    if (eVar2 != null) {
                        int i11 = d9.u.f1836j;
                        eVar2.resumeWith(d9.r0.f1833a);
                    }
                }
                Object objT = kVar.t();
                j9.a aVar3 = j9.a.f2417j;
                if (objT != aVar3) {
                    objT = d9.r0.f1833a;
                }
                return objT == aVar3 ? objT : d9.r0.f1833a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // ia.b
    public final ia.d[] f() {
        return new b1[2];
    }

    public final Object i(b1 b1Var, z0 z0Var) {
        ea.k kVar = new ea.k(j9.f.b(z0Var), 1);
        kVar.u();
        synchronized (this) {
            try {
                if (s(b1Var) < 0) {
                    b1Var.b = kVar;
                } else {
                    int i10 = d9.u.f1836j;
                    kVar.resumeWith(d9.r0.f1833a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objT = kVar.t();
        return objT == j9.a.f2417j ? objT : d9.r0.f1833a;
    }

    public final void j() {
        if (this.o != 0 || this.f2297u > 1) {
            Object[] objArr = this.f2293q;
            kotlin.jvm.internal.s.d(objArr);
            while (this.f2297u > 0) {
                long jO = o();
                int i10 = this.f2296t;
                int i11 = this.f2297u;
                if (objArr[((int) ((jO + ((long) (i10 + i11))) - 1)) & (objArr.length - 1)] != a1.f2239a) {
                    return;
                }
                this.f2297u = i11 - 1;
                a1.b(objArr, o() + ((long) (this.f2296t + this.f2297u)), null);
            }
        }
    }

    public final void l() {
        ia.d[] dVarArr;
        Object[] objArr = this.f2293q;
        kotlin.jvm.internal.s.d(objArr);
        a1.b(objArr, o(), null);
        this.f2296t--;
        long jO = o() + 1;
        if (this.f2294r < jO) {
            this.f2294r = jO;
        }
        if (this.f2295s < jO) {
            if (this.k != 0 && (dVarArr = this.f2342j) != null) {
                for (ia.d dVar : dVarArr) {
                    if (dVar != null) {
                        b1 b1Var = (b1) dVar;
                        long j10 = b1Var.f2241a;
                        if (j10 >= 0 && j10 < jO) {
                            b1Var.f2241a = jO;
                        }
                    }
                }
            }
            this.f2295s = jO;
        }
    }

    public final void m(Object obj) {
        int i10 = this.f2296t + this.f2297u;
        Object[] objArrQ = this.f2293q;
        if (objArrQ == null) {
            objArrQ = q(0, 2, null);
        } else if (i10 >= objArrQ.length) {
            objArrQ = q(i10, objArrQ.length * 2, objArrQ);
        }
        a1.b(objArrQ, o() + ((long) i10), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [i9.e[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final i9.e[] n(i9.e[] eVarArr) {
        ia.d[] dVarArr;
        b1 b1Var;
        ea.k kVar;
        int length = eVarArr.length;
        if (this.k != 0 && (dVarArr = this.f2342j) != null) {
            int length2 = dVarArr.length;
            int i10 = 0;
            eVarArr = eVarArr;
            while (i10 < length2) {
                ia.d dVar = dVarArr[i10];
                if (dVar != null && (kVar = (b1Var = (b1) dVar).b) != null && s(b1Var) >= 0) {
                    int length3 = eVarArr.length;
                    eVarArr = eVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) eVarArr, Math.max(2, eVarArr.length * 2));
                        kotlin.jvm.internal.s.f(objArrCopyOf, "copyOf(...)");
                        eVarArr = objArrCopyOf;
                    }
                    ((i9.e[]) eVarArr)[length] = kVar;
                    b1Var.b = null;
                    length++;
                }
                i10++;
                eVarArr = eVarArr;
            }
        }
        return (i9.e[]) eVarArr;
    }

    public final long o() {
        return Math.min(this.f2295s, this.f2294r);
    }

    public final Object p() {
        Object[] objArr = this.f2293q;
        kotlin.jvm.internal.s.d(objArr);
        long jO = (this.f2294r + ((long) ((int) ((o() + ((long) this.f2296t)) - this.f2294r)))) - 1;
        ja.x xVar = a1.f2239a;
        return objArr[((int) jO) & (objArr.length - 1)];
    }

    public final Object[] q(int i10, int i11, Object[] objArr) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f2293q = objArr2;
        if (objArr != null) {
            long jO = o();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jO;
                a1.b(objArr2, j10, objArr[((int) j10) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(java.lang.Object r13) {
        /*
            r12 = this;
            int r1 = r12.k
            int r2 = r12.n
            r9 = 1
            if (r1 != 0) goto L23
            if (r2 != 0) goto Lb
            goto L7f
        Lb:
            r12.m(r13)
            int r1 = r12.f2296t
            int r1 = r1 + r9
            r12.f2296t = r1
            if (r1 <= r2) goto L18
            r12.l()
        L18:
            long r1 = r12.o()
            int r3 = r12.f2296t
            long r3 = (long) r3
            long r1 = r1 + r3
            r12.f2295s = r1
            return r9
        L23:
            int r1 = r12.f2296t
            int r3 = r12.o
            if (r1 < r3) goto L47
            long r4 = r12.f2295s
            long r6 = r12.f2294r
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L47
            ga.a r1 = r12.p
            int r1 = r1.ordinal()
            if (r1 == 0) goto L45
            if (r1 == r9) goto L47
            r2 = 2
            if (r1 != r2) goto L3f
            goto L7f
        L3f:
            d9.o r1 = new d9.o
            r1.<init>()
            throw r1
        L45:
            r1 = 0
            return r1
        L47:
            r12.m(r13)
            int r1 = r12.f2296t
            int r1 = r1 + r9
            r12.f2296t = r1
            if (r1 <= r3) goto L54
            r12.l()
        L54:
            long r3 = r12.o()
            int r1 = r12.f2296t
            long r5 = (long) r1
            long r3 = r3 + r5
            long r5 = r12.f2294r
            long r3 = r3 - r5
            int r1 = (int) r3
            if (r1 <= r2) goto L7f
            r1 = 1
            long r1 = r1 + r5
            long r3 = r12.f2295s
            long r5 = r12.o()
            int r7 = r12.f2296t
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = r12.o()
            int r10 = r12.f2296t
            long r10 = (long) r10
            long r7 = r7 + r10
            int r10 = r12.f2297u
            long r10 = (long) r10
            long r7 = r7 + r10
            r0 = r12
            r0.u(r1, r3, r5, r7)
        L7f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.y0.r(java.lang.Object):boolean");
    }

    public final long s(b1 b1Var) {
        long j10 = b1Var.f2241a;
        if (j10 < o() + ((long) this.f2296t)) {
            return j10;
        }
        if (this.o <= 0 && j10 <= o() && this.f2297u != 0) {
            return j10;
        }
        return -1L;
    }

    public final Object t(b1 b1Var) {
        Object obj;
        i9.e[] eVarArrV = ia.c.f2343a;
        synchronized (this) {
            try {
                long jS = s(b1Var);
                if (jS < 0) {
                    obj = a1.f2239a;
                } else {
                    long j10 = b1Var.f2241a;
                    Object[] objArr = this.f2293q;
                    kotlin.jvm.internal.s.d(objArr);
                    ja.x xVar = a1.f2239a;
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof a) {
                        obj2 = ((a) obj2).l;
                    }
                    b1Var.f2241a = jS + 1;
                    Object obj3 = obj2;
                    eVarArrV = v(j10);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (i9.e eVar : eVarArrV) {
            if (eVar != null) {
                int i10 = d9.u.f1836j;
                eVar.resumeWith(d9.r0.f1833a);
            }
        }
        return obj;
    }

    public final void u(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f2293q;
            kotlin.jvm.internal.s.d(objArr);
            a1.b(objArr, jO, null);
        }
        this.f2294r = j10;
        this.f2295s = j11;
        this.f2296t = (int) (j12 - jMin);
        this.f2297u = (int) (j13 - j12);
    }

    public final i9.e[] v(long j10) {
        int i10;
        long j11;
        long j12;
        i9.e[] eVarArr;
        i9.e[] eVarArr2;
        ia.d[] dVarArr;
        long j13 = this.f2295s;
        i9.e[] eVarArr3 = ia.c.f2343a;
        if (j10 <= j13) {
            long jO = o();
            long j14 = ((long) this.f2296t) + jO;
            int i11 = this.o;
            if (i11 == 0 && this.f2297u > 0) {
                j14++;
            }
            int i12 = 0;
            if (this.k != 0 && (dVarArr = this.f2342j) != null) {
                for (ia.d dVar : dVarArr) {
                    if (dVar != null) {
                        long j15 = ((b1) dVar).f2241a;
                        if (j15 >= 0 && j15 < j14) {
                            j14 = j15;
                        }
                    }
                }
            }
            if (j14 > this.f2295s) {
                long jO2 = o() + ((long) this.f2296t);
                int iMin = this.k > 0 ? Math.min(this.f2297u, i11 - ((int) (jO2 - j14))) : this.f2297u;
                long j16 = ((long) this.f2297u) + jO2;
                if (iMin > 0) {
                    i9.e[] eVarArr4 = new i9.e[iMin];
                    Object[] objArr = this.f2293q;
                    kotlin.jvm.internal.s.d(objArr);
                    j12 = 1;
                    long j17 = jO2;
                    while (true) {
                        if (jO2 >= j16) {
                            i10 = i11;
                            eVarArr2 = eVarArr4;
                            j11 = jO;
                            jO2 = j17;
                            break;
                        }
                        i10 = i11;
                        Object obj = objArr[((int) jO2) & (objArr.length - 1)];
                        eVarArr2 = eVarArr4;
                        ja.x xVar = a1.f2239a;
                        j11 = jO;
                        if (obj != xVar) {
                            kotlin.jvm.internal.s.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            a aVar = (a) obj;
                            int i13 = i12 + 1;
                            eVarArr2[i12] = aVar.m;
                            a1.b(objArr, jO2, xVar);
                            a1.b(objArr, j17, aVar.l);
                            long j18 = j17 + 1;
                            if (i13 >= iMin) {
                                jO2 = j18;
                                break;
                            }
                            j17 = j18;
                            i12 = i13;
                        }
                        jO2++;
                        i11 = i10;
                        eVarArr4 = eVarArr2;
                        jO = j11;
                    }
                    eVarArr = eVarArr2;
                } else {
                    i10 = i11;
                    j11 = jO;
                    j12 = 1;
                    eVarArr = eVarArr3;
                }
                int i14 = (int) (jO2 - j11);
                long j19 = this.k == 0 ? jO2 : j14;
                long jMax = Math.max(this.f2294r, jO2 - ((long) Math.min(this.n, i14)));
                if (i10 == 0 && jMax < j16) {
                    Object[] objArr2 = this.f2293q;
                    kotlin.jvm.internal.s.d(objArr2);
                    if (kotlin.jvm.internal.s.b(objArr2[((int) jMax) & (objArr2.length - 1)], a1.f2239a)) {
                        jO2 += j12;
                        jMax += j12;
                    }
                }
                u(jMax, j19, jO2, j16);
                j();
                return eVarArr.length == 0 ? eVarArr : n(eVarArr);
            }
        }
        return eVarArr3;
    }
}
