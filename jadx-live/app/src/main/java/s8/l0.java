package s8;

import g8.v;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends a {
    public final long k;
    public final long l;
    public final TimeUnit m;
    public final g8.v n;
    public final Callable o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3383q;

    public l0(g8.p pVar, long j10, long j11, TimeUnit timeUnit, g8.v vVar, Callable<Collection<Object>> callable, int i10, boolean z10) {
        super(pVar);
        this.k = j10;
        this.l = j11;
        this.m = timeUnit;
        this.n = vVar;
        this.o = callable;
        this.p = i10;
        this.f3383q = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        long j10 = this.k;
        long j11 = this.l;
        if (j10 == j11 && this.p == Integer.MAX_VALUE) {
            pVar.subscribe(new h0(new z8.e(rVar), this.o, this.k, this.m, this.n));
            return;
        }
        v.a aVarB = this.n.b();
        if (j10 == j11) {
            pVar.subscribe(new g0(new z8.e(rVar), this.o, this.k, this.m, this.p, this.f3383q, aVarB));
            return;
        }
        pVar.subscribe(new k0(new z8.e(rVar), this.o, this.k, this.l, this.m, aVarB));
    }
}
