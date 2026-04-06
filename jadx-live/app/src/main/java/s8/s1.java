package s8;

import g8.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s1 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3465j;
    public final long k;
    public final TimeUnit l;
    public final v.a m;
    public final boolean n;
    public i8.b o;

    public s1(g8.r rVar, long j10, TimeUnit timeUnit, v.a aVar, boolean z10) {
        this.f3465j = rVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = aVar;
        this.n = z10;
    }

    @Override // i8.b
    public final void dispose() {
        this.o.dispose();
        this.m.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        this.m.a(new q1(this), this.k, this.l);
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.m.a(new r1(this, th), this.n ? this.k : 0L, this.l);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.m.a(new u3.z(2, this, obj), this.k, this.l);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3465j.onSubscribe(this);
        }
    }
}
