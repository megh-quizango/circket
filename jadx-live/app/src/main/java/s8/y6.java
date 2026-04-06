package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y6 extends AtomicInteger implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3572j;
    public final l8.g k;
    public final g8.p l;
    public final k8.o m;
    public long n;

    public y6(g8.r rVar, long j10, k8.o oVar, l8.g gVar, g8.p pVar) {
        this.f3572j = rVar;
        this.k = gVar;
        this.l = pVar;
        this.m = oVar;
        this.n = j10;
    }

    public final void a() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!l8.c.b((i8.b) this.k.get())) {
                this.l.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3572j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        long j10 = this.n;
        if (j10 != Long.MAX_VALUE) {
            this.n = j10 - 1;
        }
        g8.r rVar = this.f3572j;
        if (j10 == 0) {
            rVar.onError(th);
            return;
        }
        try {
            if (this.m.test(th)) {
                a();
            } else {
                rVar.onError(th);
            }
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            rVar.onError(new j8.b(th, th2));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3572j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.g gVar = this.k;
        gVar.getClass();
        l8.c.c(gVar, bVar);
    }
}
