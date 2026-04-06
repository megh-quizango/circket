package s8;

import g8.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3403j;
    public final long k;
    public final TimeUnit l;
    public final v.a m;
    public i8.b n;
    public m1 o;
    public volatile long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3404q;

    public n1(z8.e eVar, long j10, TimeUnit timeUnit, v.a aVar) {
        this.f3403j = eVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.n.dispose();
        this.m.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.f3404q) {
            return;
        }
        this.f3404q = true;
        m1 m1Var = this.o;
        if (m1Var != null) {
            l8.c.a(m1Var);
        }
        if (m1Var != null) {
            m1Var.run();
        }
        this.f3403j.onComplete();
        this.m.dispose();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.f3404q) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        m1 m1Var = this.o;
        if (m1Var != null) {
            l8.c.a(m1Var);
        }
        this.f3404q = true;
        this.f3403j.onError(th);
        this.m.dispose();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f3404q) {
            return;
        }
        long j10 = this.p + 1;
        this.p = j10;
        m1 m1Var = this.o;
        if (m1Var != null) {
            l8.c.a(m1Var);
        }
        m1 m1Var2 = new m1(obj, j10, this);
        this.o = m1Var2;
        l8.c.c(m1Var2, this.m.a(m1Var2, this.k, this.l));
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3403j.onSubscribe(this);
        }
    }
}
