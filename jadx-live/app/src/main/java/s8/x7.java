package s8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x7 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3549j;
    public final long k;
    public final TimeUnit l;
    public final g8.v m;
    public final u8.d n;
    public final boolean o;
    public i8.b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3550q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3551r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Throwable f3552s;

    public x7(g8.r rVar, long j10, TimeUnit timeUnit, g8.v vVar, int i10, boolean z10) {
        this.f3549j = rVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
        this.n = new u8.d(i10);
        this.o = z10;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        g8.r rVar = this.f3549j;
        u8.d dVar = this.n;
        boolean z10 = this.o;
        TimeUnit timeUnit = this.l;
        g8.v vVar = this.m;
        long j10 = this.k;
        int iAddAndGet = 1;
        while (!this.f3550q) {
            boolean z11 = this.f3551r;
            Long l = (Long) dVar.c();
            boolean z12 = l == null;
            vVar.getClass();
            long jA = g8.v.a(timeUnit);
            if (!z12 && l.longValue() > jA - j10) {
                z12 = true;
            }
            if (z11) {
                if (!z10) {
                    Throwable th = this.f3552s;
                    if (th != null) {
                        this.n.clear();
                        rVar.onError(th);
                        return;
                    } else if (z12) {
                        rVar.onComplete();
                        return;
                    }
                } else if (z12) {
                    Throwable th2 = this.f3552s;
                    if (th2 != null) {
                        rVar.onError(th2);
                        return;
                    } else {
                        rVar.onComplete();
                        return;
                    }
                }
            }
            if (z12) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                dVar.poll();
                rVar.onNext(dVar.poll());
            }
        }
        this.n.clear();
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3550q) {
            return;
        }
        this.f3550q = true;
        this.p.dispose();
        if (getAndIncrement() == 0) {
            this.n.clear();
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3551r = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3552s = th;
        this.f3551r = true;
        a();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.m.getClass();
        this.n.a(Long.valueOf(g8.v.a(this.l)), obj);
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.p, bVar)) {
            this.p = bVar;
            this.f3549j.onSubscribe(this);
        }
    }
}
