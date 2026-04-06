package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class da extends o8.p implements i8.b, Runnable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Object f3290x = new Object();
    public final long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TimeUnit f3291q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g8.v f3292r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3293s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i8.b f3294t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c9.f f3295u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l8.g f3296v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile boolean f3297w;

    public da(z8.e eVar, long j10, TimeUnit timeUnit, g8.v vVar, int i10) {
        super(eVar, new u8.b());
        this.f3296v = new l8.g();
        this.p = j10;
        this.f3291q = timeUnit;
        this.f3292r = vVar;
        this.f3293s = i10;
    }

    @Override // i8.b
    public final void dispose() {
        this.m = true;
    }

    @Override // g8.r
    public final void onComplete() {
        this.n = true;
        if (m0()) {
            q0();
        }
        this.k.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.o = th;
        this.n = true;
        if (m0()) {
            q0();
        }
        this.k.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f3297w) {
            return;
        }
        if (n0()) {
            this.f3295u.onNext(obj);
            if (this.f2764j.addAndGet(-1) == 0) {
                return;
            }
        } else {
            this.l.offer(obj);
            if (!m0()) {
                return;
            }
        }
        q0();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3294t, bVar)) {
            this.f3294t = bVar;
            this.f3295u = new c9.f(this.f3293s);
            g8.r rVar = this.k;
            rVar.onSubscribe(this);
            rVar.onNext(this.f3295u);
            if (!this.m) {
                g8.v vVar = this.f3292r;
                long j10 = this.p;
                i8.b bVarE = vVar.e(this, j10, j10, this.f3291q);
                l8.g gVar = this.f3296v;
                gVar.getClass();
                l8.c.c(gVar, bVarE);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        r3.onComplete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        r0 = r8.f3296v;
        r0.getClass();
        l8.c.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r8.f3295u = null;
        r1.clear();
        r0 = r8.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r0 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r3.onError(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q0() {
        /*
            r8 = this;
            java.lang.Object r0 = s8.da.f3290x
            n8.e r1 = r8.l
            u8.b r1 = (u8.b) r1
            g8.r r2 = r8.k
            c9.f r3 = r8.f3295u
            r4 = 1
        Lb:
            boolean r5 = r8.f3297w
            boolean r6 = r8.n
            java.lang.Object r7 = r1.poll()
            if (r6 == 0) goto L33
            if (r7 == 0) goto L19
            if (r7 != r0) goto L33
        L19:
            r0 = 0
            r8.f3295u = r0
            r1.clear()
            java.lang.Throwable r0 = r8.o
            if (r0 == 0) goto L27
            r3.onError(r0)
            goto L2a
        L27:
            r3.onComplete()
        L2a:
            l8.g r0 = r8.f3296v
            r0.getClass()
            l8.c.a(r0)
            return
        L33:
            if (r7 != 0) goto L3f
            int r4 = -r4
            java.util.concurrent.atomic.AtomicInteger r5 = r8.f2764j
            int r4 = r5.addAndGet(r4)
            if (r4 != 0) goto Lb
            return
        L3f:
            if (r7 != r0) goto L5a
            r3.onComplete()
            if (r5 != 0) goto L54
            int r3 = r8.f3293s
            c9.f r5 = new c9.f
            r5.<init>(r3)
            r8.f3295u = r5
            r2.onNext(r5)
            r3 = r5
            goto Lb
        L54:
            i8.b r5 = r8.f3294t
            r5.dispose()
            goto Lb
        L5a:
            r3.onNext(r7)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.da.q0():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.m) {
            this.f3297w = true;
        }
        this.l.offer(f3290x);
        if (m0()) {
            q0();
        }
    }
}
