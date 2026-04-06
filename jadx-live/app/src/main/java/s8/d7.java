package s8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d7 extends AtomicReference implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3287j;
    public final long k;
    public final TimeUnit l;
    public final g8.v m;
    public final AtomicReference n = new AtomicReference();
    public i8.b o;

    public d7(z8.e eVar, long j10, TimeUnit timeUnit, g8.v vVar) {
        this.f3287j = eVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
    }

    public abstract void a();

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.n);
        this.o.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        l8.c.a(this.n);
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        l8.c.a(this.n);
        this.f3287j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        lazySet(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3287j.onSubscribe(this);
            long j10 = this.k;
            l8.c.c(this.n, this.m.e(this, j10, j10, this.l));
        }
    }
}
