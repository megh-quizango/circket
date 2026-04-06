package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x8 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3553j;
    public final TimeUnit k;
    public final g8.v l;
    public long m;
    public i8.b n;

    public x8(g8.r rVar, TimeUnit timeUnit, g8.v vVar) {
        this.f3553j = rVar;
        this.l = vVar;
        this.k = timeUnit;
    }

    @Override // i8.b
    public final void dispose() {
        this.n.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3553j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3553j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.l.getClass();
        TimeUnit timeUnit = this.k;
        long jA = g8.v.a(timeUnit);
        long j10 = this.m;
        this.m = jA;
        this.f3553j.onNext(new b9.g(obj, jA - j10, timeUnit));
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.l.getClass();
            this.m = g8.v.a(this.k);
            this.f3553j.onSubscribe(this);
        }
    }
}
