package s8;

import g8.v;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e9 extends AtomicLong implements g8.r, i8.b, f9 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3302j;
    public final long k;
    public final TimeUnit l;
    public final v.a m;
    public final l8.g n = new l8.g();
    public final AtomicReference o = new AtomicReference();

    public e9(g8.r rVar, long j10, TimeUnit timeUnit, v.a aVar) {
        this.f3302j = rVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = aVar;
    }

    @Override // s8.f9
    public final void b(long j10) {
        if (compareAndSet(j10, Long.MAX_VALUE)) {
            l8.c.a(this.o);
            this.f3302j.onError(new TimeoutException(x8.h.c(this.k, this.l)));
            this.m.dispose();
        }
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.o);
        this.m.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            l8.g gVar = this.n;
            gVar.getClass();
            l8.c.a(gVar);
            this.f3302j.onComplete();
            this.m.dispose();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        l8.g gVar = this.n;
        gVar.getClass();
        l8.c.a(gVar);
        this.f3302j.onError(th);
        this.m.dispose();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        long j10 = get();
        if (j10 != Long.MAX_VALUE) {
            long j11 = 1 + j10;
            if (compareAndSet(j10, j11)) {
                l8.g gVar = this.n;
                ((i8.b) gVar.get()).dispose();
                this.f3302j.onNext(obj);
                i8.b bVarA = this.m.a(new g9(j11, this), this.k, this.l);
                gVar.getClass();
                l8.c.c(gVar, bVarA);
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.o, bVar);
    }
}
