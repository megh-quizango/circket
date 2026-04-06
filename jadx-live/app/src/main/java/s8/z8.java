package s8;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z8 extends AtomicReference implements g8.r, i8.b, b9 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3583j;
    public final k8.n k;
    public final l8.g l = new l8.g();
    public final AtomicLong m = new AtomicLong();
    public final AtomicReference n = new AtomicReference();
    public g8.p o;

    public z8(g8.p pVar, g8.r rVar, k8.n nVar) {
        this.f3583j = rVar;
        this.k = nVar;
        this.o = pVar;
    }

    @Override // s8.b9
    public final void a(long j10, Throwable th) {
        if (!this.m.compareAndSet(j10, Long.MAX_VALUE)) {
            com.bumptech.glide.d.d0(th);
        } else {
            l8.c.a(this);
            this.f3583j.onError(th);
        }
    }

    @Override // s8.f9
    public final void b(long j10) {
        if (this.m.compareAndSet(j10, Long.MAX_VALUE)) {
            l8.c.a(this.n);
            g8.p pVar = this.o;
            this.o = null;
            pVar.subscribe(new p8.b(this.f3583j, this, 2));
        }
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.n);
        l8.c.a(this);
        l8.g gVar = this.l;
        gVar.getClass();
        l8.c.a(gVar);
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.m.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            l8.g gVar = this.l;
            gVar.getClass();
            l8.c.a(gVar);
            this.f3583j.onComplete();
            gVar.getClass();
            l8.c.a(gVar);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.m.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        l8.g gVar = this.l;
        gVar.getClass();
        l8.c.a(gVar);
        this.f3583j.onError(th);
        gVar.getClass();
        l8.c.a(gVar);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        AtomicLong atomicLong = this.m;
        long j10 = atomicLong.get();
        if (j10 != Long.MAX_VALUE) {
            long j11 = 1 + j10;
            if (atomicLong.compareAndSet(j10, j11)) {
                l8.g gVar = this.l;
                i8.b bVar = (i8.b) gVar.get();
                if (bVar != null) {
                    bVar.dispose();
                }
                g8.r rVar = this.f3583j;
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
                    ((i8.b) this.n.get()).dispose();
                    atomicLong.getAndSet(Long.MAX_VALUE);
                    rVar.onError(th);
                }
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.n, bVar);
    }
}
