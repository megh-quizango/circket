package la;

import d9.o;
import ea.f0;
import ja.t;
import ja.x;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Executor, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2564q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f2565r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2566s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x f2567t;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2568j;
    public final int k;
    public final long l;
    public final String m;
    public final e n;
    public final e o;
    public final t p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: la.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0231a {
        public C0231a(kotlin.jvm.internal.k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class b extends Thread {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f2569r = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");
        private volatile int indexInArray;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final m f2570j;
        public final l0 k;
        public la.b l;
        public long m;
        public long n;
        private volatile Object nextParkedWorker;
        public int o;
        public boolean p;
        private volatile /* synthetic */ int workerCtl$volatile;

        public b(int i10) {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f2570j = new m();
            this.k = new l0();
            this.l = la.b.m;
            this.nextParkedWorker = a.f2567t;
            int iNanoTime = (int) System.nanoTime();
            this.o = iNanoTime == 0 ? 42 : iNanoTime;
            f(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        
            r12 = la.m.d.get(r10);
            r0 = la.m.c.get(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
        
            if (r12 == r0) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
        
            if (la.m.e.get(r10) != 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
        
            r0 = r0 - 1;
            r1 = r10.c(r0, true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
        
            if (r1 == null) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
        
            r8 = r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final la.i a(boolean r12) {
            /*
                r11 = this;
                la.b r0 = r11.l
                la.b r1 = la.b.f2572j
                la.a r3 = la.a.this
                r8 = 0
                r9 = 1
                la.m r10 = r11.f2570j
                if (r0 != r1) goto Le
                goto L86
            Le:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = la.a.f2565r
            L10:
                long r4 = r0.get(r3)
                r1 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
                long r1 = r1 & r4
                r6 = 42
                long r1 = r1 >> r6
                int r1 = (int) r1
                if (r1 != 0) goto L73
                r10.getClass()
            L23:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = la.m.b
                java.lang.Object r0 = r12.get(r10)
                la.i r0 = (la.i) r0
                if (r0 != 0) goto L2e
                goto L41
            L2e:
                boolean r1 = r0.k
                if (r1 != r9) goto L41
            L32:
                boolean r1 = r12.compareAndSet(r10, r0, r8)
                if (r1 == 0) goto L3a
                r8 = r0
                goto L61
            L3a:
                java.lang.Object r1 = r12.get(r10)
                if (r1 == r0) goto L32
                goto L23
            L41:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = la.m.d
                int r12 = r12.get(r10)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = la.m.c
                int r0 = r0.get(r10)
            L4d:
                if (r12 == r0) goto L61
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = la.m.e
                int r1 = r1.get(r10)
                if (r1 != 0) goto L58
                goto L61
            L58:
                int r0 = r0 + (-1)
                la.i r1 = r10.c(r0, r9)
                if (r1 == 0) goto L4d
                r8 = r1
            L61:
                if (r8 != 0) goto L72
                la.e r12 = r3.o
                java.lang.Object r12 = r12.d()
                la.i r12 = (la.i) r12
                if (r12 != 0) goto L71
                la.i r12 = r11.i(r9)
            L71:
                return r12
            L72:
                return r8
            L73:
                r1 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                long r6 = r4 - r1
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = la.a.f2565r
                boolean r1 = r2.compareAndSet(r3, r4, r6)
                if (r1 == 0) goto L10
                la.b r0 = la.b.f2572j
                r11.l = r0
            L86:
                if (r12 == 0) goto Lba
                int r12 = r3.f2568j
                int r12 = r12 * 2
                int r12 = r11.d(r12)
                if (r12 != 0) goto L93
                goto L94
            L93:
                r9 = 0
            L94:
                if (r9 == 0) goto L9d
                la.i r12 = r11.e()
                if (r12 == 0) goto L9d
                return r12
            L9d:
                r10.getClass()
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = la.m.b
                java.lang.Object r12 = r12.getAndSet(r10, r8)
                la.i r12 = (la.i) r12
                if (r12 != 0) goto Lae
                la.i r12 = r10.b()
            Lae:
                if (r12 == 0) goto Lb1
                return r12
            Lb1:
                if (r9 != 0) goto Lc1
                la.i r12 = r11.e()
                if (r12 == 0) goto Lc1
                return r12
            Lba:
                la.i r12 = r11.e()
                if (r12 == 0) goto Lc1
                return r12
            Lc1:
                r12 = 3
                la.i r12 = r11.i(r12)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: la.a.b.a(boolean):la.i");
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i10) {
            int i11 = this.o;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.o = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        public final i e() {
            int iD = d(2);
            a aVar = a.this;
            if (iD == 0) {
                i iVar = (i) aVar.n.d();
                return iVar != null ? iVar : (i) aVar.o.d();
            }
            i iVar2 = (i) aVar.o.d();
            return iVar2 != null ? iVar2 : (i) aVar.n.d();
        }

        public final void f(int i10) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.m);
            sb.append("-worker-");
            sb.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb.toString());
            this.indexInArray = i10;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(la.b bVar) {
            la.b bVar2 = this.l;
            boolean z10 = bVar2 == la.b.f2572j;
            if (z10) {
                a.f2565r.addAndGet(a.this, 4398046511104L);
            }
            if (bVar2 != bVar) {
                this.l = bVar;
            }
            return z10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
        
            r7 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
        
            r7 = -2;
            r5 = r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final la.i i(int r26) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: la.a.b.i(int):la.i");
        }

        /* JADX WARN: Code restructure failed: missing block: B:127:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:129:0x0004, code lost:
        
            continue;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 433
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: la.a.b.run():void");
        }
    }

    static {
        new C0231a(null);
        f2564q = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");
        f2565r = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");
        f2566s = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");
        f2567t = new x("NOT_IN_STACK");
    }

    public a(int i10, int i11, long j10, String str) {
        this.f2568j = i10;
        this.k = i11;
        this.l = j10;
        this.m = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Core pool size ", " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Max pool size ", i11, " should be greater than or equals to core pool size ", i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i11, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.n = new e();
        this.o = new e();
        this.p = new t((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void c(a aVar, Runnable runnable, int i10) {
        aVar.b(runnable, false, (i10 & 4) == 0);
    }

    public final int a() {
        synchronized (this.p) {
            try {
                if (f2566s.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f2565r;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f2568j) {
                    return 0;
                }
                if (i10 >= this.k) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.p.b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(i12);
                this.p.c(i12, bVar);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = i11 + 1;
                bVar.start();
                return i13;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, boolean z10, boolean z11) {
        i jVar;
        la.b bVar;
        k.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f2576j = jNanoTime;
            jVar.k = z10;
        } else {
            jVar = new j(runnable, jNanoTime, z10);
        }
        boolean z12 = jVar.k;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2565r;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar2 = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar2 == null || !s.b(a.this, this)) {
            bVar2 = null;
        }
        if (bVar2 != null && (bVar = bVar2.l) != la.b.n && (jVar.k || bVar != la.b.k)) {
            bVar2.p = true;
            m mVar = bVar2.f2570j;
            if (z11) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.k ? this.o.a(jVar) : this.n.a(jVar))) {
                throw new RejectedExecutionException(androidx.compose.foundation.b.w(new StringBuilder(), this.m, " was terminated"));
            }
        }
        boolean z13 = z11 && bVar2 != null;
        if (z12) {
            if (z13 || f() || e(jAddAndGet)) {
                return;
            }
            f();
            return;
        }
        if (z13 || f() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = la.a.f2566s
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof la.a.b
            r3 = 0
            if (r1 == 0) goto L17
            la.a$b r0 = (la.a.b) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            la.a r1 = la.a.this
            boolean r1 = kotlin.jvm.internal.s.b(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            ja.t r1 = r8.p
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = la.a.f2565r     // Catch: java.lang.Throwable -> Lc3
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc3
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L78
            r1 = r2
        L36:
            ja.t r5 = r8.p
            java.lang.Object r5 = r5.b(r1)
            kotlin.jvm.internal.s.d(r5)
            la.a$b r5 = (la.a.b) r5
            if (r5 == r0) goto L73
        L43:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L54
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L43
        L54:
            la.m r5 = r5.f2570j
            la.e r6 = r8.o
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = la.m.b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            la.i r7 = (la.i) r7
            if (r7 == 0) goto L68
            r6.a(r7)
        L68:
            la.i r7 = r5.b()
            if (r7 != 0) goto L6f
            goto L73
        L6f:
            r6.a(r7)
            goto L68
        L73:
            if (r1 == r4) goto L78
            int r1 = r1 + 1
            goto L36
        L78:
            la.e r1 = r8.o
            r1.b()
            la.e r1 = r8.n
            r1.b()
        L82:
            if (r0 == 0) goto L8a
            la.i r1 = r0.a(r2)
            if (r1 != 0) goto Lb2
        L8a:
            la.e r1 = r8.n
            java.lang.Object r1 = r1.d()
            la.i r1 = (la.i) r1
            if (r1 != 0) goto Lb2
            la.e r1 = r8.o
            java.lang.Object r1 = r1.d()
            la.i r1 = (la.i) r1
            if (r1 != 0) goto Lb2
            if (r0 == 0) goto La5
            la.b r1 = la.b.n
            r0.h(r1)
        La5:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = la.a.f2564q
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = la.a.f2565r
            r0.set(r8, r1)
            return
        Lb2:
            r1.run()     // Catch: java.lang.Throwable -> Lb6
            goto L82
        Lb6:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L82
        Lc3:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: la.a.close():void");
    }

    public final void d(b bVar, int i10, int i11) {
        while (true) {
            long j10 = f2564q.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object objC = bVar.c();
                    while (true) {
                        if (objC == f2567t) {
                            i12 = -1;
                            break;
                        }
                        if (objC == null) {
                            i12 = 0;
                            break;
                        }
                        b bVar2 = (b) objC;
                        int iB = bVar2.b();
                        if (iB != 0) {
                            i12 = iB;
                            break;
                        }
                        objC = bVar2.c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                if (f2564q.compareAndSet(this, j10, ((long) i12) | j11)) {
                    return;
                }
            }
        }
    }

    public final boolean e(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f2568j;
        if (i10 < i11) {
            int iA = a();
            if (iA == 1 && i11 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, 6);
    }

    public final boolean f() {
        x xVar;
        int iB;
        while (true) {
            long j10 = f2564q.get(this);
            b bVar = (b) this.p.b((int) (2097151 & j10));
            if (bVar == null) {
                bVar = null;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object objC = bVar.c();
                while (true) {
                    xVar = f2567t;
                    if (objC == xVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    b bVar2 = (b) objC;
                    iB = bVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = bVar2.c();
                }
                if (iB >= 0) {
                    if (f2564q.compareAndSet(this, j10, ((long) iB) | j11)) {
                        bVar.g(xVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (bVar == null) {
                return false;
            }
            if (b.f2569r.compareAndSet(bVar, -1, 0)) {
                LockSupport.unpark(bVar);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        t tVar = this.p;
        int iA = tVar.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            b bVar = (b) tVar.b(i15);
            if (bVar != null) {
                m mVar = bVar.f2570j;
                mVar.getClass();
                int i16 = m.b.get(mVar) != null ? (m.c.get(mVar) - m.d.get(mVar)) + 1 : m.c.get(mVar) - m.d.get(mVar);
                int iOrdinal = bVar.l.ordinal();
                if (iOrdinal == 0) {
                    i10++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i16);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i12++;
                } else if (iOrdinal == 3) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i16);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new o();
                    }
                    i14++;
                }
            }
        }
        long j10 = f2565r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.m);
        sb4.append('@');
        sb4.append(f0.w(this));
        sb4.append("[Pool Size {core = ");
        int i17 = this.f2568j;
        sb4.append(i17);
        sb4.append(", max = ");
        sb4.append(this.k);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i10);
        sb4.append(", blocking = ");
        sb4.append(i11);
        sb4.append(", parked = ");
        sb4.append(i12);
        sb4.append(", dormant = ");
        sb4.append(i13);
        sb4.append(", terminated = ");
        sb4.append(i14);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.n.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.o.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j10));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j10) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i17 - ((int) ((j10 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public /* synthetic */ a(int i10, int i11, long j10, String str, int i12, kotlin.jvm.internal.k kVar) {
        this(i10, i11, (i12 & 4) != 0 ? k.e : j10, (i12 & 8) != 0 ? k.f2577a : str);
    }
}
