package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p8 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3435j;
    public final AtomicReference k = new AtomicReference();
    public final e6 l = new e6(this, 2);
    public final x8.c m = new x8.c();

    public p8(g8.r rVar) {
        this.f3435j = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.k);
        l8.c.a(this.l);
    }

    @Override // g8.r
    public final void onComplete() {
        l8.c.a(this.l);
        p9.a.B(this.f3435j, this, this.m);
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        l8.c.a(this.l);
        p9.a.C(this.f3435j, th, this, this.m);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        p9.a.D(this.f3435j, obj, this, this.m);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.k, bVar);
    }
}
