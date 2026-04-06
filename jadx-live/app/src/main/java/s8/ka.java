package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ka extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ja f3381j;
    public final int k;
    public boolean l;

    public ka(ja jaVar, int i10) {
        this.f3381j = jaVar;
        this.k = i10;
    }

    @Override // g8.r
    public final void onComplete() {
        ja jaVar = this.f3381j;
        int i10 = this.k;
        if (this.l) {
            jaVar.getClass();
            return;
        }
        jaVar.p = true;
        jaVar.a(i10);
        p9.a.B(jaVar.f3366j, jaVar, jaVar.o);
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        ja jaVar = this.f3381j;
        int i10 = this.k;
        jaVar.p = true;
        l8.c.a(jaVar.n);
        jaVar.a(i10);
        p9.a.C(jaVar.f3366j, th, jaVar, jaVar.o);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (!this.l) {
            this.l = true;
        }
        this.f3381j.m.set(this.k, obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
