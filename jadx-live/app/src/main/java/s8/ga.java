package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ga extends a {
    public final long k;
    public final long l;
    public final TimeUnit m;
    public final g8.v n;
    public final long o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3337q;

    public ga(g8.p pVar, long j10, long j11, TimeUnit timeUnit, g8.v vVar, long j12, int i10, boolean z10) {
        super(pVar);
        this.k = j10;
        this.l = j11;
        this.m = timeUnit;
        this.n = vVar;
        this.o = j12;
        this.p = i10;
        this.f3337q = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        z8.e eVar = new z8.e(rVar);
        long j10 = this.k;
        long j11 = this.l;
        if (j10 != j11) {
            pVar.subscribe(new fa(eVar, j10, j11, this.m, this.n.b(), this.p));
            return;
        }
        long j12 = this.o;
        if (j12 == Long.MAX_VALUE) {
            pVar.subscribe(new da(eVar, j10, this.m, this.n, this.p));
        } else {
            pVar.subscribe(new ca(eVar, j10, this.m, this.n, this.p, j12, this.f3337q));
        }
    }
}
