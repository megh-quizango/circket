package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a6 extends AtomicInteger implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3250j;
    public final l8.g k;
    public final g8.p l;
    public long m;

    public a6(g8.r rVar, long j10, l8.g gVar, g8.p pVar) {
        this.f3250j = rVar;
        this.k = gVar;
        this.l = pVar;
        this.m = j10;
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
        long j10 = this.m;
        if (j10 != Long.MAX_VALUE) {
            this.m = j10 - 1;
        }
        if (j10 != 0) {
            a();
        } else {
            this.f3250j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3250j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3250j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.g gVar = this.k;
        gVar.getClass();
        l8.c.c(gVar, bVar);
    }
}
