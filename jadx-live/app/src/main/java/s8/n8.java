package s8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n8 extends AtomicBoolean implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3412j;
    public final long k;
    public final long l;
    public final TimeUnit m;
    public final g8.v n;
    public final u8.d o;
    public final boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i8.b f3413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Throwable f3415s;

    public n8(g8.r rVar, long j10, long j11, TimeUnit timeUnit, g8.v vVar, int i10, boolean z10) {
        this.f3412j = rVar;
        this.k = j10;
        this.l = j11;
        this.m = timeUnit;
        this.n = vVar;
        this.o = new u8.d(i10);
        this.p = z10;
    }

    public final void a() {
        Throwable th;
        if (compareAndSet(false, true)) {
            g8.r rVar = this.f3412j;
            u8.d dVar = this.o;
            boolean z10 = this.p;
            g8.v vVar = this.n;
            TimeUnit timeUnit = this.m;
            vVar.getClass();
            long jA = g8.v.a(timeUnit) - this.l;
            while (!this.f3414r) {
                if (!z10 && (th = this.f3415s) != null) {
                    dVar.clear();
                    rVar.onError(th);
                    return;
                }
                Object objPoll = dVar.poll();
                if (objPoll == null) {
                    Throwable th2 = this.f3415s;
                    if (th2 != null) {
                        rVar.onError(th2);
                        return;
                    } else {
                        rVar.onComplete();
                        return;
                    }
                }
                Object objPoll2 = dVar.poll();
                if (((Long) objPoll).longValue() >= jA) {
                    rVar.onNext(objPoll2);
                }
            }
            dVar.clear();
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3414r) {
            return;
        }
        this.f3414r = true;
        this.f3413q.dispose();
        if (compareAndSet(false, true)) {
            this.o.clear();
        }
    }

    @Override // g8.r
    public final void onComplete() {
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3415s = th;
        a();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        long j10;
        long j11;
        this.n.getClass();
        long jA = g8.v.a(this.m);
        long j12 = this.k;
        boolean z10 = j12 == Long.MAX_VALUE;
        Long lValueOf = Long.valueOf(jA);
        u8.d dVar = this.o;
        dVar.a(lValueOf, obj);
        while (!dVar.isEmpty()) {
            if (((Long) dVar.c()).longValue() > jA - this.l) {
                if (z10) {
                    return;
                }
                AtomicLong atomicLong = dVar.f3796q;
                long j13 = atomicLong.get();
                while (true) {
                    j10 = dVar.f3795j.get();
                    j11 = atomicLong.get();
                    if (j13 == j11) {
                        break;
                    } else {
                        j13 = j11;
                    }
                }
                if ((((int) (j10 - j11)) >> 1) <= j12) {
                    return;
                }
            }
            dVar.poll();
            dVar.poll();
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3413q, bVar)) {
            this.f3413q = bVar;
            this.f3412j.onSubscribe(this);
        }
    }
}
