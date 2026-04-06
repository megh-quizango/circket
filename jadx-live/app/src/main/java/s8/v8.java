package s8;

import g8.v;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v8 extends AtomicInteger implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3505j;
    public final long k;
    public final TimeUnit l;
    public final v.a m;
    public final boolean n;
    public final AtomicReference o = new AtomicReference();
    public i8.b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Throwable f3507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f3509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3510u;

    public v8(g8.r rVar, long j10, TimeUnit timeUnit, v.a aVar, boolean z10) {
        this.f3505j = rVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = aVar;
        this.n = z10;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.o;
        g8.r rVar = this.f3505j;
        int iAddAndGet = 1;
        while (!this.f3508s) {
            boolean z10 = this.f3506q;
            if (z10 && this.f3507r != null) {
                atomicReference.lazySet(null);
                rVar.onError(this.f3507r);
                this.m.dispose();
                return;
            }
            boolean z11 = atomicReference.get() == null;
            if (z10) {
                Object andSet = atomicReference.getAndSet(null);
                if (!z11 && this.n) {
                    rVar.onNext(andSet);
                }
                rVar.onComplete();
                this.m.dispose();
                return;
            }
            if (z11) {
                if (this.f3509t) {
                    this.f3510u = false;
                    this.f3509t = false;
                }
            } else if (!this.f3510u || this.f3509t) {
                rVar.onNext(atomicReference.getAndSet(null));
                this.f3509t = false;
                this.f3510u = true;
                this.m.a(this, this.k, this.l);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        atomicReference.lazySet(null);
    }

    @Override // i8.b
    public final void dispose() {
        this.f3508s = true;
        this.p.dispose();
        this.m.dispose();
        if (getAndIncrement() == 0) {
            this.o.lazySet(null);
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3506q = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3507r = th;
        this.f3506q = true;
        a();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.o.set(obj);
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.p, bVar)) {
            this.p = bVar;
            this.f3505j.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3509t = true;
        a();
    }
}
