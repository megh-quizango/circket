package s8;

import g8.v;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends o8.p implements Runnable, i8.b {
    public final Callable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f3318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TimeUnit f3319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f3321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v.a f3322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Collection f3323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i8.b f3324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i8.b f3325x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f3326y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3327z;

    public g0(z8.e eVar, Callable callable, long j10, TimeUnit timeUnit, int i10, boolean z10, v.a aVar) {
        super(eVar, new u8.b());
        this.p = callable;
        this.f3318q = j10;
        this.f3319r = timeUnit;
        this.f3320s = i10;
        this.f3321t = z10;
        this.f3322u = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.f3325x.dispose();
        this.f3322u.dispose();
        synchronized (this) {
            this.f3323v = null;
        }
    }

    @Override // o8.p
    public final void l0(g8.r rVar, Object obj) {
        rVar.onNext((Collection) obj);
    }

    @Override // g8.r
    public final void onComplete() {
        Collection collection;
        this.f3322u.dispose();
        synchronized (this) {
            collection = this.f3323v;
            this.f3323v = null;
        }
        if (collection != null) {
            this.l.offer(collection);
            this.n = true;
            if (m0()) {
                pa.e.v(this.l, this.k, this, this);
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        synchronized (this) {
            this.f3323v = null;
        }
        this.k.onError(th);
        this.f3322u.dispose();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x0076
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // g8.r
    public final void onNext(java.lang.Object r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.Collection r0 = r7.f3323v     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto Lc
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L74
        Lc:
            r0.add(r8)     // Catch: java.lang.Throwable -> L71
            int r8 = r0.size()     // Catch: java.lang.Throwable -> L71
            int r1 = r7.f3320s     // Catch: java.lang.Throwable -> L71
            if (r8 >= r1) goto L19
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
            return
        L19:
            r8 = 0
            r7.f3323v = r8     // Catch: java.lang.Throwable -> L71
            long r1 = r7.f3326y     // Catch: java.lang.Throwable -> L71
            r3 = 1
            long r1 = r1 + r3
            r7.f3326y = r1     // Catch: java.lang.Throwable -> L71
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L71
            boolean r8 = r7.f3321t
            if (r8 == 0) goto L2d
            i8.b r8 = r7.f3324w
            r8.dispose()
        L2d:
            r7.p0(r0, r7)
            java.util.concurrent.Callable r8 = r7.p     // Catch: java.lang.Throwable -> L62
            java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "The buffer supplied is null"
            m8.i.b(r8, r0)     // Catch: java.lang.Throwable -> L62
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L62
            monitor-enter(r7)
            r7.f3323v = r8     // Catch: java.lang.Throwable -> L5b
            long r0 = r7.f3327z     // Catch: java.lang.Throwable -> L5b
            long r0 = r0 + r3
            r7.f3327z = r0     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L5b
            boolean r8 = r7.f3321t
            if (r8 == 0) goto L59
            g8.v$a r0 = r7.f3322u
            long r2 = r7.f3318q
            java.util.concurrent.TimeUnit r6 = r7.f3319r
            r4 = r2
            r1 = r7
            i8.b r8 = r0.c(r1, r2, r4, r6)
            r1.f3324w = r8
            return
        L59:
            r1 = r7
            return
        L5b:
            r0 = move-exception
            r1 = r7
        L5d:
            r8 = r0
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L60
            throw r8
        L60:
            r0 = move-exception
            goto L5d
        L62:
            r0 = move-exception
            r1 = r7
            r8 = r0
            ea.f0.b0(r8)
            g8.r r0 = r1.k
            r0.onError(r8)
            r7.dispose()
            return
        L71:
            r0 = move-exception
            r1 = r7
        L73:
            r8 = r0
        L74:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L76
            throw r8
        L76:
            r0 = move-exception
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g0.onNext(java.lang.Object):void");
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        g8.r rVar = this.k;
        if (l8.c.f(this.f3325x, bVar)) {
            this.f3325x = bVar;
            try {
                Object objCall = this.p.call();
                m8.i.b(objCall, "The buffer supplied is null");
                this.f3323v = (Collection) objCall;
                rVar.onSubscribe(this);
                long j10 = this.f3318q;
                this.f3324w = this.f3322u.c(this, j10, j10, this.f3319r);
            } catch (Throwable th) {
                ea.f0.b0(th);
                bVar.dispose();
                l8.d.c(th, rVar);
                this.f3322u.dispose();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Object objCall = this.p.call();
            m8.i.b(objCall, "The bufferSupplier returned a null buffer");
            Collection collection = (Collection) objCall;
            synchronized (this) {
                Collection collection2 = this.f3323v;
                if (collection2 != null && this.f3326y == this.f3327z) {
                    this.f3323v = collection;
                    p0(collection2, this);
                }
            }
        } catch (Throwable th) {
            ea.f0.b0(th);
            dispose();
            this.k.onError(th);
        }
    }
}
