package ea;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w0 extends x0 implements k0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(w0.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(w0.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(w0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class a extends c {
        public final i l;

        public a(long j10, i iVar) {
            super(j10);
            this.l = iVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.l.m(w0.this);
        }

        @Override // ea.w0.c
        public final String toString() {
            return super.toString() + this.l;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends c {
        public final Runnable l;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.l = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.l.run();
        }

        @Override // ea.w0.c
        public final String toString() {
            return super.toString() + this.l;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class c implements Runnable, Comparable, r0, ja.b0 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f1971j;
        public int k = -1;

        public c(long j10) {
            this.f1971j = j10;
        }

        public final int b(long j10, d dVar, w0 w0Var) {
            synchronized (this) {
                if (this._heap == y0.f1972a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        ja.b0[] b0VarArr = dVar.f2421a;
                        c cVar = (c) (b0VarArr != null ? b0VarArr[0] : null);
                        if (w0.p.get(w0Var) != 0) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.c = j10;
                        } else {
                            long j11 = cVar.f1971j;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.c > 0) {
                                dVar.c = j10;
                            }
                        }
                        long j12 = this.f1971j;
                        long j13 = dVar.c;
                        if (j12 - j13 < 0) {
                            this.f1971j = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void c(d dVar) {
            if (this._heap == y0.f1972a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = dVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            long j10 = this.f1971j - ((c) obj).f1971j;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // ea.r0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    ja.x xVar = y0.f1972a;
                    if (obj == xVar) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        synchronized (dVar) {
                            Object obj2 = this._heap;
                            if ((obj2 instanceof ja.a0 ? (ja.a0) obj2 : null) != null) {
                                dVar.b(this.k);
                            }
                        }
                    }
                    this._heap = xVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public String toString() {
            return "Delayed[nanos=" + this.f1971j + ']';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends ja.a0 {
        public long c;

        public d(long j10) {
            this.c = j10;
        }
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        p(runnable);
    }

    @Override // ea.k0
    public final void e(long j10, k kVar) {
        ja.x xVar = y0.f1972a;
        long j11 = j10 > 0 ? j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10 : 0L;
        if (j11 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(j11 + jNanoTime, kVar);
            t(jNanoTime, aVar);
            kVar.w(new s0(aVar));
        }
    }

    public r0 f(long j10, g2 g2Var, i9.j jVar) {
        return h0.f1944a.f(j10, g2Var, jVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        r6 = null;
     */
    @Override // ea.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long l() {
        /*
            r10 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ea.w0.n
            boolean r1 = r10.m()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Lb8
        Lc:
            r10.q()
        Lf:
            java.lang.Object r1 = r0.get(r10)
            r4 = 0
            if (r1 != 0) goto L18
        L16:
            r6 = r4
            goto L4a
        L18:
            boolean r5 = r1 instanceof ja.n
            if (r5 == 0) goto L3c
            r5 = r1
            ja.n r5 = (ja.n) r5
            java.lang.Object r6 = r5.d()
            ja.x r7 = ja.n.h
            if (r6 == r7) goto L2a
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            goto L4a
        L2a:
            ja.n r5 = r5.c()
        L2e:
            boolean r4 = r0.compareAndSet(r10, r1, r5)
            if (r4 == 0) goto L35
            goto Lf
        L35:
            java.lang.Object r4 = r0.get(r10)
            if (r4 == r1) goto L2e
            goto Lf
        L3c:
            ja.x r5 = ea.y0.b
            if (r1 != r5) goto L41
            goto L16
        L41:
            boolean r5 = r0.compareAndSet(r10, r1, r4)
            if (r5 == 0) goto Lbd
            r6 = r1
            java.lang.Runnable r6 = (java.lang.Runnable) r6
        L4a:
            if (r6 == 0) goto L50
            r6.run()
            return r2
        L50:
            e9.q r1 = r10.l
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 != 0) goto L5b
        L59:
            r7 = r5
            goto L63
        L5b:
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L62
            goto L59
        L62:
            r7 = r2
        L63:
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 != 0) goto L68
            goto Lb8
        L68:
            java.lang.Object r0 = r0.get(r10)
            if (r0 == 0) goto L92
            boolean r1 = r0 instanceof ja.n
            if (r1 == 0) goto L8d
            ja.n r0 = (ja.n) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = ja.n.g
            long r0 = r1.get(r0)
            r7 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r7 = r7 & r0
            int r7 = (int) r7
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r0 = r0 & r8
            r8 = 30
            long r0 = r0 >> r8
            int r0 = (int) r0
            if (r7 != r0) goto L8c
            goto L92
        L8c:
            return r2
        L8d:
            ja.x r1 = ea.y0.b
            if (r0 != r1) goto Lb8
            goto Lbc
        L92:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ea.w0.o
            java.lang.Object r0 = r0.get(r10)
            ea.w0$d r0 = (ea.w0.d) r0
            if (r0 == 0) goto Lbc
            monitor-enter(r0)
            ja.b0[] r1 = r0.f2421a     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto La7
            r4 = 0
            r4 = r1[r4]     // Catch: java.lang.Throwable -> La5
            goto La7
        La5:
            r1 = move-exception
            goto Lba
        La7:
            monitor-exit(r0)
            ea.w0$c r4 = (ea.w0.c) r4
            if (r4 != 0) goto Lad
            goto Lbc
        Lad:
            long r0 = r4.f1971j
            long r4 = java.lang.System.nanoTime()
            long r0 = r0 - r4
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto Lb9
        Lb8:
            return r2
        Lb9:
            return r0
        Lba:
            monitor-exit(r0)
            throw r1
        Lbc:
            return r5
        Lbd:
            java.lang.Object r5 = r0.get(r10)
            if (r5 == r1) goto L41
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.w0.l():long");
    }

    public void p(Runnable runnable) {
        q();
        if (!r(runnable)) {
            g0.f1942q.p(runnable);
            return;
        }
        Thread threadN = n();
        if (Thread.currentThread() != threadN) {
            LockSupport.unpark(threadN);
        }
    }

    public final void q() {
        ja.b0 b0VarB;
        d dVar = (d) o.get(this);
        if (dVar == null || ja.a0.b.get(dVar) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    ja.b0[] b0VarArr = dVar.f2421a;
                    ja.b0 b0Var = b0VarArr != null ? b0VarArr[0] : null;
                    if (b0Var != null) {
                        c cVar = (c) b0Var;
                        b0VarB = ((jNanoTime - cVar.f1971j) > 0L ? 1 : ((jNanoTime - cVar.f1971j) == 0L ? 0 : -1)) >= 0 ? r(cVar) : false ? dVar.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) b0VarB) != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(java.lang.Runnable r7) {
        /*
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ea.w0.n
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = ea.w0.p
            int r2 = r2.get(r6)
            r3 = 0
            if (r2 == 0) goto L10
            return r3
        L10:
            r2 = 1
            if (r1 != 0) goto L22
        L13:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L1b
            goto L62
        L1b:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L13
            goto L0
        L22:
            boolean r4 = r1 instanceof ja.n
            if (r4 == 0) goto L47
            r4 = r1
            ja.n r4 = (ja.n) r4
            int r5 = r4.a(r7)
            if (r5 == 0) goto L62
            if (r5 == r2) goto L35
            r0 = 2
            if (r5 == r0) goto L4b
            goto L0
        L35:
            ja.n r3 = r4.c()
        L39:
            boolean r2 = r0.compareAndSet(r6, r1, r3)
            if (r2 == 0) goto L40
            goto L0
        L40:
            java.lang.Object r2 = r0.get(r6)
            if (r2 == r1) goto L39
            goto L0
        L47:
            ja.x r4 = ea.y0.b
            if (r1 != r4) goto L4c
        L4b:
            return r3
        L4c:
            ja.n r3 = new ja.n
            r4 = 8
            r3.<init>(r4, r2)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r3.a(r4)
            r3.a(r7)
        L5c:
            boolean r4 = r0.compareAndSet(r6, r1, r3)
            if (r4 == 0) goto L63
        L62:
            return r2
        L63:
            java.lang.Object r4 = r0.get(r6)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.w0.r(java.lang.Runnable):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s() {
        /*
            r7 = this;
            e9.q r0 = r7.l
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ea.w0.o
            java.lang.Object r0 = r0.get(r7)
            ea.w0$d r0 = (ea.w0.d) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = ja.a0.b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ea.w0.n
            java.lang.Object r0 = r0.get(r7)
            if (r0 != 0) goto L30
            goto L53
        L30:
            boolean r3 = r0 instanceof ja.n
            if (r3 == 0) goto L4f
            ja.n r0 = (ja.n) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = ja.n.g
            long r3 = r3.get(r0)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r0 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r5 = 30
            long r3 = r3 >> r5
            int r3 = (int) r3
            if (r0 != r3) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            ja.x r3 = ea.y0.b
            if (r0 != r3) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.w0.s():boolean");
    }

    @Override // ea.v0
    public void shutdown() {
        ja.b0 b0VarB;
        d2.f1935a.set(null);
        p.set(this, 1);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof ja.n)) {
                    if (obj != y0.b) {
                        ja.n nVar = new ja.n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((ja.n) obj).b();
                break;
            }
            ja.x xVar = y0.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, xVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (l() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) o.get(this);
            if (dVar == null) {
                return;
            }
            synchronized (dVar) {
                b0VarB = ja.a0.b.get(dVar) > 0 ? dVar.b(0) : null;
            }
            c cVar = (c) b0VarB;
            if (cVar == null) {
                return;
            } else {
                o(jNanoTime, cVar);
            }
        }
    }

    public final void t(long j10, c cVar) {
        int iB;
        Thread threadN;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
        if (p.get(this) != 0) {
            iB = 1;
        } else {
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            if (dVar == null) {
                d dVar2 = new d(j10);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.s.d(obj);
                dVar = (d) obj;
            }
            iB = cVar.b(j10, dVar, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                o(j10, cVar);
                return;
            } else {
                if (iB != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        d dVar3 = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar3 != null) {
            synchronized (dVar3) {
                ja.b0[] b0VarArr = dVar3.f2421a;
                b0Var = b0VarArr != null ? b0VarArr[0] : null;
            }
            b0Var = (c) b0Var;
        }
        if (b0Var != cVar || Thread.currentThread() == (threadN = n())) {
            return;
        }
        LockSupport.unpark(threadN);
    }
}
