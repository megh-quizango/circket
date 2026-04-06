package s8;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a9 extends AtomicLong implements g8.r, i8.b, b9 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3252j;
    public final k8.n k;
    public final l8.g l = new l8.g();
    public final AtomicReference m = new AtomicReference();

    public a9(g8.r rVar, k8.n nVar) {
        this.f3252j = rVar;
        this.k = nVar;
    }

    @Override // s8.b9
    public final void a(long j10, Throwable th) {
        if (!compareAndSet(j10, Long.MAX_VALUE)) {
            com.bumptech.glide.d.d0(th);
        } else {
            l8.c.a(this.m);
            this.f3252j.onError(th);
        }
    }

    @Override // s8.f9
    public final void b(long j10) {
        if (compareAndSet(j10, Long.MAX_VALUE)) {
            l8.c.a(this.m);
            this.f3252j.onError(new TimeoutException());
        }
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.m);
        l8.g gVar = this.l;
        gVar.getClass();
        l8.c.a(gVar);
    }

    @Override // g8.r
    public final void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            l8.g gVar = this.l;
            gVar.getClass();
            l8.c.a(gVar);
            this.f3252j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        l8.g gVar = this.l;
        gVar.getClass();
        l8.c.a(gVar);
        this.f3252j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        long j10 = get();
        if (j10 != Long.MAX_VALUE) {
            long j11 = 1 + j10;
            if (compareAndSet(j10, j11)) {
                l8.g gVar = this.l;
                i8.b bVar = (i8.b) gVar.get();
                if (bVar != null) {
                    bVar.dispose();
                }
                g8.r rVar = this.f3252j;
                rVar.onNext(obj);
                try {
                    Object objApply = this.k.apply(obj);
                    m8.i.b(objApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                    g8.p pVar = (g8.p) objApply;
                    z zVar = new z(j11, this);
                    if (l8.c.c(gVar, zVar)) {
                        pVar.subscribe(zVar);
                    }
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    ((i8.b) this.m.get()).dispose();
                    getAndSet(Long.MAX_VALUE);
                    rVar.onError(th);
                }
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.m, bVar);
    }
}
