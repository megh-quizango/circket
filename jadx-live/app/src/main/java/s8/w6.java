package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w6 extends AtomicInteger implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3536j;
    public final l8.g k;
    public final g8.p l;
    public final k8.d m;
    public int n;

    public w6(g8.r rVar, k8.d dVar, l8.g gVar, g8.p pVar) {
        this.f3536j = rVar;
        this.k = gVar;
        this.l = pVar;
        this.m = dVar;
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
        this.f3536j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        g8.r rVar = this.f3536j;
        try {
            k8.d dVar = this.m;
            int i10 = this.n + 1;
            this.n = i10;
            Integer numValueOf = Integer.valueOf(i10);
            ((b4.c) dVar).getClass();
            if (m8.i.a(numValueOf, th)) {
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
        this.f3536j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.g gVar = this.k;
        gVar.getClass();
        l8.c.c(gVar, bVar);
    }
}
